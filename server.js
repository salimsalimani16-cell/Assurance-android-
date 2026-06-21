/**
 * Backend minimal AssurAuto - création de PaymentIntent Stripe
 *
 * IMPORTANT :
 * - Stripe ne traite pas le DZD (Dinar Algérien). Vous devez convertir le montant
 *   vers une devise supportée (USD, EUR...) avant l'appel, en utilisant un taux
 *   de change que VOUS définissez/mettez à jour régulièrement (voir TAUX_CHANGE_DA ci-dessous).
 * - Pour encaisser réellement de l'argent en Algérie, vérifiez vos obligations
 *   réglementaires (Banque d'Algérie, contrôle des changes) avant la mise en production.
 *   Une alternative locale est SATIM/CIB (paiement interbancaire algérien).
 *
 * Installation :
 *   npm install express stripe cors dotenv
 *   STRIPE_SECRET_KEY=sk_live_xxx node server.js
 */

require("dotenv").config();
const express = require("express");
const cors = require("cors");
const Stripe = require("stripe");

const app = express();
app.use(cors());
app.use(express.json());

const stripe = Stripe(process.env.STRIPE_SECRET_KEY);
const STRIPE_PUBLISHABLE_KEY = process.env.STRIPE_PUBLISHABLE_KEY;

// ⚠️ À synchroniser régulièrement avec un vrai taux de change (ex: API Banque d'Algérie)
const TAUX_CHANGE_DA_VERS_USD = 135; // 1 USD ≈ 135 DA (exemple, à ajuster)

app.post("/api/create-payment-intent", async (req, res) => {
  try {
    const { montantDA, devisId, emailClient } = req.body;

    if (!montantDA || montantDA <= 0) {
      return res.status(400).json({ error: "Montant invalide" });
    }

    // montantDA est en centimes de DA (ex: 1500000 = 15000.00 DA)
    const montantUSDCents = Math.round((montantDA / 100 / TAUX_CHANGE_DA_VERS_USD) * 100);

    const paymentIntent = await stripe.paymentIntents.create({
      amount: montantUSDCents,
      currency: "usd",
      automatic_payment_methods: { enabled: true }, // accepte Visa, MasterCard, etc.
      receipt_email: emailClient || undefined,
      metadata: {
        devisId: devisId || "inconnu",
        montantOriginalDA: montantDA,
      },
    });

    res.json({
      clientSecret: paymentIntent.client_secret,
      publishableKey: STRIPE_PUBLISHABLE_KEY,
      paymentIntentId: paymentIntent.id,
    });
  } catch (err) {
    console.error(err);
    res.status(500).json({ error: err.message });
  }
});

// Webhook Stripe (recommandé en production pour confirmer le paiement côté serveur)
app.post("/api/webhook", express.raw({ type: "application/json" }), (req, res) => {
  const sig = req.headers["stripe-signature"];
  try {
    const event = stripe.webhooks.constructEvent(
      req.body,
      sig,
      process.env.STRIPE_WEBHOOK_SECRET
    );

    if (event.type === "payment_intent.succeeded") {
      const intent = event.data.object;
      // TODO: marquer la police comme payée dans votre base de données
      console.log("Paiement confirmé pour devis:", intent.metadata.devisId);
    }

    res.json({ received: true });
  } catch (err) {
    console.error("Erreur webhook:", err.message);
    res.status(400).send(`Webhook Error: ${err.message}`);
  }
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Serveur AssurAuto démarré sur le port ${PORT}`));
