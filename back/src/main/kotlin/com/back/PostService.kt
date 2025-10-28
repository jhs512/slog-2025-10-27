package com.back

import org.springframework.stereotype.Service

@Service
class PostService(
    private val postRepository: PostRepository
) {
}