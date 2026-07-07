package com.gestionlivre.tp_gestion_livre.domain.port

import com.gestionlivre.tp_gestion_livre.domain.model.Book

interface BookRepository {
    fun save(book: Book)
    fun findAll(): List<Book>
    fun findById(id: Int): Book?
}
