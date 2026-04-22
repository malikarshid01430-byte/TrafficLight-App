package com.example.trafficlight

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.trafficlight.ui.theme.TrafficLightTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrafficLightTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TrafficLightScreen()
                }
            }
        }
    }
}

@Composable
fun TrafficLightScreen() {

    var activeLight by remember { mutableStateOf("RED") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        TrafficLight(
            redOn = activeLight == "RED",
            yellowOn = activeLight == "YELLOW",
            greenOn = activeLight == "GREEN"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Button(onClick = { activeLight = "RED" }) {
                Text("Red")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(onClick = { activeLight = "YELLOW" }) {
                Text("Yellow")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(onClick = { activeLight = "GREEN" }) {
                Text("Green")
            }
        }
    }
}

@Composable
fun TrafficLight(
    redOn: Boolean,
    yellowOn: Boolean,
    greenOn: Boolean
) {
    Column(
        modifier = Modifier
            .background(Color.DarkGray)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Light(color = Color.Red, isOn = redOn)
        Spacer(modifier = Modifier.height(12.dp))
        Light(color = Color.Yellow, isOn = yellowOn)
        Spacer(modifier = Modifier.height(12.dp))
        Light(color = Color.Green, isOn = greenOn)
    }
}

@Composable
fun Light(color: Color, isOn: Boolean) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(CircleShape)
            .background(if (isOn) color else color.copy(alpha = 0.3f))
    )
}