//package com.bookstore.bookstore.redis.config;
//
//import jakarta.annotation.PostConstruct;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.context.properties.EnableConfigurationProperties;
//import org.springframework.cache.annotation.CachingConfigurer;
//import org.springframework.cache.annotation.CachingConfigurerSupport;
//import org.springframework.cache.annotation.EnableCaching;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.redis.connection.RedisConnectionFactory;
//import org.springframework.data.redis.connection.RedisPassword;
//import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
//import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
//import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
//import org.springframework.data.redis.serializer.StringRedisSerializer;
//import redis.clients.jedis.JedisPoolConfig;
//
//import java.time.Duration;
//
//@Slf4j
//@SuppressWarnings({"Duplicates"})
//@EnableCaching
//@EnableConfigurationProperties(RedisProperties.class)
//@Configuration
//public class RedisConfig extends CachingConfigurerSupport implements CachingConfigurer {
//
//    @Autowired
//    private RedisProperties redisProperties;
//
//    @PostConstruct
//    public void init() {
//        log.info("Redis properties : {}", redisProperties);
//    }
//
//    @Bean
//    public RedisConnectionFactory redisConnectionFactory() {
//        RedisStandaloneConfiguration redisStandaloneConfig = new RedisStandaloneConfiguration();
//        redisStandaloneConfig.setDatabase(redisProperties.getDatabase());
//        redisStandaloneConfig.setHostName(redisProperties.getHost());
//        redisStandaloneConfig.setPort(redisProperties.getPort());
//        redisStandaloneConfig.setPassword(RedisPassword.of(redisProperties.getPassword()));
//
//        JedisClientConfiguration.JedisClientConfigurationBuilder jedisConfigurationBuilder = JedisClientConfiguration.builder();
//        jedisConfigurationBuilder
//                .connectTimeout(Duration.ofMillis(redisProperties.getConnectionTimeout()))
//                .readTimeout(Duration.ofMillis(redisProperties.getReadTimeout()))
//                .usePooling().poolConfig(jedisPoolConfig());
//
//        return new JedisConnectionFactory(redisStandaloneConfig, jedisConfigurationBuilder.build());
//    }
//
//    @Bean
//    public RedisTemplate<String, String> redisTemplate() {
//        RedisTemplate<String, String> template = new RedisTemplate<>();
//        template.setConnectionFactory(redisConnectionFactory());
//        template.setKeySerializer(new StringRedisSerializer());
//        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());
//        return template;
//    }
//
//    @Bean
//    public JedisPoolConfig jedisPoolConfig() {
//        JedisPoolConfig poolConfig = new JedisPoolConfig();
//        poolConfig.setMaxTotal(redisProperties.getPool().getMaxTotal());
//        poolConfig.setMaxIdle(redisProperties.getPool().getMaxIdle());
//        poolConfig.setMinIdle(redisProperties.getPool().getMinIdle());
//        poolConfig.setMaxWaitMillis(redisProperties.getPool().getMaxWaitMillis());
//        poolConfig.setTestOnBorrow(redisProperties.getPool().isTestOnBorrow());
//        poolConfig.setTestOnReturn(redisProperties.getPool().isTestOnReturn());
//        poolConfig.setTestWhileIdle(redisProperties.getPool().isTestWhileIdle());
//        poolConfig.setBlockWhenExhausted(redisProperties.getPool().isBlockedWhenExhausted());
//        poolConfig.setNumTestsPerEvictionRun(redisProperties.getPool().getNumTestsPerEvictionRun());
//        poolConfig.setMinEvictableIdleTimeMillis(redisProperties.getPool().getMinEvictableIdleTimeMillis());
//        poolConfig.setTimeBetweenEvictionRunsMillis(redisProperties.getPool().getTimeBetweenEvictionRunsMillis());
//        return poolConfig;
//    }
//
//}