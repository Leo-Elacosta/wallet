package com.project.mywallet

import com.project.mywallet.data.remote.RetrofitClient
import com.project.mywallet.data.repository.TransactionRepository
import com.project.mywallet.data.repository.TransactionRepositoryImplementation

/**
 * Um singleton simples para injeção de dependencia manual
 */
object AppContainer {
    private val apiService = RetrofitClient.apiService
    val transactionRepository: TransactionRepository = TransactionRepositoryImplementation(apiService)
}