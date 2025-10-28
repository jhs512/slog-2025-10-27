package com.back;

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.ApplicationRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Lazy
import org.springframework.transaction.annotation.Transactional

@Configuration
class NotProdDataInit(
    private val postRepository: PostRepository,
) {
    @Autowired
    @Lazy
    private lateinit var self: NotProdDataInit

    @Bean
    fun notProdDataInitApplicationRunner(): ApplicationRunner {
        return ApplicationRunner { args ->
            self.work1()
            self.work2()
        }
    }

    @Transactional
    fun work1() {
        if (postRepository.count() > 0) return

        val post1 = Post(Post.nextId(), "title1")
        val post2 = Post(Post.nextId(), "title2")

        postRepository.save(post1)
        postRepository.save(post2)
    }

    @Transactional
    fun work2() {
    }
}
