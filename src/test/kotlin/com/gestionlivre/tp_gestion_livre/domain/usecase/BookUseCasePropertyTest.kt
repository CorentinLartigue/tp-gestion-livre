package com.gestionlivre.tp_gestion_livre.domain.usecase

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import io.kotest.property.Arb
import io.kotest.property.arbitrary.bind
import io.kotest.property.arbitrary.list
import io.kotest.property.arbitrary.stringPattern
import io.kotest.property.checkAll
import io.mockk.every
import io.mockk.mockk

class BookUseCasePropertyTest : FunSpec({

    test("La liste retournée contient tous les éléments de la liste stockée (invariant)") {
        // Générateur pour des chaînes non vides (requis par la validation de la classe Book)
        val nonBlankString = Arb.stringPattern("[a-zA-Z0-9]+")
        
        // Générateur de Livres aléatoires
        val bookArb = Arb.bind(nonBlankString, nonBlankString) { title, author ->
            Book(title, author)
        }

        checkAll(Arb.list(bookArb)) { storedBooks ->
            // Arrange
            val repository = mockk<BookRepository>()
            val useCase = BookUseCase(repository)
            
            every { repository.findAll() } returns storedBooks

            // Act
            val returnedBooks = useCase.listAllBooks()

            // Assert
            returnedBooks.size shouldBe storedBooks.size
            returnedBooks shouldContainExactlyInAnyOrder storedBooks
        }
    }
})
