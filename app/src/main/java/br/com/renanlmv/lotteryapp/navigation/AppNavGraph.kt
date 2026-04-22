package br.com.renanlmv.lotteryapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import br.com.renanlmv.lotteryapp.ui.screens.NumberAmountScreen
import br.com.renanlmv.lotteryapp.ui.screens.ResultScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "input"      // o texto aqui determina qual composable sera a tela inicial
    ) {
        composable(route = "input") {
            NumberAmountScreen(
                onNavigateToGenerateNumbers = { navController.navigate("result/$it") } // it referencia o valor que está chegando como parametro
            )
        }
        composable(
            route = "result/{amount}",
            arguments = listOf(
                navArgument("amount") {
                    type = NavType.IntType
                    defaultValue = 6
                }
            )
        ) {
            val amount = it.arguments?.getInt("amount") ?: 6

            ResultScreen(
                amount = amount,
                onBackNavigate = { navController.popBackStack() }
            )
        }
    }

}