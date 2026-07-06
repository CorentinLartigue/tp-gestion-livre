package com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller.dto

import com.gestionlivre.tp_gestion_livre.domain.model.Book

data class BookDTO(val title: String, val author: String) {
    fun toDomain() = Book(title, author)
}

fun Book.toDto() = BookDTO(title, author)
