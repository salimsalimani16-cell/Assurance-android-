package com.assurauto.app.model

/**
 * Informations sur le véhicule à assurer
 */
data class Vehicule(
    val marque: String = "",
    val modele: String = "",
    val anneeFabrication: Int = 2020,
    val immatriculation: String = "",
    val valeurVehicule: Double = 0.0,
    val energie: String = "Essence", // Essence, Diesel, Électrique, Hybride
    val usage: String = "Personnel" // Personnel, Taxi, Transport de marchandises
)

/**
 * Informations sur le conducteur / assuré
 */
data class Conducteur(
    val nomComplet: String = "",
    val dateNaissance: String = "",
    val numeroPermis: String = "",
    val anneesExperience: Int = 0,
    val ville: String = "",
    val telephone: String = "",
    val email: String = ""
)

/**
 * Formules d'assurance disponibles
 */
enum class FormuleAssurance(val libelle: String, val coefficient: Double) {
    RC_SEULE("Responsabilité Civile (minimum légal)", 1.0),
    TIERS_PLUS("Tiers + Vol/Incendie", 1.6),
    TOUS_RISQUES("Tous Risques", 2.4)
}

/**
 * Devis calculé pour un véhicule + formule donnée
 */
data class Devis(
    val vehicule: Vehicule,
    val conducteur: Conducteur,
    val formule: FormuleAssurance,
    val primeAnnuelleDA: Double,
    val id: String = java.util.UUID.randomUUID().toString()
)

/**
 * Police d'assurance émise après paiement réussi
 */
data class PoliceAssurance(
    val devis: Devis,
    val numeroPolice: String,
    val dateEmission: String,
    val dateExpiration: String,
    val statutPaiement: String // "PAYE", "EN_ATTENTE", "ECHEC"
)
