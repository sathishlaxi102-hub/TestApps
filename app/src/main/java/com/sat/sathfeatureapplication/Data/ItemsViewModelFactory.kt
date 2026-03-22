package com.sat.sathfeatureapplication.Data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sat.sathfeatureapplication.Domain.ProductRepository
import com.sat.sathfeatureapplication.Presentation.ItemViewModel

class ItemsViewModelFactory(): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val api = RetrofitInstance.api
        val repository = ProductRepository(api)
        return ItemViewModel(repository) as T
    }
}