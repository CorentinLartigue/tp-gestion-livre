package com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller

import com.gestionlivre.tp_gestion_livre.domain.usecase.BookUseCase
import com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller.dto.BookDTO
import com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller.dto.toDto
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.ExceptionHandler

@RestController
@RequestMapping("/books")
class BookController(private val bookUseCase: BookUseCase) {

    @GetMapping
    fun listBooks(): List<BookDTO> {
        return bookUseCase.listAllBooks().map { it.toDto() }
    }

    @PostMapping("/{id}/reserve")
    @ResponseStatus(HttpStatus.OK)
    fun reserveBook(@PathVariable id: Int) {
        bookUseCase.reserveBook(id)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createBook(@RequestBody bookDTO: BookDTO) {
        bookUseCase.addBook(bookDTO.toDomain())
    }

    @ExceptionHandler(IllegalArgumentException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleIllegalArgumentException(e: IllegalArgumentException): String? {
        return e.message
    }

    @ExceptionHandler(IllegalStateException::class)
    @ResponseStatus(HttpStatus.CONFLICT)
    fun handleIllegalStateException(e: IllegalStateException): String? {
        return e.message
    }
}
