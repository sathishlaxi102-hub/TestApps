package com.sat.sathfeatureapplication.Data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val BaseUrl = "https://api.restful-api.dev/"
    val api = Retrofit.Builder().baseUrl(BaseUrl)
        .addConverterFactory(GsonConverterFactory.create()).build()
        .create(ApiService::class.java)
}