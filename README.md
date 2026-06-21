# AssurAuto DZ — App Android d'assurance auto en ligne (Algérie)

## ⚠️ Points réglementaires à valider avant publication

1. **Activité d'assurance/courtage** : en Algérie, l'assurance est encadrée par le
   Conseil National des Assurances (CNA). Pour vendre/distribuer de l'assurance,
   vous devez être un assureur agréé ou un courtier agréé, ou avoir un partenariat
   contractuel avec un assureur agréé qui émettra réellement les polices.
2. **Paiement par carte internationale (Visa/MasterCard) via Stripe** :
   - Stripe ne supporte pas le règlement direct en DZD ni les comptes marchands
     algériens. Le paiement se fait en devise étrangère (USD/EUR), ce qui implique
     des questions de contrôle des changes côté algérien.
   - Pour un usage 100% local conforme, l'alternative recommandée est une
     intégration **SATIM/CIB** (carte interbancaire algérienne) — je peux fournir
     ce module si vous le souhaitez.
3. **Protection des données personnelles** : conformez-vous à la loi algérienne
   18-07 relative à la protection des données à caractère personnel.

## Structure du projet

```
AssurAuto/
├── app/                     → Application Android (Kotlin + Jetpack Compose)
│   └── .../ui/screens/      → Formulaire, Devis, Paiement, Confirmation
│   └── .../data/            → Calcul de la prime
│   └── .../network/         → Appels vers le backend
└── backend/                 → Serveur Node.js (création des PaymentIntent Stripe)
```

## Démarrage du backend

```bash
cd backend
npm install
# Créez un fichier .env avec :
# STRIPE_SECRET_KEY=sk_test_xxx
# STRIPE_PUBLISHABLE_KEY=pk_test_xxx
# STRIPE_WEBHOOK_SECRET=whsec_xxx
npm start
```

Déployez ensuite ce backend (Render, Railway, AWS, VPS...) avec **HTTPS obligatoire**,
puis mettez à jour `BASE_URL` dans :
`app/src/main/java/com/assurauto/app/network/RetrofitClient.kt`

## Démarrage de l'app Android

1. Ouvrez le dossier `AssurAuto/` dans Android Studio (dernière version stable).
2. Laissez Gradle synchroniser les dépendances.
3. Lancez sur un émulateur ou un appareil physique (minSdk 24, soit Android 7+).

## Prochaines étapes suggérées

- Brancher un vrai catalogue de tarifs assureur (au lieu du calcul illustratif dans `CalculateurPrime.kt`).
- Ajouter l'authentification utilisateur (email/téléphone + OTP).
- Générer un PDF de la police (attestation d'assurance) après paiement.
- Ajouter le mode SATIM/CIB en complément de Stripe pour le marché local.
- Stocker les polices émises dans une vraie base de données (Firebase, PostgreSQL...).
