// Arquivo: build.gradle.kts (Nível do Projeto)

// Define os plugins que estarão disponíveis para todos os módulos
// As versões são lidas do arquivo libs.versions.toml
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.jetbrains.kotlin.android) apply false
}