package com.back

import jakarta.persistence.EntityManager
import org.springframework.stereotype.Service

@Service
class IdGenerator(
    private val entityManager: EntityManager
) {
    private fun tableName(javaClass: Class<*>): String {
        return when (javaClass) {
            Post::class.java -> "POST_SEQ"
            else -> throw IllegalArgumentException("Unknown class: ${javaClass.name}")
        }
    }

    fun nextId(javaClass: Class<*>): Int {
        val tableName = tableName(javaClass)

        val result = entityManager
            .createNativeQuery(
                "SELECT NEXT VALUE FOR ${tableName}",
                Int::class.java
            )
            .singleResult

        return result as Int
    }
}