package com.chen.handler;


import com.alibaba.fastjson.support.spring.GenericFastJsonRedisSerializer;
import org.apache.ibatis.cache.Cache;
import org.mybatis.caches.redis.RedisCallback;
import org.mybatis.caches.redis.RedisConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public final class OfflineRedisCache implements Cache {
    
    private static final String TAG = "OfflineRedisCache TAG";
    
    private static JedisPool pool;
    Logger logger = LoggerFactory.getLogger(OfflineRedisCache.class);
    ReentrantLock reentrantLock = new ReentrantLock();
    private volatile ConcurrentHashMap<Object, Object> locks = new ConcurrentHashMap<>(); //block
    private Map<Object, Long> ttlMap = new HashMap<>();
    private HashMap<Object, Object> cacheMap = new LinkedHashMap();
    
    GenericFastJsonRedisSerializer serializer = new GenericFastJsonRedisSerializer();
    
    private String namespace;
    private int ttl = 60 * 1; //ttl  minute
    
    public OfflineRedisCache(String namespace) throws IOException {
        
        if (namespace == null) {
            throw new IllegalArgumentException("Cache instances require an ID");
        } else {
            this.namespace = namespace;
            
            RedisConfig redisConfig = new RedisConfig();
            
            pool = new JedisPool(redisConfig, redisConfig.getHost(), redisConfig.getPort(), redisConfig.getConnectionTimeout(), redisConfig.getSoTimeout(), redisConfig.getPassword(), redisConfig.getDatabase(), redisConfig.getClientName());
        }
    }
    
    private Object execute(RedisCallback callback) {
        
        Jedis jedis = null;
        try {
            jedis = pool.getResource();
        } catch (Exception e) {
            logger.error("pool.getResource() exception");
        }
        
        Object result = null;
        try {
            result = callback.doWithRedis(jedis);
        } catch (Exception e) {
            logger.error("callback.doWithRedis error");
            e.printStackTrace();
        } finally {
            if (jedis != null)
                jedis.close();
        }
        return result;
    }
    
    public String getId() {
        return this.namespace;
    }
    
    public int getSize() {
        return (Integer) this.execute(new RedisCallback() {
            public Object doWithRedis(Jedis jedis) {
                if (jedis != null) {
                    Set<String> keys = jedis.keys(namespace + "*");
                    return keys.size();
                } else {
                    return cacheMap.size();
                }
            }
        });
    }
    
    /*
     * ------------- PUT -------------
     * */
    public void putObject(final Object key, final Object value) {
    
        reentrantLock.unlock();
        System.err.println("putObject");
        
        this.execute(new RedisCallback() {
            public Object doWithRedis(Jedis jedis) {
                
                logger.error("put object : " + Thread.currentThread());
                try {
                    if (jedis != null) {
                        
                        String keyStr = namespace + key.toString();
    
                        jedis.setex(keyStr.getBytes(), ttl, serializer.serialize(value));
                        
                    } else {
                        ttlMap.put(key, Long.valueOf(System.currentTimeMillis() / 1000));
                        cacheMap.put(key, value);
                    }
                } finally {
                    logger.error("put object finally");
//                    releaseLock(key);
                }
                return null;
            }
        });
    
    }
    
    /*
     *  ------------- GET -------------
     * */
    public Object getObject(final Object key) {
    
        return this.execute(new RedisCallback() {
            public Object doWithRedis(Jedis jedis) {
                
                Object result = null;
                if (jedis != null) {
                    
                    String keyStr = namespace + key.toString();
                    result = serializer.deserialize((jedis.get(keyStr.toString().getBytes())));
                    
                    if (result == null){ //todo, concurrent bug need to fix
                        System.err.println(" ready to lock ");
                        reentrantLock.lock();
    
                        System.err.println("under lock");
                        
                        result = serializer.deserialize((jedis.get(keyStr.toString().getBytes())));
                        if (result != null){
                            System.err.println("unlock");
                            reentrantLock.unlock();
                        }
                    }
                    logger.error("get object : " + result);
                    return result;
                } else {
                    
                    Long before = ttlMap.get(key);
                    if (before == null || before <= 0) {
                        result = null;
                    } else if (System.currentTimeMillis() / 1000 - before > ttl) {
                        ttlMap.remove(key);
                        cacheMap.remove(key);
                        result = null;
                    } else {
                        result = cacheMap.get(key);
                    }
                    if (result == null) {
                        result = cacheMap.get(key);
                    }
                    return result;
                }
            }
        });
    }
    
    public Object removeObject(final Object key) {
        return this.execute(new RedisCallback() {
            
            public Object doWithRedis(Jedis jedis) {
                if (jedis != null) {
                    String keyStr = namespace + key.toString();
                    jedis.del(keyStr.toString());
                } else {
                    ttlMap.remove(key);
                    cacheMap.remove(key);
                }
                return null;
            }
        });
    }
    
    public void clear() {
        this.execute(new RedisCallback() {
            public Object doWithRedis(Jedis jedis) {
                
                if (jedis != null) {
                    Set<String> keys = jedis.keys(namespace + "*");
                    
                    String[] objects = new String[keys.size()];
                    int i = 0;
                    for (String key : keys) {
                        objects[i++] = key;
                    }
                    jedis.del(objects);
                } else {
                    ttlMap.clear();
                    cacheMap.clear();
                }
                return null;
            }
        });
    }
    
    private boolean acquireLock(Object key) {
        ReentrantLock lock = (ReentrantLock) locks.computeIfAbsent(key, k -> new ReentrantLock());
        
        try {
            return lock.tryLock(10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//        lock.lock();
        return true;
    }
    
    private void releaseLock(Object key) {
        ReentrantLock lock = (ReentrantLock) locks.get(key);
        if (lock != null && lock.isHeldByCurrentThread()) {
            lock.unlock();
            logger.error("releaseLock : ");
        }
    }
}