package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.resources.painterResource

@Composable
@Preview
fun App() {
    MaterialTheme {

       var navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = "Hello"
        ){
            composable("Hello"){
                Hello(navController,
                    modifier = Modifier
                )
            }

            composable ("Login") {
                Login(navController,
                    modifier = Modifier
                )
            }
        }
   }
}

@Composable
fun Hello(
    navController: NavController,
    modifier: Modifier
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

      CoilAsyncImage(
          model = "https://avatars.mds.yandex.net/i?id=1066085ece7d404b9dea7aa5132894744d0d1a3c-5527871-images-thumbs&n=13",
          contentDescription = null,
      )

        Text(
            "Hello and welcome to los polos hormanos famaly my name " +
                "is Gustavo but u call me Gas")
        Button(onClick = {navController.navigate("Login")}){
            Text("Hello")
        }

    }

}

@Composable
fun Login(
    navController: NavController,
    modifier: Modifier
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    )
    {
        Text(
            "Заполните форму для трудоустройства"
        )
        Text(
            "Email"
        )
        var input by rememberSaveable{mutableStateOf("")}
      TextField(
          value = input,
          onValueChange = {s -> input = s},
      )
        TextField(
            state = rememberTextFieldState("Password")
        )
        Button(onClick = {navController.navigate("Hello")}){
            Text("Back")
        }

    }
}

