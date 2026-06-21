package com.assurauto.app.data

import com.assurauto.app.model.FormuleAssurance
import com.assurauto.app.model.Vehicule
import java.time.Year

/**
 * Calculateur de prime d'assurance simplifié.
 * NOTE: la grille tarifaire réelle doit être fournie par votre service actuariel
 * / vos partenaires assureurs agréés (CNA). Ceci est un exemple illustratif.
 */
object CalculateurPrime {

    private const val PRIME_BASE_DA = 12000.0 // base annuelle en Dinars Algériens

    fun calculer(vehicule: Vehicule, formule: FormuleAssurance, anneesExperience: Int): Double {
        val ageVehicule = Year.now().value - vehicule.anneeFabrication
        val coefAge = when {
            ageVehicule <= 2 -> 1.3
            ageVehicule <= 5 -> 1.1
            ageVehicule <= 10 -> 1.0
            else -> 0.9
        }

        val coefValeur = 1 + (vehicule.valeurVehicule / 1_000_000.0) * 0.15

        val coefExperience = when {
            anneesExperience < 2 -> 1.4
            anneesExperience < 5 -> 1.15
            else -> 1.0
        }

        val coefUsage = when (vehicule.usage) {
            "Taxi" -> 1.8
            "Transport de marchandises" -> 1.6
            else -> 1.0
        }

        val prime = PRIME_BASE_DA *
            formule.coefficient *
            coefAge *
            coefValeur *
            coefExperience *
            coefUsage

        return Math.round(prime / 100.0) * 100.0 // arrondi à 100 DA près
    }
}
