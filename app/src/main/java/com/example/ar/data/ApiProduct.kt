package com.example.ar.data

data class ApiProduct(
    val id: Long? = null,
    val name: String,   // تأكد بلي هي name ماشي title
    val price: Double,
    val imagePath: String? = null // إلا كنتي دايرها فـ الـ Backend
)