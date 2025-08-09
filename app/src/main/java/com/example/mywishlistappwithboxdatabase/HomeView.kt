package com.example.mywishlistappwithboxdatabase

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.rememberDismissState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeView(
    viewModel: WishViewModel,
    navController: NavController
) {
    val context= LocalContext.current
    Scaffold (
        topBar = {
            AppBarView(
                title = "My Wish List",
                {
                    Toast.makeText(context,"Button Clicked",Toast.LENGTH_LONG).show()
                }
            )

            navController.navigateUp()

        },
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.padding(16.dp),
                onClick = {
                    navController.navigate(Screen.AddWish.route + "/0L")
                },
                contentColor = Color.White,
                backgroundColor = Color(0xFFDD1E5F)
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        }
    )
    {
        val wishlist= viewModel.getAllWishes.collectAsState(initial = listOf()).value
        LazyColumn (
            modifier = Modifier.fillMaxSize().padding(it),
        ){

           items(wishlist,
               key = { wish -> wish.id } // Use id as key for better performance
               ) {

               wish ->
               val dismisState= rememberDismissState(
                     confirmStateChange = { dismissValue ->
                          if (dismissValue == DismissValue.DismissedToStart || dismissValue == DismissValue.DismissedToEnd) {
                            viewModel.deleteWish(wish)
                            Toast.makeText(context,"Wish Deleted: ${wish.title}",Toast.LENGTH_LONG).show()
                          }
                          true
                     }
               )

               SwipeToDismiss(
                    state = dismisState,
                    background = {
                        val color by animateColorAsState(
                            if( dismisState.dismissDirection == DismissDirection.EndToStart) Color.Red
                            else Color.Transparent,
                           // label= ""
                        )
                        val aligment= Alignment.CenterEnd
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp).background(color),
                            contentAlignment = aligment
                        ) {
                            Icon(Icons.Default.Delete,
                                contentDescription = "Delete Icon",
                                tint = Color.White
                            )
                        }

                    },
                   directions = setOf(DismissDirection.EndToStart),
                    dismissThresholds = { FractionalThreshold(0.5f) },
                    dismissContent = {
                        WishItem(wish = wish){
                            Toast.makeText(context,"Wish Item Clicked: ${wish.title}",Toast.LENGTH_LONG).show()
                            val id = wish.id
                            navController.navigate(Screen.AddWish.route + "/$id")
                        }
                    }
               )

            }
        }
    }
}
@Composable
fun WishItem(wish: Wish,onClick:()->Unit){
    Card(
        modifier = Modifier.
             padding(top=8.dp, start = 8.dp,end=8.dp)
            .fillMaxSize()
            .clickable {
            onClick()
        },
        elevation = 4.dp
    ) {
        Column (
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ){
            Text(text = wish.title,
               // modifier = Modifier.padding(8.dp)
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = wish.description,
               // modifier = Modifier.padding(8.dp)
            )
        }
    }
}