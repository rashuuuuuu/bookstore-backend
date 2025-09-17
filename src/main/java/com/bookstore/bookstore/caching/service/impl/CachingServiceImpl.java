//package com.bookstore.bookstore.caching.service.impl;
//import com.bookstore.bookstore.caching.service.CachingService;
//import com.bookstore.bookstore.redis.service.impl.RedisServiceImpl;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.util.ObjectUtils;
//import static com.bookstore.bookstore.caching.constants.CachingConstants.*;
//
//@Slf4j
//@Service
//@RequiredArgsConstructor
//public class CachingServiceImpl implements CachingService {
//
//    private final RedisServiceImpl redisServiceImpl;
//
//    @Value(AVAILABLE_BOOK_ENABLED)
//    private String isAvailableBookCachingEnabled;
//
//    @Override
//    public void storeDataInCache(String key, String data) {
//
//        log.info("isAvailableBookCachingEnabled: {}", isAvailableBookCachingEnabled);
//        if (isAvailableBookCachingEnabled.equalsIgnoreCase(TRUE)) {
//            if (redisServiceImpl.isRedisServerUp()) {
//                redisServiceImpl.saveData(key, data);
//            } else {
//                log.warn("Redis server is down. Data could not be saved in cache.: {}", key);
//            }
//        } else {
//            log.error("Unable to save token in cache. Data caching is false: {}", key);
//        }
//    }
//
//    @Override
//    public String getDataFromCache(String key) {
//
//        log.info("isAvailableBookCachingEnabled: {}", isAvailableBookCachingEnabled);
//        if (isAvailableBookCachingEnabled.equalsIgnoreCase(TRUE)) {
//            if (redisServiceImpl.checkIfKeyExist(key)) {
//                String data = redisServiceImpl.getData(key);
//                log.info("Cached data: {}", data);
//                if (!ObjectUtils.isEmpty(data)) {
//                    return data;
//                }
//            } else {
//                log.warn("Could not find token in cache server");
//                return null;
//            }
//            return null;
//        }
//        return null;
//    }
//}
