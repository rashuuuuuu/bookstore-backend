//package com.bookstore.bookstore.redis.config;
//
//import lombok.Getter;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.data.redis.connection.RedisConnection;
//
//@Getter
//@Slf4j
//public class RedisConnectionAutoCloseable implements AutoCloseable {
//
//    private final RedisConnection redisConnection;
//
//    public RedisConnectionAutoCloseable(RedisConnection redisConnection) {
//        this.redisConnection = redisConnection;
//    }
//
//    @Override
//    public void close() throws Exception {
//        redisConnection.close();
//        log.debug("Redis connection closed");
//    }
//}
