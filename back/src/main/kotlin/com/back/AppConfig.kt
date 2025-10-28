package com.back

import org.springframework.context.annotation.Configuration

@Configuration
class AppConfig(
    private val _idGenerator: IdGenerator
) {
    companion object {
        lateinit var idGenerator: IdGenerator
    }

    init {
        idGenerator = _idGenerator
    }
}
