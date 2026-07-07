package com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller.dto

import com.gestionlivre.tp_gestion_livre.domain.model.Book

data class BookDTO(val id: Int? = null, val title: String, val author: String, val isReserved: Boolean = false) {
    fun toDomain() = Book(id = id, title = title, author = author, isReserved = isReserved)
}

fun Book.toDto() = BookDTO(id = id, title = title, author = author, isReserved = isReserved)
