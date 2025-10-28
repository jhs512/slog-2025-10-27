package com.back

import org.springframework.context.annotation.Configuration

@Configuration
class AppConfig(
    private val _seqService: SeqService
) {
    companion object {
        lateinit var seqService: SeqService
    }

    init {
        seqService = _seqService
    }
}
