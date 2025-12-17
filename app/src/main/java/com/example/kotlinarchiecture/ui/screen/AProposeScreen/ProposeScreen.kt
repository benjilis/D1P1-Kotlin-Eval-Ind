package com.example.kotlinarchiecture.ui.screen.AProposeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import com.example.kotlinarchiecture.ui.components.Footer

@Composable
fun ProposeScreen(navController: NavHostController) {





    Scaffold(
        bottomBar = { Footer(navController) }
    ) {
            innerPadding->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color.White)
        ) {


            Text("A Propo")


    }




}
}