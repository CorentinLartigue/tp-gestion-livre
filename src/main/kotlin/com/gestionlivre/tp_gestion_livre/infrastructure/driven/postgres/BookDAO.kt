package com.gestionlivre.tp_gestion_livre.infrastructure.driven.postgres

import com.gestionlivre.tp_gestion_livre.domain.model.Book
import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class BookDAO(private val namedParameterJdbcTemplate: NamedParameterJdbcTemplate) : BookRepository {

    override fun save(book: Book) {
        if (book.id == null) {
            namedParameterJdbcTemplate.update(
                "INSERT INTO book (title, author, is_reserved) VALUES (:title, :author, :is_reserved)",
                mapOf(
                    "title" to book.title,
                    "author" to book.author,
                    "is_reserved" to book.isReserved
                )
            )
        } else {
            namedParameterJdbcTemplate.update(
                "UPDATE book SET title = :title, author = :author, is_reserved = :is_reserved WHERE id = :id",
                mapOf(
                    "id" to book.id,
                    "title" to book.title,
                    "author" to book.author,
                    "is_reserved" to book.isReserved
                )
            )
        }
    }

    override fun findAll(): List<Book> {
        return namedParameterJdbcTemplate.query(
            "SELECT id, title, author, is_reserved FROM book",
            MapSqlParameterSource()
        ) { rs, _ ->
            Book(
                id = rs.getInt("id"),
                title = rs.getString("title"),
                author = rs.getString("author"),
                isReserved = rs.getBoolean("is_reserved")
            )
        }
    }

    override fun findById(id: Int): Book? {
        return namedParameterJdbcTemplate.query(
            "SELECT id, title, author, is_reserved FROM book WHERE id = :id",
            mapOf("id" to id)
        ) { rs, _ ->
            Book(
                id = rs.getInt("id"),
                title = rs.getString("title"),
                author = rs.getString("author"),
                isReserved = rs.getBoolean("is_reserved")
            )
        }.singleOrNull()
    }
}
