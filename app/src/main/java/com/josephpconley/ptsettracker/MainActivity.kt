package com.josephpconley.ptsettracker

import android.os.Bundle
import android.os.SystemClock
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Keep the display on for as long as the app is in the foreground.
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize()) { RepTracker() }
            }
        }
    }
}

/**
 * One rep = tap "Start rep", do the rep, tap "Rep done".
 * The timer shows the current rep while running, and the last rep's time while stopped.
 */
@Composable
fun RepTracker() {
    var reps by rememberSaveable { mutableIntStateOf(0) }
    var running by rememberSaveable { mutableStateOf(false) }
    var startedAt by rememberSaveable { mutableLongStateOf(0L) }
    var shownMillis by rememberSaveable { mutableLongStateOf(0L) }

    LaunchedEffect(running) {
        while (running) {
            shownMillis = SystemClock.elapsedRealtime() - startedAt
            delay(50)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(24.dp))
            Text("REPS", fontSize = 20.sp, color = Color.Gray)
            Text("$reps", fontSize = 120.sp, fontWeight = FontWeight.Bold)
            Text(
                formatElapsed(shownMillis),
                fontSize = 64.sp,
                fontFamily = FontFamily.Monospace,
                color = if (running) Color(0xFF66BB6A) else Color.White,
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = {
                    val now = SystemClock.elapsedRealtime()
                    if (running) {
                        shownMillis = now - startedAt
                        reps++
                        running = false
                    } else {
                        startedAt = now
                        shownMillis = 0
                        running = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(160.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (running) Color(0xFFE53935) else Color(0xFF43A047),
                    contentColor = Color.White,
                ),
            ) {
                Text(if (running) "Rep done" else "Start rep", fontSize = 40.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(
                    onClick = { if (reps > 0) reps-- },
                    modifier = Modifier.weight(1f).height(72.dp),
                ) { Text("−1 rep", fontSize = 22.sp) }
                OutlinedButton(
                    onClick = {
                        reps = 0
                        running = false
                        shownMillis = 0
                    },
                    modifier = Modifier.weight(1f).height(72.dp),
                ) { Text("Clear", fontSize = 22.sp) }
            }
        }
    }
}
