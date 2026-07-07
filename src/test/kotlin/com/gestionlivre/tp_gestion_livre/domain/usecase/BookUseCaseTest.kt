package com.gestionlivre.tp_gestion_livre.domain.usecase

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository
import io.kotest.core.spec.style.FunSpec
import io.kotest.assertions.throwables.shouldThrow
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

    test("should reserve a book successfully") {
        // Arrange
        val repository = mockk<BookRepository>(relaxed = true)
        val useCase = BookUseCase(repository)
        val book = Book(id = 1, title = "Test", author = "Author", isReserved = false)
        every { repository.findById(1) } returns book

        // Act
        useCase.reserveBook(1)

        // Assert
        verify(exactly = 1) { repository.save(book.copy(isReserved = true)) }
    }

    test("should throw an exception when trying to reserve an already reserved book") {
        // Arrange
        val repository = mockk<BookRepository>()
        val useCase = BookUseCase(repository)
        val book = Book(id = 1, title = "Test", author = "Author", isReserved = true)
        every { repository.findById(1) } returns book

        // Act & Assert
        val exception = shouldThrow<IllegalStateException> {
            useCase.reserveBook(1)
        }
        exception.message shouldBe "Un livre déjà réservé ne peut pas être réservé à nouveau"
    }

    test("should throw an exception when trying to reserve a non-existent book") {
        // Arrange
        val repository = mockk<BookRepository>()
        val useCase = BookUseCase(repository)
        every { repository.findById(1) } returns null

        // Act & Assert
        val exception = shouldThrow<IllegalArgumentException> {
            useCase.reserveBook(1)
        }
        exception.message shouldBe "Livre introuvable"
    }
})
