package com.gestionlivre.tp_gestion_livre.domain.model

data class Book(val id: Int? = null, val title: String, val author: String, val isReserved: Boolean = false) {
    init {
        require(title.isNotBlank()) { "Le titre ne peut pas être vide" }
        require(author.isNotBlank()) { "L'auteur ne peut pas être vide" }
    }
}
