package com.sat.sathfeatureapplication.Domain

import com.sat.sathfeatureapplication.Data.ApiService
import com.sat.sathfeatureapplication.Data.Product
import retrofit2.Response

class ProductRepository(val api: ApiService) {
    suspend fun getProducts(): Response<List<Product>>{
        return api.getProductLists()
    }
}