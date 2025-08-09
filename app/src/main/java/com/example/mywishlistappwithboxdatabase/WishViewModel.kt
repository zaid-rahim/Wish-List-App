package com.example.mywishlistappwithboxdatabase

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(
  //  private val wishRepository: WishRepository = WishRepository(WishDatabase.getDatabase().wishDOA())
    private val wishRepository: WishRepository=Graph.wishRepository,
):ViewModel() {
    var wishTitle by mutableStateOf( "")
    var wishDescription by mutableStateOf( "")

    fun wishTitleChange(newTitle: String) {
        wishTitle = newTitle
    }
    fun wishDescriptionChange(newDescription: String) {
        wishDescription = newDescription
    }
    lateinit var getAllWishes:Flow<List<Wish>>
    init {
        viewModelScope.launch {
            getAllWishes=wishRepository.getAllWishes()
        }
    }

    fun addWish(wish: Wish) {
        viewModelScope.launch (Dispatchers.IO){
            wishRepository.addWish(wish)
        }
    }
    fun updateWish(wish: Wish) {
        viewModelScope.launch(Dispatchers.IO) {
            wishRepository.updateWish(wish)

        }
    }
    fun deleteWish(wish: Wish) {
        viewModelScope.launch (Dispatchers.IO){
            wishRepository.deleteWish(wish)
        }
    }
    fun getWishById(id: Long): Flow<Wish> {
        return wishRepository.getWishById(id)
    }
}