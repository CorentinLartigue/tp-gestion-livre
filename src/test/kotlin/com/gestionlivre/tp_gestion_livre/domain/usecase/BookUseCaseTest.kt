package com.gestionlivre.tp_gestion_livre.domain.usecase

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify

class BookUseCaseTest : FunSpec({

    test("should save the book when adding a new book") {
        // Arrange
        val repository = mockk<BookRepository>(relaxed = true)
        val useCase = BookUseCase(repository)
        val book = Book(title = "Les Misérables", author = "Victor Hugo")

        // Act
        useCase.addBook(book)

        // Assert
        verify(exactly = 1) { repository.save(book) }
    }

    test("should return all books sorted alphabetically by title") {
        // Arrange
        val repository = mockk<BookRepository>()
        val useCase = BookUseCase(repository)
        
        val book1 = Book(title = "Zadig", author = "Voltaire")
        val book2 = Book(title = "Candide", author = "Voltaire")
        val book3 = Book(title = "Les Misérables", author = "Victor Hugo")
        
        every { repository.findAll() } returns listOf(book1, book2, book3)

        // Act
        val result = useCase.listAllBooks()

        // Assert
        result.size shouldBe 3
        result[0].title shouldBe "Candide"
        result[1].title shouldBe "Les Misérables"
        result[2].title shouldBe "Zadig"
    }
})
