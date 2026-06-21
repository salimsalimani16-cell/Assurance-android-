package com.assurauto.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.assurauto.app.model.FormuleAssurance
import com.assurauto.app.ui.AssurAutoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranDevis(viewModel: AssurAutoViewModel, onChoisirFormule: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Choisissez votre formule") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(FormuleAssurance.values()) { formule ->
                val prime = com.assurauto.app.data.CalculateurPrime.calculer(
                    viewModel.vehicule, formule, viewModel.conducteur.anneesExperience
                )
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(formule.libelle, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text("%.0f DA / an".format(prime), style = MaterialTheme.typography.headlineSmall)
                        Spacer(Modifier.height(8.dp))
                        Button(onClick = {
                            viewModel.calculerDevis(formule)
                            onChoisirFormule()
                        }) {
                            Text("Choisir cette formule")
                        }
                    }
                }
            }
        }
    }
}
