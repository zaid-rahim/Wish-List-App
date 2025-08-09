package com.example.mywishlistappwithboxdatabase

import android.content.Context
import androidx.room.Room

object Graph {
    lateinit var database: WishDatabase

    val wishRepository by lazy {
        WishRepository(wishDAO = database.wishDOA())
    }
    fun provide(context: Context){
        database= Room
            .databaseBuilder(
                context,
                WishDatabase::class.java,
                "wish.db")
            .build()
    }
}