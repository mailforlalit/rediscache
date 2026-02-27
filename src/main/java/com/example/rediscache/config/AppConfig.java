package com.example.rediscache.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import java.time.Duration;

@Configuration
public class AppConfig {

    public RedisCacheConfiguration cacheConfiguration() {
        return RedisCacheConfiguration.defaultCacheConfig().entryTtl(Duration.ofMinutes(10));
    }

    @Bean
    CommandLineRunner init(RedisConnectionFactory redisConnectionFactory) {
        return args -> {
            System.out.println("Redis Connected :: " + redisConnectionFactory.getConnection().ping());
        };
    }
}
