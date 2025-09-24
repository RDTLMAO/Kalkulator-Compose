package com.example.kalkulatorcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen() {
    var displayText by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Display Area
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.Gray.copy(alpha = 0.1f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                Text(
                    text = displayText,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Light,
                    color = Color.White,
                    textAlign = TextAlign.End,
                    maxLines = 2
                )
            }
        }


        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "AC",
                    backgroundColor = Color.Red,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = "0" }
                )
                CalculatorButton(
                    text = "+/-",
                    backgroundColor = Color.LightGray,
                    textColor = Color.Black,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle +/- */ }
                )
                CalculatorButton(
                    text = "%",
                    backgroundColor = Color.LightGray,
                    textColor = Color.Black,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle % */ }
                )
                CalculatorButton(
                    text = "÷",
                    backgroundColor = Color(0xFFFF9500),
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle division */ }
                )
            }

            // Row 2: 7, 8, 9, ×
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "7",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "7" else displayText + "7" }
                )
                CalculatorButton(
                    text = "8",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "8" else displayText + "8" }
                )
                CalculatorButton(
                    text = "9",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "9" else displayText + "9" }
                )
                CalculatorButton(
                    text = "×",
                    backgroundColor = Color(0xFFFF9500),
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle multiplication */ }
                )
            }

            // Row 3: 4, 5, 6, -
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "4",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "4" else displayText + "4" }
                )
                CalculatorButton(
                    text = "5",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "5" else displayText + "5" }
                )
                CalculatorButton(
                    text = "6",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "6" else displayText + "6" }
                )
                CalculatorButton(
                    text = "-",
                    backgroundColor = Color(0xFFFF9500),
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle subtraction */ }
                )
            }

            // Row 4: 1, 2, 3, +
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "1",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "1" else displayText + "1" }
                )
                CalculatorButton(
                    text = "2",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "2" else displayText + "2" }
                )
                CalculatorButton(
                    text = "3",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { displayText = if (displayText == "0") "3" else displayText + "3" }
                )
                CalculatorButton(
                    text = "+",
                    backgroundColor = Color(0xFFFF9500),
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle addition */ }
                )
            }

            // Row 5: 0 (wide), ., =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    text = "0",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(2f), // Double width
                    onClick = { displayText = if (displayText == "0") "0" else displayText + "0" }
                )
                CalculatorButton(
                    text = ".",
                    backgroundColor = Color.DarkGray,
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (!displayText.contains(".")) {
                            displayText += "."
                        }
                    }
                )
                CalculatorButton(
                    text = "=",
                    backgroundColor = Color(0xFFFF9500),
                    textColor = Color.White,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Handle equals */ }
                )
            }
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(80.dp),
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(40.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    MaterialTheme {
        CalculatorScreen()
    }
}