package com.gestionlivre.tp_gestion_livre.infrastructure.driven.postgres

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import io.kotest.core.spec.style.FunSpec
import io.kotest.extensions.spring.SpringExtension
import io.kotest.matchers.collections.shouldContainExactlyInAnyOrder
import io.kotest.matchers.shouldBe
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.jdbc.core.JdbcTemplate
import org.testcontainers.containers.PostgreSQLContainer
import org.springframework.test.context.ActiveProfiles

@SpringBootTest
@ActiveProfiles("testIntegration")
class BookDAOIT(
    @Autowired private val bookDAO: BookDAO,
    @Autowired private val jdbcTemplate: JdbcTemplate
) : FunSpec() {

    init {
        extension(SpringExtension)

        beforeTest {
            jdbcTemplate.execute("TRUNCATE TABLE book")
        }

        afterSpec {
            container.stop()
        }

        test("should save a book and retrieve it") {
            val bookToSave = Book(title = "Les Misérables", author = "Victor Hugo")
            
            bookDAO.save(bookToSave)
            val result = bookDAO.findAll()
            
            result.size shouldBe 1
            result.first().title shouldBe "Les Misérables"
            result.first().author shouldBe "Victor Hugo"
            result.first().isReserved shouldBe false
        }

        test("should return all saved books") {
            bookDAO.save(Book(title = "Candide", author = "Voltaire"))
            bookDAO.save(Book(title = "Zadig", author = "Voltaire"))
            
            val result = bookDAO.findAll()
            
            result.map { it.title } shouldContainExactlyInAnyOrder listOf("Candide", "Zadig")
        }

        test("should find by id and update reservation status") {
            bookDAO.save(Book(title = "1984", author = "George Orwell"))
            val savedBook = bookDAO.findAll().first { it.title == "1984" }
            
            val retrieved = bookDAO.findById(savedBook.id!!)
            retrieved?.title shouldBe "1984"
            retrieved?.isReserved shouldBe false
            
            bookDAO.save(savedBook.copy(isReserved = true))
            
            val updated = bookDAO.findById(savedBook.id!!)
            updated?.isReserved shouldBe true
        }
    }

    companion object {
        private val container = PostgreSQLContainer<Nothing>("postgres:13-alpine")

        init {
            container.start()
            System.setProperty("spring.datasource.url", container.jdbcUrl)
            System.setProperty("spring.datasource.username", container.username)
            System.setProperty("spring.datasource.password", container.password)
        }
    }
}
