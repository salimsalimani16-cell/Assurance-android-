package com.assurauto.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.assurauto.app.model.Conducteur
import com.assurauto.app.model.Vehicule
import com.assurauto.app.ui.AssurAutoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EcranFormulaire(viewModel: AssurAutoViewModel, onContinuer: () -> Unit) {
    var marque by remember { mutableStateOf(viewModel.vehicule.marque) }
    var modele by remember { mutableStateOf(viewModel.vehicule.modele) }
    var annee by remember { mutableStateOf(viewModel.vehicule.anneeFabrication.toString()) }
    var immatriculation by remember { mutableStateOf(viewModel.vehicule.immatriculation) }
    var valeur by remember { mutableStateOf(if (viewModel.vehicule.valeurVehicule > 0) viewModel.vehicule.valeurVehicule.toString() else "") }

    var nomComplet by remember { mutableStateOf(viewModel.conducteur.nomComplet) }
    var ville by remember { mutableStateOf(viewModel.conducteur.ville) }
    var telephone by remember { mutableStateOf(viewModel.conducteur.telephone) }
    var email by remember { mutableStateOf(viewModel.conducteur.email) }
    var experience by remember { mutableStateOf(viewModel.conducteur.anneesExperience.toString()) }

    Scaffold(topBar = { TopAppBar(title = { Text("Informations véhicule & conducteur") }) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Véhicule", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(value = marque, onValueChange = { marque = it }, label = { Text("Marque (ex: Renault)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = modele, onValueChange = { modele = it }, label = { Text("Modèle (ex: Symbol)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = annee, onValueChange = { annee = it }, label = { Text("Année de fabrication") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = immatriculation, onValueChange = { immatriculation = it }, label = { Text("Numéro d'immatriculation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = valeur, onValueChange = { valeur = it }, label = { Text("Valeur du véhicule (DA)") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(8.dp))
            Text("Conducteur", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(value = nomComplet, onValueChange = { nomComplet = it }, label = { Text("Nom complet") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = ville, onValueChange = { ville = it }, label = { Text("Ville") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = telephone, onValueChange = { telephone = it }, label = { Text("Téléphone") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = experience, onValueChange = { experience = it }, label = { Text("Années d'expérience de conduite") }, modifier = Modifier.fillMaxWidth())

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    viewModel.mettreAJourVehicule(
                        Vehicule(
                            marque = marque,
                            modele = modele,
                            anneeFabrication = annee.toIntOrNull() ?: 2020,
                            immatriculation = immatriculation,
                            valeurVehicule = valeur.toDoubleOrNull() ?: 0.0
                        )
                    )
                    viewModel.mettreAJourConducteur(
                        Conducteur(
                            nomComplet = nomComplet,
                            ville = ville,
                            telephone = telephone,
                            email = email,
                            anneesExperience = experience.toIntOrNull() ?: 0
                        )
                    )
                    onContinuer()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Obtenir mon devis")
            }
        }
    }
}
