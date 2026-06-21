package com.assurauto.app.network

import retrofit2.http.Body
import retrofit2.http.POST

data class PaymentIntentRequest(
    val montantDA: Long,       // montant en centimes/unité minimale, ex: 1500000 = 15000.00 DA
    val devise: String = "usd", // Stripe ne supporte pas le DZD nativement -> conversion DA->USD/EUR côté backend
    val devisId: String,
    val emailClient: String
)

data class PaymentIntentResponse(
    val clientSecret: String,
    val publishableKey: String,
    val paymentIntentId: String
)

interface ApiAssurAuto {
    @POST("api/create-payment-intent")
    suspend fun creerPaymentIntent(@Body request: PaymentIntentRequest): PaymentIntentResponse
}
