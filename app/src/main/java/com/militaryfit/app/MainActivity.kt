package com.militaryfit.app

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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

data class Exercise(val name: String, val sets: String, val cue: String, val image: Int)

@Composable fun MilitaryFitApp() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val prefs = remember { context.getSharedPreferences("military_fit", 0) }
    var completed by remember { mutableIntStateOf(prefs.getInt("completed", 0)) }
    var selected by remember { mutableStateOf("TODAY") }
    var level by remember { mutableStateOf("RECRUIT") }
    val exercises = listOf(
        Exercise("Push-ups", "3 sets × 8 reps", "Keep your body straight. Lower your chest with control, then press up.", R.drawable.pushups),
        Exercise("Bodyweight squats", "3 sets × 12 reps", "Feet about shoulder-width. Sit hips back, keep heels grounded, stand tall.", R.drawable.squats),
        Exercise("Forearm plank", "3 sets × 20 seconds", "Elbows under shoulders. Brace your core and keep a straight line.", R.drawable.plank),
        Exercise("Reverse lunges", "2 sets × 8 each leg", "Step back gently, lower both knees, then drive through the front foot.", R.drawable.lunges),
        Exercise("March or brisk walk", "8 minutes", "Move at a pace where you can still speak. Build toward running gradually.", R.drawable.march)
    )
    MaterialTheme(colorScheme = darkColorScheme(background = Ink, surface = Panel, primary = Army, onPrimary = Ink, onBackground = Khaki, onSurface = Khaki)) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = Khaki) {
                listOf("TODAY", "PROGRAM", "PROGRESS").forEach { tab ->
                    NavigationBarItem(selected == tab, onClick = { selected = tab }, icon = {}, label = { Text(tab, fontSize = 10.sp, fontWeight = FontWeight.Bold) }, colors = NavigationBarItemDefaults.colors(selectedIconColor = Army, selectedTextColor = Khaki, indicatorColor = Army.copy(alpha=.2f), unselectedTextColor = Muted))
                }
            }
        }) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(14.dp), contentPadding = PaddingValues(vertical = 20.dp)) {
                item {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column { Text("TACTICAL FITNESS SYSTEM", color = Army, fontSize = 10.sp, fontWeight = FontWeight.Bold); Text("MILITARY FIT", color = Khaki, fontSize = 27.sp, fontWeight = FontWeight.Black) }
                        Text("✦", color = Army, fontSize = 30.sp)
                    }
                }
                if (selected == "TODAY") {
                    item { CardBlock { Text("GOOD MORNING, RECRUIT", color = Army, fontWeight = FontWeight.Bold); Text("NO EXCUSES. JUST DISCIPLINE.", color = Khaki, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold); Text("Daily reminder: 05:00 • East Africa Time", color = Muted, fontSize = 12.sp) } }
                    item { CardBlock { Text("TODAY'S FIELD SESSION", color = Army, fontWeight = FontWeight.Bold); Text("FOUNDATION CIRCUIT", color = Khaki, fontSize = 20.sp, fontWeight = FontWeight.Bold); Text("25–30 minutes • Beginner friendly", color = Muted) } }
                    items(exercises) { ex ->
                        CardBlock {
                            Image(painter = painterResource(ex.image), contentDescription = "Demonstration of ${ex.name}", modifier = Modifier.fillMaxWidth().height(176.dp).clip(RoundedCornerShape(12.dp)), contentScale = ContentScale.Crop)
                            Text("FORM GUIDE", color = Army, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(ex.name, color = Khaki, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                            Text(ex.sets, color = Army, fontWeight = FontWeight.SemiBold)
                            Text(ex.cue, color = Muted, fontSize = 13.sp)
                        }
                    }
                    item {
                        Button(onClick = { completed += 1; prefs.edit().putInt("completed", completed).apply() }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Army), shape = RoundedCornerShape(12.dp)) {
                            Text("MARK TODAY'S WORKOUT COMPLETE", color = Ink, fontWeight = FontWeight.Black)
                        }
                    }
                } else if (selected == "PROGRAM") {
                    item { Text("SELECT YOUR TRAINING TIER", color = Army, fontWeight = FontWeight.Bold) }
                    items(listOf("RECRUIT", "SOLDIER", "COMMANDO", "ELITE")) { tier ->
                        CardBlock {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) { Text(tier, color = Khaki, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp); Text(when(tier){"RECRUIT"->"Build safe foundations";"SOLDIER"->"Increase strength and volume";"COMMANDO"->"Develop work capacity";else->"Advanced performance challenges"}, color = Muted, fontSize = 12.sp) }
                                RadioButton(selected = level == tier, onClick = { level = tier }, colors = RadioButtonDefaults.colors(selectedColor = Army))
                            }
                        }
                    }
                    item { Text("Start at Recruit if you're new or returning after a break. Progress gradually and prioritize good form.", color = Muted, fontSize = 12.sp) }
                } else {
                    item { CardBlock { Text("YOUR SERVICE RECORD", color = Army, fontWeight = FontWeight.Bold); Text("$completed", color = Khaki, fontSize = 42.sp, fontWeight = FontWeight.Black); Text("Workouts marked complete", color = Muted); Text("Current tier: $level", color = Khaki) } }
                    item { Text("Consistency beats intensity. Record each completed session to build your training history.", color = Muted) }
                }
            }
        }
    }
}

@Composable private fun CardBlock(content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}
