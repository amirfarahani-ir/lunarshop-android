package com.lunarshop.app.data.model

import com.google.gson.annotations.SerializedName

data class Order(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("parent_id")
    val parentId: Int,
    
    @SerializedName("status")
    val status: String,
    
    @SerializedName("currency")
    val currency: String,
    
    @SerializedName("date_created")
    val dateCreated: String,
    
    @SerializedName("date_modified")
    val dateModified: String,
    
    @SerializedName("total")
    val total: String,
    
    @SerializedName("subtotal")
    val subtotal: String,
    
    @SerializedName("total_tax")
    val totalTax: String,
    
    @SerializedName("shipping_total")
    val shippingTotal: String,
    
    @SerializedName("line_items")
    val lineItems: List<OrderLineItem>,
    
    @SerializedName("billing")
    val billing: Address,
    
    @SerializedName("shipping")
    val shipping: Address,
    
    @SerializedName("payment_method")
    val paymentMethod: String,
    
    @SerializedName("payment_method_title")
    val paymentMethodTitle: String
)

data class OrderLineItem(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("product_id")
    val productId: Int,
    
    @SerializedName("quantity")
    val quantity: Int,
    
    @SerializedName("subtotal")
    val subtotal: String,
    
    @SerializedName("total")
    val total: String,
    
    @SerializedName("price")
    val price: String,
    
    @SerializedName("image")
    val image: ProductImage?
)

data class CreateOrderRequest(
    @SerializedName("customer_id")
    val customerId: Int,
    
    @SerializedName("payment_method")
    val paymentMethod: String,
    
    @SerializedName("payment_method_title")
    val paymentMethodTitle: String,
    
    @SerializedName("set_paid")
    val setPaid: Boolean,
    
    @SerializedName("billing")
    val billing: Address,
    
    @SerializedName("shipping")
    val shipping: Address,
    
    @SerializedName("line_items")
    val lineItems: List<CreateOrderLineItem>
)

data class CreateOrderLineItem(
    @SerializedName("product_id")
    val productId: Int,
    
    @SerializedName("quantity")
    val quantity: Int
)
