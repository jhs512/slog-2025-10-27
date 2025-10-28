package com.back

import jakarta.persistence.Entity

@Entity
class Post(
    id: Int,
    val title: String,
) : BaseEntity(id) {
    companion object {
        fun nextId(): Int {
            return AppConfig.idGenerator.nextId(Post::class.java)
        }
    }
}