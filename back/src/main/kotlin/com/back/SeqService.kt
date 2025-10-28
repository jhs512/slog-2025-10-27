package com.back

import jakarta.persistence.EntityManager
import org.springframework.stereotype.Service
import kotlin.reflect.KClass

@Service
class SeqService(
    private val entityManager: EntityManager
) {
    fun nextPostId(): Int {
        return nextId(Post::class)
    }

    private fun tableName(klass: KClass<*>): String {
        return when (klass) {
            Post::class -> "POST_SEQ"
            else -> throw IllegalArgumentException("Unknown class: ${klass.simpleName}")
        }
    }

    private fun nextId(klass: KClass<*>): Int {
        val tableName = tableName(klass)

        val result = entityManager
            .createNativeQuery(
                "SELECT NEXT VALUE FOR ${tableName}",
                Int::class.java
            )
            .singleResult

        return result as Int
    }
}