package com.lunarshop.app.data.model

import com.google.gson.annotations.SerializedName

data class Category(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("slug")
    val slug: String,
    
    @SerializedName("parent")
    val parent: Int,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("display")
    val display: String,
    
    @SerializedName("image")
    val image: CategoryImage?,
    
    @SerializedName("count")
    val count: Int
)

data class CategoryImage(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("src")
    val src: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("alt")
    val alt: String
)
