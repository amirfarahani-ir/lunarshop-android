package com.lunarshop.app.data.model

import com.google.gson.annotations.SerializedName

data class Product(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("slug")
    val slug: String,
    
    @SerializedName("permalink")
    val permalink: String,
    
    @SerializedName("type")
    val type: String,
    
    @SerializedName("status")
    val status: String,
    
    @SerializedName("featured")
    val featured: Boolean,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("short_description")
    val shortDescription: String,
    
    @SerializedName("sku")
    val sku: String,
    
    @SerializedName("price")
    val price: String,
    
    @SerializedName("regular_price")
    val regularPrice: String,
    
    @SerializedName("sale_price")
    val salePrice: String,
    
    @SerializedName("on_sale")
    val onSale: Boolean,
    
    @SerializedName("stock_status")
    val stockStatus: String,
    
    @SerializedName("stock_quantity")
    val stockQuantity: Int?,
    
    @SerializedName("categories")
    val categories: List<Category>,
    
    @SerializedName("images")
    val images: List<ProductImage>,
    
    @SerializedName("attributes")
    val attributes: List<ProductAttribute>?,
    
    @SerializedName("average_rating")
    val averageRating: String,
    
    @SerializedName("rating_count")
    val ratingCount: Int
)

data class ProductImage(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("src")
    val src: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("alt")
    val alt: String
)

data class ProductAttribute(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("options")
    val options: List<String>
)
