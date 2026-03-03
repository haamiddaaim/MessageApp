package com.example.messageapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.messageapp.ui.theme.MessageAppTheme
import kotlinx.serialization.Serializable

@Serializable
data object MainRoute

@Serializable
data object AddItemRoute



const val FAB_EXPLODE_BOUNDS_KEY = "FAB_EXPLODE_BOUNDS_KEY"


const val Long_Press = "long_press"
const val ROUTE_OPTION_3 = "ROUTE_OPTION_3"
const val ROUTE_OPTION_4 = "ROUTE_OPTION_4"





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MessageAppTheme {
                    val navController = rememberNavController()
                    val fabColor = Color(47, 83, 111, 255)
                val textColor = Color.White
                    SharedTransitionLayout(

                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = MainRoute,
                            modifier = Modifier
                                .fillMaxSize()
                        ) {
                            composable<MainRoute> {
                                MessageScreen(
                                    fabColor = fabColor,
                                    textColor = textColor,
                                    animatedVisibilityScope = this,
                                    onFabClicked = {
                                         navController.navigate(AddItemRoute)

                                    }
                                )
                            }
                            composable<AddItemRoute> {
//                                Box(
//                                    modifier = Modifier
//                                        .fillMaxSize()
//                                        .background(fabColor)
//                                        .sharedBounds(
//                                            sharedContentState = rememberSharedContentState(
//                                                key = FAB_EXPLODE_BOUNDS_KEY
//                                            ),
//                                            animatedVisibilityScope = this
//                                        ),
//                                    contentAlignment = Alignment.Center
//                                ) {
//
////                                    Text(
////                                        "Add item"
////                                    )
//
//                                }
                                LongPressScreen()
                            }
                            composable("screen_b") {



                            }
                        }}
                    }
            }}

}