package com.back

import jakarta.persistence.*
import org.springframework.data.domain.Persistable

@Entity
class Post(
    @Id
    private var id: Int,
    val title: String,
) : Persistable<Int> {
    @Transient
    private var isNew = true

    override fun getId(): Int = id

    override fun isNew(): Boolean = id == 0 || isNew

    @PostLoad
    @PostPersist
    private fun markNotNew() {
        isNew = false
    }

    companion object {
        fun nextId(): Int {
            return AppConfig.seqService.nextPostId()
        }
    }
}