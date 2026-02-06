package com.example.dailymotivation

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailymotivation.ui.theme.DailyMotivationTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyMotivationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MotivationScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MotivationScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val quotes = listOf(
        "You are stronger than you think 💪",
        "Believe in yourself 🌟",
        "Every day is a new beginning 🌅",
        "Small steps lead to big results 🚀",
        "You’ve got this ❤️"
    )

    val sharedPref = context.getSharedPreferences("motivation_prefs", Context.MODE_PRIVATE)

    var currentQuote by remember {
        mutableStateOf(
            sharedPref.getString("quote_of_the_day", quotes[0]) ?: quotes[0]
        )
    }

    val gradientBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF6A11CB),
            Color(0xFF2575FC)
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(gradientBackground)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = currentQuote,
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    val newQuote = quotes[Random.nextInt(quotes.size)]
                    currentQuote = newQuote
                    sharedPref.edit().putString("quote_of_the_day", newQuote).apply()
                },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF2575FC)
                )
            ) {
                Text(
                    text = "New Quote",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}