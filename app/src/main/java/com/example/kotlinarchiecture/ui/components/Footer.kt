package com.example.kotlinarchiecture.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.kotlinarchiecture.R
import com.example.kotlinarchiecture.ui.navigation.Destinations

/**
 * Composant qui sert de menu pour naviger dans l'application
 */
@Composable
fun Footer(navHostController: NavHostController) {

    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    BottomAppBar{
        Row{
            NavItem(
                label = "Chmapion",
                isSelected = currentRoute?.contains("Chmapion") == true,
                onClick = {
                    navHostController.navigate(Destinations.ChampionScreen) {
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
            NavItem(
            label = "A propose",
            isSelected = currentRoute?.contains("propose") == true,
            onClick = {
                navHostController.navigate(Destinations.ProposeScreen) {
                    launchSingleTop = true
                    restoreState = true
                }
            }
            )
        }
    }
}



@Composable
fun NavItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (isSelected) colorResource(R.color.primary) else Color.Transparent
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) Color.Black else Color.Black
        )
    }
}
