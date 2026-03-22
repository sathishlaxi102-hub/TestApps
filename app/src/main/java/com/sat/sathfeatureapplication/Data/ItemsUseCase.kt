package com.sat.sathfeatureapplication.Data

import com.sat.sathfeatureapplication.Domain.ProductRepository
import retrofit2.Response

class ItemsUseCase(val repo: ProductRepository) {
    suspend operator fun invoke(): Response<List<Product>>{
        return repo.getProducts()
    }
}