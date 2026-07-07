package com.gestionlivre.tp_gestion_livre.domain.model

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class BookTest : FunSpec({

    test("should throw an exception when title is empty") {
        // Arrange
        val emptyTitle = ""
        val author = "Victor Hugo"

        // Act
        val exception = shouldThrow<IllegalArgumentException> {
            Book(title = emptyTitle, author = author)
        }

        // Assert
        exception.message shouldBe "Le titre ne peut pas être vide"
    }

    test("should throw an exception when author is empty") {
        // Arrange
        val title = "Les Misérables"
        val emptyAuthor = ""

        // Act
        val exception = shouldThrow<IllegalArgumentException> {
            Book(title = title, author = emptyAuthor)
        }

        // Assert
        exception.message shouldBe "L'auteur ne peut pas être vide"
    }
})
