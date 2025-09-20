package com.project.mywallet.data.repository

import com.project.mywallet.data.model.Transaction

/**
 * Interface para a camada de dados que lida com as operações de transação
 * isso define o conexão para os dados
 */
interface TransactionRepository {

    /**
     * Busca a lista de transações da fonte dos dados
     */
    suspend fun getTransactions(): List<Transaction>
}