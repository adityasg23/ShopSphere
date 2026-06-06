package com.example.shopsphere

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
            ShopSphereScreen()
        }
    }
}

@Composable
fun ShopSphereScreen() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4F46E5),
                        Color(0xFF7C3AED),
                        Color(0xFF9333EA)
                    )
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🛒",
            fontSize = 60.sp
        )
        Text(
            text = "ShopSphere",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Everything you need, delivered instantly."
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
        Spacer(modifier = Modifier.height(10.dp))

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
            Text("Shopping Cart")
        }
    }
}