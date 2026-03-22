package com.sat.sathfeatureapplication.Data

import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("product")
    suspend fun getProductLists(): Response<List<Product>>
}