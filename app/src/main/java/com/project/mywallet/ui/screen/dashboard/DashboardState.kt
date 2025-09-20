package com.project.mywallet.ui.screen.dashboard

import com.project.mywallet.data.model.Transaction

/**
 * Representa toda a informação que precisa ser renderizada na dashboard
 */
data class DashboardState (
    val transactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)