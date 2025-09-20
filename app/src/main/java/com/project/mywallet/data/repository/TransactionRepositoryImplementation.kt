package com.project.mywallet.data.repository

import android.util.Log
import com.project.mywallet.data.model.Transaction
import com.project.mywallet.data.remote.FinanceApiService
import com.project.mywallet.data.remote.TransactionDto

/**
 * Implementação concreta de TransactionRepository
 * Essa classe resgata dados através da API remota
 */
class TransactionRepositoryImplementation(
    private val apiService: FinanceApiService
) : TransactionRepository {
    override suspend fun getTransactions(): List<Transaction> {
        return try {
            val transactionDtos = apiService.getTransaction()
            transactionDtos.map { dto -> dto.toDomainModel() }
        } catch (e: Exception) {
            Log.e("RepositoryImpl", "Falhou ao buscar dados da transação ${e.message}")
            emptyList()
        }
    }
}

private fun TransactionDto.toDomainModel(): Transaction {
    return Transaction(
        id = this.id,
        description = this.description,
        amount = this.amount,
        type = this.type,
        date = this.date,
        category = this.category
    )
}
