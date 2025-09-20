package com.project.mywallet.data.model

/**
 * Representa uma única transação dentro do dominio do aplicativo
 * Este é o model que a UI e a lógica vão interagir
 */
data class Transaction (
    val id: String,
    val description: String,
    val amount: Double,
    val type: String,
    val date: Long,
    val category: String
)