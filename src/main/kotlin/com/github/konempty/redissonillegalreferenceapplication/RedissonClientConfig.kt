package com.github.konempty.redissonillegalreferenceapplication

import org.redisson.Redisson
import org.redisson.api.RedissonClient
import org.redisson.config.Config
import org.redisson.config.Protocol
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RedissonClientConfig {
    @Bean
    fun redissonClient(): RedissonClient {
        val config = Config()
        config.setProtocol(Protocol.RESP3)
        config
            .useSingleServer()
            .setAddress("redis://$DOMAIN:$PORT")
        return Redisson.create(config)
    }

    companion object {
        private const val DOMAIN: String = "localhost"
        private const val PORT = 6379
    }
}
