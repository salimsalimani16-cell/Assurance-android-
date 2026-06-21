package com.assurauto.app.ui.screens

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.assurauto.app.ui.AssurAutoViewModel
import com.stripe.android.PaymentConfiguration
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult

/**
 * Écran de paiement utilisant Stripe PaymentSheet.
 * PaymentSheet gère nativement la saisie sécurisée des cartes Visa / MasterCard,
 * la validation 3D Secure, et le stockage PCI-DSS compliant des données de carte.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranPaiement(viewModel: AssurAutoViewModel, onPaiementReussi: () -> Unit) {
    val context = LocalContext.current
    var paymentSheet: PaymentSheet? by remember { mutableStateOf(null) }
    var messageStatut by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        viewModel.initierPaiement()
    }

    LaunchedEffect(viewModel.paymentIntentResponse) {
        val response = viewModel.paymentIntentResponse
        if (response != null) {
            PaymentConfiguration.init(context, response.publishableKey)
            paymentSheet = PaymentSheet(context as Activity) { result ->
                when (result) {
                    is PaymentSheetResult.Completed -> {
                        viewModel.confirmerPaiementReussi()
                        onPaiementReussi()
                    }
                    is PaymentSheetResult.Canceled -> messageStatut = "Paiement annulé."
                    is PaymentSheetResult.Failed -> messageStatut = "Échec : ${result.error.message}"
                }
            }
        }
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Paiement sécurisé") }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(24.dp).fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
        ) {
            val devis = viewModel.devisActuel
            if (devis != null) {
                Text("Montant à payer", style = MaterialTheme.typography.titleMedium)
                Text("%.0f DA".format(devis.primeAnnuelleDA), style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Le montant est converti automatiquement par notre passerelle de paiement Stripe.",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(24.dp))

            when {
                viewModel.chargementPaiement -> CircularProgressIndicator()
                viewModel.erreur != null -> {
                    Text(viewModel.erreur ?: "", color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { viewModel.reinitialiserErreurPaiement(); viewModel.initierPaiement() }) {
                        Text("Réessayer")
                    }
                }
                paymentSheet != null -> {
                    Button(onClick = {
                        val response = viewModel.paymentIntentResponse!!
                        paymentSheet?.presentWithPaymentIntent(
                            response.clientSecret,
                            PaymentSheet.Configuration(
                                merchantDisplayName = "AssurAuto DZ",
                                allowsDelayedPaymentMethods = false
                            )
                        )
                    }) {
                        Text("Payer par carte Visa / MasterCard")
                    }
                }
                else -> Text("Préparation du paiement...")
            }

            messageStatut?.let {
                Spacer(Modifier.height(12.dp))
                Text(it, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
