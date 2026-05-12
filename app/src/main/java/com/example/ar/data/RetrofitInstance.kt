package com.example.ar.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    // 10.0.2.2 هي الـ IP ديال الـ PC من وسط الـ Emulator
    // والـ Port هو 8081 كيما حددتي فـ Spring Boot
    private const val BASE_URL = "http://10.0.2.2:8081/"

    val api: ProductApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductApi::class.java)
    }
}