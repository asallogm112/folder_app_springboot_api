package com.chen.handler;

import org.apache.ibatis.session.SqlSessionFactory;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.elasticsearch.client.RestHighLevelClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;

@Component
@Aspect
public class ElasticSearchAop{
    
    @Autowired
    SqlSessionFactory sqlSessionFactory;
    
    @Autowired
    RestHighLevelClient restClient;
    
    ExecutorService executorService = Executors.newFixedThreadPool(3);
    
    @Pointcut("execution(* com.chen.mapper.extend.GoodsMapper*.*(..)) " +
            "|| execution(* com.chen.mapper.extend.ShopMapper*.*(..))")
    public void pointcut() {
    }
    
    @Around("pointcut()")
    public Object intercept(ProceedingJoinPoint joinPoint) throws Throwable {
    
        EsAsyncHandler esHandler = new EsAsyncHandler(joinPoint, sqlSessionFactory, restClient);
        executorService.submit(esHandler);
    
        return joinPoint.proceed();
    }
}
