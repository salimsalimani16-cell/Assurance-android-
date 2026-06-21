package com.assurauto.app.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.assurauto.app.ui.screens.*

object Routes {
    const val FORMULAIRE = "formulaire"
    const val DEVIS = "devis"
    const val PAIEMENT = "paiement"
    const val CONFIRMATION = "confirmation"
}

@Composable
fun AssurAutoNavHost() {
    val navController: NavHostController = rememberNavController()
    val viewModel: AssurAutoViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.FORMULAIRE) {
        composable(Routes.FORMULAIRE) {
            EcranFormulaire(viewModel) { navController.navigate(Routes.DEVIS) }
        }
        composable(Routes.DEVIS) {
            EcranDevis(viewModel) { navController.navigate(Routes.PAIEMENT) }
        }
        composable(Routes.PAIEMENT) {
            EcranPaiement(viewModel) { navController.navigate(Routes.CONFIRMATION) }
        }
        composable(Routes.CONFIRMATION) {
            EcranConfirmation(viewModel) {
                navController.popBackStack(Routes.FORMULAIRE, inclusive = false)
            }
        }
    }
}
