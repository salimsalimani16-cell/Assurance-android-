package com.assurauto.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.assurauto.app.data.CalculateurPrime
import com.assurauto.app.model.*
import com.assurauto.app.network.PaymentIntentRequest
import com.assurauto.app.network.PaymentIntentResponse
import com.assurauto.app.network.RetrofitClient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AssurAutoViewModel : ViewModel() {

    var vehicule by mutableStateOf(Vehicule())
    var conducteur by mutableStateOf(Conducteur())
    var formuleChoisie by mutableStateOf(FormuleAssurance.TIERS_PLUS)
    var devisActuel by mutableStateOf<Devis?>(null)

    var paymentIntentResponse by mutableStateOf<PaymentIntentResponse?>(null)
    var chargementPaiement by mutableStateOf(false)
    var erreur by mutableStateOf<String?>(null)
    var policeEmise by mutableStateOf<PoliceAssurance?>(null)

    fun mettreAJourVehicule(v: Vehicule) { vehicule = v }
    fun mettreAJourConducteur(c: Conducteur) { conducteur = c }

    fun calculerDevis(formule: FormuleAssurance) {
        formuleChoisie = formule
        val prime = CalculateurPrime.calculer(vehicule, formule, conducteur.anneesExperience)
        devisActuel = Devis(
            vehicule = vehicule,
            conducteur = conducteur,
            formule = formule,
            primeAnnuelleDA = prime
        )
    }

    /**
     * Demande au backend de créer un PaymentIntent Stripe pour ce devis.
     * Le backend convertit le montant DA -> devise Stripe et retourne le client_secret.
     */
    fun initierPaiement() {
        val devis = devisActuel ?: return
        chargementPaiement = true
        erreur = null

        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.creerPaymentIntent(
                    PaymentIntentRequest(
                        montantDA = (devis.primeAnnuelleDA * 100).toLong(),
                        devisId = devis.id,
                        emailClient = conducteur.email
                    )
                )
                paymentIntentResponse = response
            } catch (e: Exception) {
                erreur = "Erreur de connexion au serveur de paiement : ${e.message}"
            } finally {
                chargementPaiement = false
            }
        }
    }

    fun confirmerPaiementReussi() {
        val devis = devisActuel ?: return
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE)
        val dateEmission = Calendar.getInstance()
        val dateExpiration = Calendar.getInstance().apply { add(Calendar.YEAR, 1) }

        policeEmise = PoliceAssurance(
            devis = devis,
            numeroPolice = "AADZ-${(100000..999999).random()}",
            dateEmission = sdf.format(dateEmission.time),
            dateExpiration = sdf.format(dateExpiration.time),
            statutPaiement = "PAYE"
        )
    }

    fun reinitialiserErreurPaiement() {
        erreur = null
    }
}
