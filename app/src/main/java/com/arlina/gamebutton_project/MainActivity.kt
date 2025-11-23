package com.arlina.gamebutton_project

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import com.arlina.gamebutton_project.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LimeGameTheme {
                GameApp(activity = this)
            }
        }
    }
}

@Composable
fun GameApp(activity: Activity) {
    var screen by remember { mutableStateOf("menu") }
    var lastScore by remember { mutableStateOf(0) }

    if (screen == "menu") {
        MenuScreen(activity) { screen = "game" }
    } else if (screen == "game") {
        GameScreen { score ->
            lastScore = score
            screen = "result"
        }
    } else if (screen == "result") {
        ResultScreen(
            score = lastScore,
            onRestart = { screen = "game" },
            onMenu = { screen = "menu" }
        )
    }
}

@Composable
fun MenuScreen(activity: Activity, onStart: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7E9)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("GameButton Project", fontSize = 32.sp, color = Color(0xFF4CAF50))
            Spacer(Modifier.height(32.dp))
            Button(onClick = onStart, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB9F6CA))) {
                Text("Старт", color = Color.White)
            }
            Spacer(Modifier.height(16.dp))
            Button(onClick = { activity.finish() }, colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray)) {
                Text("Выйти", color = Color.White)
            }
        }
    }
}

@Composable
fun GameScreen(onFinish: (Int) -> Unit) {
    val config = LocalConfiguration.current
    val screenWidth = config.screenWidthDp.dp
    val screenHeight = config.screenHeightDp.dp

    var x by remember { mutableStateOf(100.dp) }
    var y by remember { mutableStateOf(200.dp) }
    var score by remember { mutableStateOf(0) }
    var timeLeft by remember { mutableStateOf(15) }


    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
        onFinish(score)
    }


    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(700)
            x = (50..(screenWidth.value.toInt() - 80)).random().dp
            y = (100..(screenHeight.value.toInt() - 200)).random().dp
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        Column(
            Modifier.align(Alignment.TopCenter).padding(16.dp)
        ) {
            Text("Счёт: $score", fontSize = 24.sp, color = Color.White)
            Text("Время: $timeLeft", fontSize = 20.sp, color = Color.White)
        }

        Button(
            onClick = { score++ },
            modifier = Modifier
                .offset(x, y)
                .size(80.dp)
                .clip(CircleShape),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB9F6CA))
        ) {
            Text("Жми", color = Color.Black)
        }
    }
}

@Composable
fun ResultScreen(score: Int, onRestart: () -> Unit, onMenu: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7E9)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Игра окончена!", fontSize = 28.sp, color = Color(0xFF4CAF50))
            Spacer(Modifier.height(16.dp))
            Text("Твой результат: $score", fontSize = 22.sp, color = Color.Black)
            Spacer(Modifier.height(32.dp))
            Button(onClick = onRestart, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB9F6CA))) {
                Text("Играть снова", color = Color.White)
            }
            Spacer(Modifier.height(16.dp))
            Button(onClick = onMenu, colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray)) {
                Text("В меню", color = Color.White)
            }
        }
    }
}

@Composable
fun LimeGameTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFFB9F6CA),
            secondary = Color(0xFF4CAF50),
            background = Color(0xFFE0F7E9),
            surface = Color.White,
            onPrimary = Color.White,
            onSecondary = Color.White
        ),
        content = content
    )
}