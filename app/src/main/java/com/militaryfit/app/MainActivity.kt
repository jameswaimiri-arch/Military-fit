package com.militaryfit.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

private val Ink = Color(0xFF111611)
private val Panel = Color(0xFF202A20)
private val Army = Color(0xFF899B69)
private val Khaki = Color(0xFFD8CCAA)
private val Muted = Color(0xFFABB4A3)

class MainActivity : ComponentActivity() {
    private val permission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) ReminderScheduler.schedule(this)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ReminderScheduler.schedule(this)
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            permission.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
        setContent { MilitaryFitApp() }
    }
}

@Composable
fun MilitaryFitApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val prefs = remember { context.getSharedPreferences("military_fit", 0) }
    var completed by remember { mutableIntStateOf(prefs.getInt("completed", 0)) }
    var weight by remember { mutableStateOf(prefs.getString("weight", "56.0") ?: "56.0") }
    var weightInput by remember { mutableStateOf(weight) }
    var weightHistory by remember { mutableStateOf(prefs.getString("weight_history", "") ?: "") }
    var workoutHistory by remember { mutableStateOf(prefs.getString("workout_history", "") ?: "") }
    var selected by remember { mutableStateOf("TODAY") }
    var chosenDay by remember { mutableIntStateOf(0) }

    MaterialTheme(colorScheme = darkColorScheme(background = Ink, surface = Panel, primary = Army, onPrimary = Ink, onBackground = Khaki, onSurface = Khaki)) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = Khaki) {
                    listOf("TODAY", "TRAINING", "NUTRITION", "PROGRESS").forEach { tab ->
                        NavigationBarItem(
                            selected = selected == tab,
                            onClick = { selected = tab },
                            icon = {},
                            label = { Text(tab, fontSize = 9.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(selectedTextColor = Khaki, indicatorColor = Army.copy(alpha = .22f), unselectedTextColor = Muted)
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 18.dp)
            ) {
                item {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text("TACTICAL FITNESS SYSTEM", color = Army, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("MILITARY FIT", color = Khaki, fontSize = 27.sp, fontWeight = FontWeight.Black)
                        }
                        Text("✦", color = Army, fontSize = 30.sp)
                    }
                }
                when (selected) {
                    "TODAY" -> {
                        item {
                            CardBlock {
                                Text("YOUR STARTING POINT", color = Army, fontWeight = FontWeight.Bold)
                                Text("Build strength. Gain healthy weight.", color = Khaki, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold)
                                Text("Starting weight: 56 kg  •  First milestone: 60 kg", color = Muted, fontSize = 12.sp)
                                Text("Daily food target: about 2,650 kcal  •  Protein: about 100 g", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Text("TODAY'S TRAINING", color = Army, fontWeight = FontWeight.Bold)
                                Text("Follow the weekly plan in TRAINING. Start gently, warm up first and rest 60–120 seconds between sets.", color = Khaki)
                                Text("Morning session • No gym equipment required", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Text("DAILY FUEL CHECK", color = Army, fontWeight = FontWeight.Bold)
                                Text("Aim for regular meals, milk or yoghurt, eggs, beans, ndengu, groundnuts and enough ugali, rice or potatoes to meet your energy needs.", color = Khaki)
                                Text("The calorie and protein figures are estimates; adjust portions to appetite and weekly weight trend.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Text("CONSISTENCY", color = Army, fontWeight = FontWeight.Bold)
                                Text("$completed workouts recorded", color = Khaki, fontSize = 24.sp, fontWeight = FontWeight.Black)
                                Button(
                                    onClick = {
                                        completed += 1
                                        val stamp = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(java.util.Date())
                                        workoutHistory = (listOf(stamp) + workoutHistory.split("|").filter { it.isNotBlank() }).distinct().take(30).joinToString("|")
                                        prefs.edit().putInt("completed", completed).putString("workout_history", workoutHistory).apply()
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(containerColor = Army),
                                    shape = RoundedCornerShape(12.dp)
                                ) { Text("MARK TODAY'S SESSION COMPLETE", color = Ink, fontWeight = FontWeight.Black) }
                                Text("Only mark a session after you have completed it.", color = Muted, fontSize = 11.sp)
                            }
                        }
                    }
                    "TRAINING" -> {
                        item {
                            CardBlock {
                                Text("YOUR 7-DAY TRAINING PLAN", color = Army, fontWeight = FontWeight.Bold)
                                Text("Five strength sessions, one active-recovery day and one rest day. Morning workouts.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        items(exercisePhotoGuide) { photo ->
                            ExercisePhotoCard(photo)
                        }
                        items(weeklyPlan) { day ->
                            CardBlock {
                                Text(day.day, color = Army, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                Text(day.focus, color = Khaki, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                                day.workout.forEach { Text("• $it", color = Muted, fontSize = 13.sp) }
                            }
                        }
                        item {
                            CardBlock {
                                Text("PROGRESSION RULE", color = Army, fontWeight = FontWeight.Bold)
                                Text("Week 1: learn clean form. Week 2: add a few reps if comfortable. Week 3: add a set to selected movements. Week 4: keep control and review progress. Stop if you feel pain.", color = Khaki, fontSize = 13.sp)
                            }
                        }
                    }
                    "NUTRITION" -> {
                        item {
                            CardBlock {
                                Text("KENYAN 7-DAY MEAL PLAN", color = Army, fontWeight = FontWeight.Bold)
                                Text("Affordable foods • Approx. 2,650 kcal and 100 g protein daily", color = Khaki, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                                Text("Portions matter: include a protein source at each main meal and add snacks if you are not gaining weight.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Text("REAL KENYAN FOOD PHOTOS", color = Army, fontWeight = FontWeight.Bold)
                                Image(painter = painterResource(R.drawable.kenyan_meal_ugali), contentDescription = "Ugali with beans and sukuma wiki", modifier = Modifier.fillMaxWidth().height(190.dp), contentScale = ContentScale.Crop)
                                Text("Ugali, beans and sukuma wiki", color = Khaki, fontWeight = FontWeight.Bold)
                                Text("An affordable energy and protein-rich meal idea.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Image(painter = painterResource(R.drawable.kenyan_meal_githeri), contentDescription = "Kenyan githeri", modifier = Modifier.fillMaxWidth().height(190.dp), contentScale = ContentScale.Crop)
                                Text("Githeri", color = Khaki, fontWeight = FontWeight.Bold)
                                Text("Maize and beans; add avocado or greens for a fuller plate.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Image(painter = painterResource(R.drawable.kenyan_meal_chapati_beans), contentDescription = "Chapati and beans", modifier = Modifier.fillMaxWidth().height(190.dp), contentScale = ContentScale.Crop)
                                Text("Chapati and beans", color = Khaki, fontWeight = FontWeight.Bold)
                                Text("A filling meal option from the weekly menu.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        items(weeklyPlan) { day ->
                            CardBlock {
                                Text(day.day, color = Army, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                day.meals.forEach { meal -> Text("• $meal", color = Khaki, fontSize = 13.sp) }
                            }
                        }
                        item {
                            CardBlock {
                                Text("LOW-COST PROTEIN PICKS", color = Army, fontWeight = FontWeight.Bold)
                                Text("Eggs • beans • ndengu • omena • milk • yoghurt • groundnuts • chicken when affordable", color = Khaki, fontSize = 13.sp)
                            }
                        }
                    }
                    else -> {
                        item {
                            CardBlock {
                                Text("YOUR PROGRESS RECORD", color = Army, fontWeight = FontWeight.Bold)
                                Text("$completed", color = Khaki, fontSize = 42.sp, fontWeight = FontWeight.Black)
                                Text("Workouts marked complete", color = Muted)
                                Text("Weight milestone: 60 kg", color = Khaki, fontWeight = FontWeight.Bold)
                                Text("Current weight (kg)", color = Muted, fontSize = 12.sp)
                                OutlinedTextField(
                                    value = weightInput,
                                    onValueChange = { weightInput = it.filter { ch -> ch.isDigit() || ch == '.' }.take(5) },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    label = { Text("e.g. 56.0 kg") },
                                    colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Khaki, unfocusedTextColor = Khaki, focusedBorderColor = Army, unfocusedBorderColor = Muted, focusedLabelColor = Army, unfocusedLabelColor = Muted)
                                )
                                Button(
                                    onClick = {
                                        val value = weightInput.toFloatOrNull()
                                        if (value != null && value in 30f..250f) {
                                            weight = String.format(java.util.Locale.US, "%.1f", value)
                                            weightInput = weight
                                            val stamp = java.text.SimpleDateFormat("dd MMM yyyy", java.util.Locale.getDefault()).format(java.util.Date())
                                            weightHistory = (listOf("$stamp: $weight kg") + weightHistory.split("|").filter { it.isNotBlank() }).take(12).joinToString("|")
                                            prefs.edit().putString("weight", weight).putString("weight_history", weightHistory).apply()
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = ButtonDefaults.buttonColors(containerColor = Army)
                                ) { Text("SAVE WEIGHT", color = Ink, fontWeight = FontWeight.Bold) }
                                Text("Saved weight: $weight kg", color = Khaki)
                                if (weightHistory.isNotBlank()) {
                                    Text("WEIGHT CHECK-INS", color = Army, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                    weightHistory.split("|").filter { it.isNotBlank() }.forEach { Text("• $it", color = Muted, fontSize = 12.sp) }
                                }
                                if (workoutHistory.isNotBlank()) {
                                    Text("RECENT COMPLETED SESSIONS", color = Army, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                    workoutHistory.split("|").filter { it.isNotBlank() }.take(7).forEach { Text("• $it", color = Muted, fontSize = 12.sp) }
                                }
                                Text("Weigh once a week under similar conditions. A gradual gain of roughly 0.15–0.25 kg per week is a reasonable starting trend; if your average is unchanged for two weeks, consider adding a small snack.", color = Muted, fontSize = 12.sp)
                            }
                        }
                        item {
                            CardBlock {
                                Text("RECOVERY", color = Army, fontWeight = FontWeight.Bold)
                                Text("Sleep well, drink water and take rest days seriously. At 56 kg and 178 cm, your BMI is below the usual adult reference range; if this weight is unintentional or you are losing weight, consider a health check.", color = Muted, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}


@Composable
private fun ExercisePhotoCard(photo: ExercisePhoto) {
    val artwork = when {
        photo.title.contains("PUSH", ignoreCase = true) -> R.drawable.exercise_pushups
        photo.title.contains("SQUAT", ignoreCase = true) -> R.drawable.exercise_squats
        photo.title.contains("PLANK", ignoreCase = true) -> R.drawable.exercise_plank
        photo.title.contains("LUNGE", ignoreCase = true) -> R.drawable.exercise_lunges
        else -> R.drawable.exercise_march
    }
    CardBlock {
        Text(photo.title, color = Army, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Image(
            painter = painterResource(id = artwork),
            contentDescription = "Offline exercise demonstration: ${photo.title}",
            modifier = Modifier.fillMaxWidth().height(174.dp),
            contentScale = ContentScale.Fit
        )
        Text(photo.caption, color = Khaki, fontSize = 13.sp)
        Text("REAL EXERCISE PHOTO • INCLUDED OFFLINE", color = Muted, fontSize = 10.sp)
    }
}
