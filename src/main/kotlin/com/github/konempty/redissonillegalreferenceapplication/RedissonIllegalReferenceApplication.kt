package com.github.konempty.redissonillegalreferenceapplication

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@ConfigurationPropertiesScan
@SpringBootApplication
class RedissonIllegalReferenceApplication

fun main(args: Array<String>) {
    runApplication<RedissonIllegalReferenceApplication>(*args)
}
