package com.gestionlivre.tp_gestion_livre

import com.tngtech.archunit.core.importer.ClassFileImporter
import com.tngtech.archunit.core.importer.ImportOption
import com.tngtech.archunit.library.Architectures.layeredArchitecture
import io.kotest.core.spec.style.FunSpec

class ArchitectureTest : FunSpec({
    test("it should respect the clean architecture concept") {
        val importedClasses = ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages("com.gestionlivre.tp_gestion_livre")

        val rule = layeredArchitecture().consideringAllDependencies()
            .layer("Domain").definedBy("com.gestionlivre.tp_gestion_livre.domain..")
            .layer("Driving").definedBy("com.gestionlivre.tp_gestion_livre.infrastructure.driving..")
            .layer("Driven").definedBy("com.gestionlivre.tp_gestion_livre.infrastructure.driven..")
            .layer("Application").definedBy("com.gestionlivre.tp_gestion_livre.infrastructure.application..", "com.gestionlivre.tp_gestion_livre")
            .layer("Standard API").definedBy("java..", "kotlin..", "kotlinx..", "org.jetbrains.annotations..", "org.springframework..", "jakarta..")
            .withOptionalLayers(true)
            .whereLayer("Domain").mayOnlyAccessLayers("Standard API")
            .whereLayer("Driving").mayOnlyAccessLayers("Domain", "Standard API")
            .whereLayer("Driven").mayOnlyAccessLayers("Domain", "Standard API")
            .whereLayer("Application").mayOnlyAccessLayers("Domain", "Driving", "Driven", "Standard API")

        rule.check(importedClasses)
    }
})
