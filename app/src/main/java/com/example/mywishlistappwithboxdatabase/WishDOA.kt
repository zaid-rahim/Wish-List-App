package com.example.mywishlistappwithboxdatabase

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDAO {
    @Query("SELECT * FROM wish_table ORDER BY id ASC")
    abstract fun getAllWishes(): Flow<List<Wish>>

    @Query("SELECT * FROM wish_table WHERE id = :id")
    abstract fun getWishById(id: Long): Flow<Wish>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract fun insertWish(wishEntity: Wish)

    @Update
    abstract fun updateAWish(wishEntity: Wish)

    @Delete
    abstract fun deleteWish(wishEntity: Wish)

}