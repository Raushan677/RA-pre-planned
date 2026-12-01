
package com.ra.preplanned

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RAApp()
        }
    }
}

@Composable
fun RAApp() {
    var subject by remember { mutableStateOf("Physics") }
    var task by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<String>()) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF101522))
                .padding(20.dp)
        ) {
            Text(
                "RA PRE-PLANNED",
                color = Color(0xFF64D8FF),
                fontSize = 25.sp
            )

            Text(
                "Your AI Study Companion",
                color = Color.White
            )

            Spacer(Modifier.height(25.dp))

            Text("Today's Study Plan", color = Color.White, fontSize = 21.sp)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("01:00 AM – 03:00 AM")
                    Text("Physics • Deep Focus")
                    Text("Target: Complete today's chapter")
                }
            }

            Spacer(Modifier.height(20.dp))

            Text("Choose Subject", color = Color.White)

            Row {
                listOf("Physics", "Chemistry", "Biology").forEach {
                    TextButton(onClick = { subject = it }) {
                        Text(it)
                    }
                }
            }

            Text("Selected: $subject", color = Color.White)

            Spacer(Modifier.height(15.dp))

            OutlinedTextField(
                value = task,
                onValueChange = { task = it },
                label = { Text("Enter your study task") }
            )

            Button(onClick = {
                if (task.isNotBlank()) {
                    tasks = tasks + task
                    task = ""
                }
            }) {
                Text("Add Task")
            }

            Spacer(Modifier.height(15.dp))

            Text("My Tasks", color = Color.White, fontSize = 20.sp)

            LazyColumn {
                items(tasks.size) { index ->
                    Text(
                        "• ${tasks[index]}",
                        color = Color.White,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}
