package com.assurauto.app.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // ⚠️ Remplacez par l'URL réelle de votre backend déployé (HTTPS obligatoire)
    private const val BASE_URL = "https://votre-backend-assurauto.com/"

    val api: ApiAssurAuto by lazy {
        val client = OkHttpClient.Builder().build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiAssurAuto::class.java)
    }
}
