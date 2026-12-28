
package com.example.quicktask.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Emerald = Color(0xFF087F68)
private val LightBackground = Color(0xFFF5F8F7)
private val DarkText = Color(0xFF18332D)
private val MutedText = Color(0xFF82918C)

private data class Task(
    val id: Int,
    val title: String,
    val isCompleted: Boolean = false
)

@Composable
fun QuickTaskScreen() {

    var taskInput by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<Task>()) }
    var nextId by remember { mutableIntStateOf(1) }

    val totalTasks = tasks.size
    val completedTasks = tasks.count { it.isCompleted }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = LightBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
        ) {

            Spacer(Modifier.height(22.dp))

            // App Header
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(15.dp),
                    color = Emerald,
                    modifier = Modifier.size(50.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "✓",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.width(13.dp))

                Column {
                    Text(
                        text = "QuickTask",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkText
                    )

                    Text(
                        text = "Organize your day, one task at a time.",
                        fontSize = 12.sp,
                        color = MutedText
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            // Overview
            Text(
                text = "Your Daily Overview",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(Modifier.height(14.dp))

            // Statistics Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Total Tasks",
                    count = totalTasks,
                    modifier = Modifier.weight(1f),
                    symbol = "≡"
                )

                StatCard(
                    title = "Completed",
                    count = completedTasks,
                    modifier = Modifier.weight(1f),
                    symbol = "✓"
                )
            }

            Spacer(Modifier.height(28.dp))

            // Add Task
            Text(
                text = "Add New Task",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = taskInput,
                onValueChange = { taskInput = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("What needs to be done?")
                },
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Emerald,
                    unfocusedBorderColor = Color(0xFFDCE5E1),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    val title = taskInput.trim()

                    if (title.isNotEmpty()) {
                        tasks = tasks + Task(
                            id = nextId++,
                            title = title
                        )
                        taskInput = ""
                    }
                },
                enabled = taskInput.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Emerald
                )
            ) {
                Text(
                    text = "+",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "Add Task",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(28.dp))

            // Task List Heading
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "My Tasks",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = "$totalTasks tasks",
                    fontSize = 13.sp,
                    color = MutedText
                )
            }

            Spacer(Modifier.height(12.dp))

            // Empty State
            if (tasks.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFE4F1EC),
                            modifier = Modifier.size(76.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "✓",
                                    fontSize = 35.sp,
                                    color = Emerald,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        Text(
                            text = "No tasks yet!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkText
                        )

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = "Add your first task and get started.",
                            fontSize = 13.sp,
                            color = MutedText
                        )
                    }
                }

            } else {

                // Task List
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 20.dp)
                ) {
                    items(
                        items = tasks,
                        key = { it.id }
                    ) { task ->

                        TaskCard(
                            task = task,

                            onCheckedChange = { checked ->
                                tasks = tasks.map {
                                    if (it.id == task.id) {
                                        it.copy(isCompleted = checked)
                                    } else {
                                        it
                                    }
                                }
                            },

                            onDelete = {
                                tasks = tasks.filterNot {
                                    it.id == task.id
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    count: Int,
    modifier: Modifier = Modifier,
    symbol: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = symbol,
                fontSize = 25.sp,
                color = Emerald,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = count.toString(),
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Emerald
            )

            Text(
                text = title,
                fontSize = 13.sp,
                color = MutedText
            )
        }
    }
}

@Composable
private fun TaskCard(
    task: Task,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = Emerald
                )
            )

            Text(
                text = task.title,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 5.dp),
                fontSize = 14.sp,
                color = if (task.isCompleted) MutedText else DarkText,
                textDecoration = if (task.isCompleted) {
                    TextDecoration.LineThrough
                } else {
                    TextDecoration.None
                }
            )

            TextButton(
                onClick = onDelete,
                contentPadding = PaddingValues(8.dp)
            ) {
                Text(
                    text = "✕",
                    color = Color(0xFFD95C5C),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
