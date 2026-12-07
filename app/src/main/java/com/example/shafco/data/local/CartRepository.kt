package com.example.shafco.data.local

import kotlinx.coroutines.flow.Flow

class CartRepository(private val cartDao: CartDao) {

    val allCartItems: Flow<List<CartEntity>> = cartDao.getAllCartItems()

    suspend fun insertItem(item: CartEntity) {
        cartDao.insertCartItem(item)
    }

    suspend fun deleteItem(item: CartEntity) {
        cartDao.deleteCartItem(item)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
