package com.sat.sathfeatureapplication.Presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sat.sathfeatureapplication.Data.Product
import com.sat.sathfeatureapplication.Domain.ProductRepository
import retrofit2.Response

class ItemViewModel(val repository: ProductRepository): ViewModel() {
    private val listData = MutableLiveData<Response<List<Product>>>()
    val list: LiveData<Response<List<Product>>> = listData
    suspend fun ProductsList() {
        var result = repository.getProducts()
        if (result.isSuccessful){
            listData.postValue(result.body() as Response<List<Product>>?)
        }
    }
}