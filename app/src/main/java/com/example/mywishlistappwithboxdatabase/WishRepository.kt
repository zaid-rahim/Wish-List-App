package com.example.mywishlistappwithboxdatabase

import kotlinx.coroutines.flow.Flow

class WishRepository (val wishDAO: WishDAO){
    suspend fun addWish(wish: Wish){
        wishDAO.insertWish(wish)
    }
    suspend fun updateWish(wish: Wish){
        wishDAO.updateAWish(wish)
    }
    suspend fun deleteWish(wish: Wish){
        wishDAO.deleteWish(wish)
    }
    fun getAllWishes():Flow<List<Wish>> = wishDAO.getAllWishes()

    fun getWishById(id: Long): Flow<Wish> = wishDAO.getWishById(id)
}