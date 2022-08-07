package com.chen.handler;

import org.apache.ibatis.session.SqlSessionFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Component
@Aspect
public class RedisCacheAop {
    
    @Autowired
    private SqlSessionFactory sqlSessionFactory;
    
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    
    private ConcurrentHashMap<String, Lock> locks = new ConcurrentHashMap();
    
    @Pointcut("execution(public * com.chen.mapper.*.select*(..)) || execution(public * com.chen.mapper.extend.*.select*(..))")
    public void pointcut() {
    }
    
    @Around("pointcut()")
    public Object intercept(ProceedingJoinPoint joinPoint) throws Throwable {
    
        String namespace = joinPoint.toString();
        String args = Arrays.toString(joinPoint.getArgs());
        
        String key = namespace + args; //todo namespace bug, not full name
    
        // TODO: 2022/7/15  暂未开启 Redis 缓存, 直接 return 了
        if (namespace.length() > 0 || namespace.contains("MomentMapper") || namespace.contains("LivestreamMapper")) {
            return joinPoint.proceed();
        }
        
        Object redisValue = null;
        try {
            redisValue = redisTemplate.opsForValue().get(key);
        } catch (Exception e) {
            System.err.println("redis connect failed : " + this.getClass());
            return joinPoint.proceed();
        }
        
        if ("null".equals(redisValue)) {
            return null;
        }
        StopWatch stopWatch = new StopWatch();
        
        if (redisValue == null) {
            Lock lock = null;
            try {
                lock = locks.computeIfAbsent(namespace, k -> new ReentrantLock()); //一个方法一个锁
                stopWatch.start();
                
//                lock.lock();
                
                System.err.println("namespace : " + namespace + " , locking ... ");
                
                redisValue = redisTemplate.opsForValue().get(key); //再查询一次
                if ("null".equals(redisValue)) {
                    return null;
                }
    
                System.err.println("redis first time ok : " + namespace);
                if (redisValue == null) { // TODO: 2022/7/10 -> 存入redis 异步执行
                    redisValue = joinPoint.proceed(); //查数据库
                    if (redisValue == null) {
                        redisTemplate.opsForValue().set(key, "null", 7, TimeUnit.DAYS);
                    } else {
                        redisTemplate.opsForValue().set(key, redisValue, 7, TimeUnit.DAYS);
                    }
                    System.err.println("redis second time ok : " + namespace);
                }
            } finally {
//                lock.unlock();
                stopWatch.stop();
                System.err.println("namespace :" + namespace + ",time :" + stopWatch.getTotalTimeSeconds());
            }
        }
        return redisValue;
    }
}
