package com.project.mywallet.ui.screen.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.mywallet.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DashboardViewModel(
    private val repository: TransactionRepository
): ViewModel() {

    //Estado mutável privado que só pode ser alterado através do viewModel
    private val _uiState = MutableStateFlow(DashboardState())

    //estado imutável publico que a UI pode observar
    val uiState: StateFlow<DashboardState> = _uiState.asStateFlow()

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        //lança a coroutine no scopo do viewModel
        viewModelScope.launch {
            //muda o estado Loading para true
            _uiState.update { it.copy(isLoading = true) }

            //Resgata dados do repository
            val result = repository.getTransactions()

            //atualiza o estado com o resultado e seta o loading para false
            _uiState.update { currentState ->
                currentState.copy(
                    transactions = result,
                    isLoading = false
                )
            }
        }
    }
}