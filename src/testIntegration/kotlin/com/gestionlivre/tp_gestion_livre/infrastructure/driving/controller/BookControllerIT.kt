package com.gestionlivre.tp_gestion_livre.infrastructure.driving.controller

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.usecase.BookUseCase
import com.ninjasquad.springmockk.MockkBean
import io.kotest.core.spec.style.FunSpec
import io.mockk.every
import io.mockk.verify
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post

@org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest(controllers = [BookController::class])
class BookControllerIT(
    private val mockMvc: MockMvc,
    @MockkBean private val bookUseCase: BookUseCase
) : FunSpec({

    beforeTest {
        io.mockk.clearAllMocks()
    }

    test("GET /books should return 200 and list of books") {
        val book1 = Book(id = 1, title = "Zadig", author = "Voltaire", isReserved = false)
        val book2 = Book(id = 2, title = "Candide", author = "Voltaire", isReserved = true)
        every { bookUseCase.listAllBooks() } returns listOf(book1, book2)

        mockMvc.get("/books")
            .andExpect {
                status { isOk() }
                content { contentType(MediaType.APPLICATION_JSON) }
                content {
                    json(
                        """
                        [
                            {
                                "id": 1,
                                "title": "Zadig",
                                "author": "Voltaire",
                                "reserved": false
                            },
                            {
                                "id": 2,
                                "title": "Candide",
                                "author": "Voltaire",
                                "reserved": true
                            }
                        ]
                        """.trimIndent()
                    )
                }
            }

        verify(exactly = 1) { bookUseCase.listAllBooks() }
    }

    test("POST /books should return 201 when adding a new book") {
        every { bookUseCase.addBook(any()) } returns Unit
        
        val requestBody = """
            {
                "title": "Les Misérables",
                "author": "Victor Hugo"
            }
        """.trimIndent()

        mockMvc.post("/books") {
            contentType = MediaType.APPLICATION_JSON
            content = requestBody
        }.andExpect {
            status { isCreated() }
        }

        verify(exactly = 1) { bookUseCase.addBook(Book(title = "Les Misérables", author = "Victor Hugo")) }
    }

    test("POST /books should return 400 Bad Request on missing fields") {
        val invalidRequestBody = """
            {
                "title": "Les Misérables"
            }
        """.trimIndent()

        mockMvc.post("/books") {
            contentType = MediaType.APPLICATION_JSON
            content = invalidRequestBody
        }.andExpect {
            status { isBadRequest() }
        }
            
        verify(exactly = 0) { bookUseCase.addBook(any()) }
    }

    test("POST /books should return 400 when domain throws IllegalArgumentException") {
        every { bookUseCase.addBook(any()) } throws IllegalArgumentException("Invalid data")
        
        val requestBody = """
            {
                "title": "",
                "author": ""
            }
        """.trimIndent()

        mockMvc.post("/books") {
            contentType = MediaType.APPLICATION_JSON
            content = requestBody
        }.andExpect {
            status { isBadRequest() }
        }
    }

    test("POST /books/{id}/reserve should return 200 OK") {
        every { bookUseCase.reserveBook(1) } returns Unit

        mockMvc.post("/books/1/reserve")
            .andExpect {
                status { isOk() }
            }

        verify(exactly = 1) { bookUseCase.reserveBook(1) }
    }

    test("POST /books/{id}/reserve should return 409 Conflict if already reserved") {
        every { bookUseCase.reserveBook(1) } throws IllegalStateException("Un livre déjà réservé ne peut pas être réservé à nouveau")

        mockMvc.post("/books/1/reserve")
            .andExpect {
                status { isConflict() }
            }

        verify(exactly = 1) { bookUseCase.reserveBook(1) }
    }
})
