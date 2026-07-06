package com.gestionlivre.tp_gestion_livre.infrastructure.application

import com.gestionlivre.tp_gestion_livre.domain.port.BookRepository
import com.gestionlivre.tp_gestion_livre.domain.usecase.BookUseCase
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class UseCasesConfiguration {

    @Bean
    fun bookUseCase(bookRepository: BookRepository): BookUseCase {
        return BookUseCase(bookRepository)
    }
}
