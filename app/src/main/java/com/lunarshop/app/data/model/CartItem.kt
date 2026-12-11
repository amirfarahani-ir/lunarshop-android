package com.lunarshop.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey
    val productId: Int,
    val name: String,
    val price: String,
    val imageUrl: String,
    var quantity: Int,
    val stockStatus: String
)
