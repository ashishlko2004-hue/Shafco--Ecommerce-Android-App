package com.example.shafco.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "cart_table")
data class CartEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productName: String,
    val productPrice: String,
    val quantity: Int,
    val imageResId: Int
)
