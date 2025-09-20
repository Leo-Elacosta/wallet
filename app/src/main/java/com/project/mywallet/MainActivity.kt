package com.project.mywallet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.project.mywallet.ui.screen.dashboard.DashboardScreen
import com.project.mywallet.ui.screen.dashboard.DashboardViewModel
import com.project.mywallet.ui.screen.dashboard.DashboardViewModelFactory
import com.project.mywallet.ui.theme.MyWalletTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //puxa o repositorio do AppContainer
        val repository = AppContainer.transactionRepository
        //criação da catory
        val viewModelFactory = DashboardViewModelFactory(repository)

        setContent {
            MyWalletTheme {
                DashboardScreen(
                    viewModel = viewModel<DashboardViewModel>(factory = viewModelFactory)
                )
            }
        }
    }
}
