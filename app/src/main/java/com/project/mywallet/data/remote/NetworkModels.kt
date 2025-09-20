package com.project.mywallet.data.remote

import com.google.gson.annotations.SerializedName

/**
 * Representa uma única transação financeira vinda da API
 * Isto é um Data Transfer Object (DTO)
 */
data class TransactionDto(

    @SerializedName("id")
    val id: String,

    @SerializedName("description")
    val description: String,

    @SerializedName("amount")
    val amount: Double,

    @SerializedName("type")
    val type: String,

    @SerializedName("date")
    val date: Long,

    @SerializedName("category")
    val category: String
)

/**
 * Representa a estrutura de dados para performar o request do login
 */
data class LoginRequest(
    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String
)

/**
 * Representa a resposta funcional do LoginRequest
 */
data class LoginResponse(
    @SerializedName("token")
    val token: String
)