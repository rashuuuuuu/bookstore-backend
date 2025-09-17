//package com.bookstore.bookstore.redis.config;
//import lombok.Getter;
//import lombok.Setter;
//import lombok.ToString;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.context.annotation.PropertySource;
//import org.springframework.stereotype.Component;
//
//@Getter
//@Setter
//@Component
//@ToString
//@ConfigurationProperties(prefix = "redis")
//@PropertySource(factory = YamlPropertySourceFactory.class, value = "classpath:redis.yml")
//public class RedisProperties {
//
//    private Boolean enabled;
//    private String host;
//    private int port;
//    private String password;
//    private int database;
//    private int connectionTimeout;
//    private int readTimeout;
//    private Pool pool;
//
//    @Getter
//    @Setter
//    @ToString
//    public static class Pool {
//        private int maxIdle;
//        private int minIdle;
//        private int maxTotal;
//        private int maxWaitMillis;
//        private boolean testOnBorrow;
//        private boolean testOnReturn;
//        private boolean testWhileIdle;
//        private boolean blockedWhenExhausted;
//        private int numTestsPerEvictionRun;
//        private int minEvictableIdleTimeMillis;
//        private int timeBetweenEvictionRunsMillis;
//    }
//}