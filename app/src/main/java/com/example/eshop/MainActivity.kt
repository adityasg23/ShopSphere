package com.example.eshop

import android.content.Intent
import androidx.compose.ui.platform.LocalContext
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            EShopScreen()
        }
    }
}

@Composable
fun EShopScreen() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFC703),
                        Color(0xFFF8DC37),
                        Color(0xFFFDEB6B)
                    )
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "EShop",
            fontSize = 67.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "BEST QUALITY, GUARANTEED."
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, LoginActivity::class.java)
                )
            }
        ) {
            Text("Login")
        }


        Button(
            onClick = {
                context.startActivity(
                    Intent(context, RegisterActivity::class.java)
                )
            }
        ) {
            Text("Register")
        }
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                context.startActivity(
                    Intent(context, CartActivity::class.java)
                )
            }
        ) {
            Text("Cart")
        }
    }
}