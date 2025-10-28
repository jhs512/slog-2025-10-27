package com.back

import jakarta.persistence.*
import org.springframework.data.domain.Persistable

@MappedSuperclass
class BaseEntity(
    @Id
    var id: Int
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
}