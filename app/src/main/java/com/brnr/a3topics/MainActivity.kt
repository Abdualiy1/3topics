package com.brnr.a3topics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Serializable
object Home

@Serializable
data class Details(
    var id: Int
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = Home) {
        composable<Home> { HomePage() }
        composable<Details> {


            val index = 0
            DetailsPage(id = index)
        }

    }
}

@Composable
fun HomePage() {
    LazyColumn(
    ) {
        items(items = flatList) {
            FlatCard(it)
        }
    }
}


/**Bilmegen temalarim:
 1.TextField/OutlinedTextField
 2.State Hoisting
 3.Navigation Compose: NavHost , NavController
 4.Scaffold,TopAppBar, BottomNavigationBar, Card, Dialog, BottomSheet.
 5.Spaceby , SpaceBetween , Arrangement , ALignment.
 6.LaunchedEffect
 7.Spacer
 8.Surface
 9.RadioButton
 10.Card
 */

