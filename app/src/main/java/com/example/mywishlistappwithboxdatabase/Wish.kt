package com.example.mywishlistappwithboxdatabase

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "wish_table")
data class Wish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "wish-title")
    val title: String= "",
    @ColumnInfo(name = "wish-description")
    val description: String = "",
   // val imageUrl: String = "",
   // val price: Double = 0.0,
)
object DummyWish {
    val wishList = listOf(

            Wish(
                title = "Iphone Wish",
                description = "This is a dummy wish for testing purposes."
            ),
            Wish(
                title = "Watch Wish",
                description = "This is a dummy wish for testing purposes."
            )

    )
}
