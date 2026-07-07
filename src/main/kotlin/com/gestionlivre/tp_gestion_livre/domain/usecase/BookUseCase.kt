package com.gestionlivre.tp_gestion_livre.domain.usecase

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository

class BookUseCase(private val bookRepository: BookRepository) {

    fun addBook(book: Book) {
        bookRepository.save(book)
    }

    fun listAllBooks(): List<Book> {
        return bookRepository.findAll().sortedBy { it.title }
    }

    fun reserveBook(id: Int) {
        val book = bookRepository.findById(id) ?: throw IllegalArgumentException("Livre introuvable")
        check(!book.isReserved) { "Un livre déjà réservé ne peut pas être réservé à nouveau" }
        bookRepository.save(book.copy(isReserved = true))
    }
}
