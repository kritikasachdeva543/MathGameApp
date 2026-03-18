package com.example.mathgameapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MathGameApp()
        }
    }
}

@Composable
fun MathGameApp() {
    var screen by remember { mutableStateOf("start") }

    var totalQuestions by remember { mutableStateOf(0) }
    var correct by remember { mutableStateOf(0) }
    var wrong by remember { mutableStateOf(0) }

    when (screen) {
        "start" -> StartScreen {
            totalQuestions = it
            screen = "question"
        }

        "question" -> QuestionScreen(
            totalQuestions = totalQuestions,
            onFinish = { c, w ->
                correct = c
                wrong = w
                screen = "result"
            },
            onCancel = {
                screen = "start"
            }
        )

        "result" -> ResultScreen(correct, wrong) {
            screen = "start"
        }
    }
}

@Composable
fun StartScreen(onStart: (Int) -> Unit) {
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Math Game", fontSize = 30.sp)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter number of questions") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val count = input.toIntOrNull() ?: 0
            if (count > 0) {
                onStart(count)
            }
        }) {
            Text("Start")
        }
    }
}

@Composable
fun QuestionScreen(
    totalQuestions: Int,
    onFinish: (Int, Int) -> Unit,
    onCancel: () -> Unit
) {
    var currentQuestion by remember { mutableStateOf(1) }
    var correct by remember { mutableStateOf(0) }
    var wrong by remember { mutableStateOf(0) }

    var num1 by remember { mutableStateOf((1..10).random()) }
    var num2 by remember { mutableStateOf((1..10).random()) }

    var answer by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {

        // Score
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Correct: $correct", fontSize = 16.sp)
            Text("Wrong: $wrong", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Question $currentQuestion / $totalQuestions", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text("$num1 + $num2 = ?", fontSize = 32.sp)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = answer,
            onValueChange = { answer = it },
            label = { Text("Your Answer") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val userAnswer = answer.toIntOrNull()

            if (userAnswer == num1 + num2) {
                correct++
            } else {
                wrong++
            }

            if (currentQuestion == totalQuestions) {
                onFinish(correct, wrong)
            } else {
                currentQuestion++
                num1 = (1..10).random()
                num2 = (1..10).random()
                answer = ""
            }
        }) {
            Text("Next")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            onCancel()
        }) {
            Text("Cancel")
        }
    }
}

@Composable
fun ResultScreen(correct: Int, wrong: Int, onRestart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Result", fontSize = 30.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Text("Correct Answers: $correct", fontSize = 18.sp)
        Text("Wrong Answers: $wrong", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onRestart) {
            Text("Play Again")
        }
    }
}