package com.example.mywishlistappwithboxdatabase


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.rememberScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun AddEditDetailView (
    id: Long,
    viewModel: WishViewModel,
    navController: NavController
){
    val scope= rememberCoroutineScope()
    val snackMessage= remember {
        mutableStateOf("")
    }
    val scaffoldState= rememberScaffoldState()
    if (id !=0L){
        val wish=viewModel.getWishById(id).collectAsState(initial = Wish(0L,"",""))
        viewModel.wishTitle=wish.value.title
        viewModel.wishDescription=wish.value.description
    }
    else{
        viewModel.wishTitle=""
        viewModel.wishDescription=""
    }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            AppBarView(
                title = if (id == 0L) stringResource(id = R.string.add_item)
                else stringResource(id = R.string.update_item),
                onBackButtonClick = { navController.popBackStack() }
            )
        },


    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            // Add your form fields here
            // For example, TextField for title, description, etc.
            // Use viewModel to handle the data
            Spacer(modifier = Modifier.padding(16.dp))
            WishTextField(
                label = stringResource(id = R.string.wish_title_label),
                value = viewModel.wishTitle,
                onValueChange = { viewModel.wishTitle = it }
            )
            Spacer(modifier = Modifier.padding(8.dp))
            WishTextField(
                label = stringResource(id = R.string.wish_description_label),
                value = viewModel.wishDescription,
                onValueChange = { viewModel.wishDescription = it }
            )
            Spacer(modifier = Modifier.padding(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = {
                        if (viewModel.wishTitle.isNotEmpty() && viewModel.wishDescription.isNotEmpty()) {
                            // Update WISH
                            if (id!=0L){
                                viewModel.updateWish(
                                    Wish(
                                        id = id,
                                        title = viewModel.wishTitle.trim(),
                                        description = viewModel.wishDescription.trim()
                                    )
                                )
                                snackMessage.value="Wish has been Updated"
                            }
                            //Add wish
                            else{
                                viewModel.addWish(
                                    Wish(
                                        title = viewModel.wishTitle.trim(),
                                        description = viewModel.wishDescription.trim()
                                    )
                                )
                                snackMessage.value="Wish has been Added"
                            }
                        } else {

                            snackMessage.value="Enter fields to create a wish"
                        }
                        scope.launch {
                            scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                            navController.navigateUp()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = colorResource(id = R.color.app_bar_color),
                        contentColor = colorResource(id = R.color.white)
                    )
                ) {
                    Text(
                        text = if (id == 0L) stringResource(id = R.string.add_item)
                        else stringResource(id = R.string.update_item)
                    )
                }
            }
            }

        }
    }

//customize text field for wish input
@Composable
fun WishTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    // Implement your TextField here
    // Use Material3 TextField or any other composable for input
    // Example:

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, color = Color.Black) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
            keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Text),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                textColor = Color.Black,
                focusedBorderColor = colorResource(R.color.black),
                unfocusedBorderColor = colorResource(R.color.black),
                focusedLabelColor = colorResource(R.color.black),
                unfocusedLabelColor = colorResource(R.color.black),
                cursorColor = colorResource(R.color.black)
    )
    )

}