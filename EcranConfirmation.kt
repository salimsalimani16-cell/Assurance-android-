package com.assurauto.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.assurauto.app.ui.AssurAutoViewModel

@Composable
fun EcranConfirmation(viewModel: AssurAutoViewModel, onTerminer: () -> Unit) {
    val police = viewModel.policeEmise

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(72.dp))
        Spacer(Modifier.height(16.dp))
        Text("Votre véhicule est assuré !", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        police?.let {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("N° de police : ${it.numeroPolice}")
                    Text("Véhicule : ${it.devis.vehicule.marque} ${it.devis.vehicule.modele}")
                    Text("Formule : ${it.devis.formule.libelle}")
                    Text("Prime payée : %.0f DA".format(it.devis.primeAnnuelleDA))
                    Text("Émise le : ${it.dateEmission}")
                    Text("Valable jusqu'au : ${it.dateExpiration}")
                }
            }
        }

        Spacer(Modifier.height(24.dp))
        Button(onClick = onTerminer, modifier = Modifier.fillMaxWidth()) {
            Text("Retour à l'accueil")
        }
    }
}
