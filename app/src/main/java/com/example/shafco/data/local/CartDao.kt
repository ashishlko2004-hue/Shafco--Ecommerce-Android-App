package com.example.shafco.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    // 1. Fetch all items live from cart table
    @Query("SELECT * FROM cart_table")
    fun getAllCartItems(): Flow<List<CartEntity>>

    // 2. Insert item (Replace if already exists)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(item: CartEntity)

    // 3. Delete specific item
    @Delete
    suspend fun deleteCartItem(item: CartEntity)

    // 4. Clear entire cart
    @Query("DELETE FROM cart_table")
    suspend fun clearCart()
}
