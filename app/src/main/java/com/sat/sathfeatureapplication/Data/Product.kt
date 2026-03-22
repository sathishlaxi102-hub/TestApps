package com.sat.sathfeatureapplication.Data

data class Product(
    var id:Int,
    var name: String,
    var data: ProductData
)
data class ProductData(
    var color: String,
    var capacity: String
)