//package com.bookstore.bookstore.redis.service.impl;
//
//
//import com.bookstore.bookstore.redis.config.RedisConnectionAutoCloseable;
//import com.bookstore.bookstore.redis.service.RedisService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.data.redis.connection.RedisConnection;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.stereotype.Service;
//
//import java.util.concurrent.TimeUnit;
//
//import static com.bookstore.bookstore.caching.constants.CachingConstants.AVAILABLE_BOOK_TIME;
//import static com.bookstore.bookstore.caching.constants.CachingConstants.USER_TOKEN_ENABLED_TIME;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class RedisServiceImpl implements RedisService {
//
//    private final RedisTemplate<String, String> redisTemplate;
//
//    private static final String REDIS_OK = "PONG";
//
//    @Value(USER_TOKEN_ENABLED_TIME )
//    private long CACHING_USER_TOKEN;
//
//    @Value(AVAILABLE_BOOK_TIME)
//    private long AVAILABLE_BOOK;
//
//    @Override
//    public boolean isRedisServerUp() {
//        try (RedisConnectionAutoCloseable redisConnectionAutoCloseable = new RedisConnectionAutoCloseable(redisTemplate.getConnectionFactory().getConnection())) {
//            RedisConnection redisConnection = redisConnectionAutoCloseable.getRedisConnection();
//            log.info("Redis URL: {}:{}", redisConnection.getClientName());
//            log.info("connection :{}", redisConnection);
//            if (redisConnection.ping().equals(REDIS_OK)) {
//                log.info("Redis server is up and caching data is applicable");
//                return true;
//            }
//            return false;
//        } catch (Exception e) {
//            log.error(e.getMessage(), e);
//            return false;
//        }
//
//    }
//
//    @Override
//    public synchronized boolean saveCustomerToken(String hashCode, String object) {
//        log.info("Acquiring lock: {}", object);
//        try {
//            redisTemplate.opsForValue().set(hashCode, object, CACHING_USER_TOKEN, TimeUnit.MILLISECONDS);
//            return true;
//        } catch (Exception e) {
//            log.error("Failed to save token: {}", e.getMessage(), e);
//            return false;
//        }
//    }
//
//    @Override
//    public boolean saveData(String key, String data) {
//        log.info("Acquiring lock: {},{}", key, data);
//        try {
//            redisTemplate.opsForValue().set(key, data, AVAILABLE_BOOK, TimeUnit.MILLISECONDS);
//            return true;
//        } catch (Exception e) {
//            log.error("Failed to save data: {}", e.getMessage(), e);
//            return false;
//        }
//    }
//
//    @Override
//    public synchronized Boolean checkIfKeyExist(String key) {
//        return redisTemplate.hasKey(key);
//    }
//
//    @Override
//    public synchronized String getData(String key) {
//        return redisTemplate.opsForValue().get(key);
//    }
//}
