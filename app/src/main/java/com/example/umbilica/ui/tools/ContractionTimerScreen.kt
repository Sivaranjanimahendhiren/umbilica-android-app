package com.example.umbilica.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.ContractionLog
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContractionTimerScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val contractionLogs by repository.contractionLogs.collectAsStateWithLifecycle()

    var isContractionActive by remember { mutableStateOf(false) }
    var currentDurationSeconds by remember { mutableLongStateOf(0L) }
    var selectedIntensity by remember { mutableStateOf("Moderate") }
    var contractionStartTime by remember { mutableStateOf<Date?>(null) }

    LaunchedEffect(isContractionActive) {
        if (isContractionActive) {
            while (true) {
                delay(1.seconds)
                currentDurationSeconds++
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Contraction Timer", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PremiumWhite)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Live Contraction Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = PremiumWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isContractionActive) "Contraction in Progress..." else "Tap when contraction starts",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = if (isContractionActive) DarkPink else MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    val minutes = currentDurationSeconds / 60
                    val seconds = currentDurationSeconds % 60
                    Text(
                        text = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds),
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Intensity Selector
                    Text("Select Intensity", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        listOf("Mild", "Moderate", "Strong").forEach { intensity ->
                            FilterChip(
                                selected = selectedIntensity == intensity,
                                onClick = { selectedIntensity = intensity },
                                label = { Text(intensity) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = DarkPink,
                                    selectedLabelColor = PremiumWhite
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Start/Stop Big Button
                    Surface(
                        modifier = Modifier
                            .size(140.dp)
                            .shadow(8.dp, CircleShape),
                        shape = CircleShape,
                        color = if (isContractionActive) MaterialTheme.colorScheme.error else DarkPink,
                        onClick = {
                            val sdfTime = SimpleDateFormat("hh:mm a", Locale.getDefault())
                            val now = Date()
                            if (!isContractionActive) {
                                contractionStartTime = now
                                currentDurationSeconds = 0L
                                isContractionActive = true
                            } else {
                                val startTimeStr = contractionStartTime?.let { sdfTime.format(it) } ?: "Just now"
                                val endTimeStr = sdfTime.format(now)
                                val interval = if (contractionLogs.isNotEmpty()) 600 else 0 // example interval estimation

                                repository.addContraction(
                                    ContractionLog(
                                        id = "c_${System.currentTimeMillis()}",
                                        startTime = startTimeStr,
                                        endTime = endTimeStr,
                                        durationSeconds = currentDurationSeconds.toInt(),
                                        intervalSeconds = interval,
                                        intensity = selectedIntensity,
                                        notes = "Logged via Contraction Timer"
                                    )
                                )
                                isContractionActive = false
                                currentDurationSeconds = 0L
                            }
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = if (isContractionActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = PremiumWhite,
                                modifier = Modifier.size(48.dp)
                            )
                            Text(
                                text = if (isContractionActive) "STOP" else "START",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PremiumWhite
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Contraction History",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepBerry
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                items(contractionLogs) { log ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PremiumWhite)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "${log.startTime} - ${log.endTime}",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DeepBerry
                                    )
                                )
                                Text(
                                    text = "Duration: ${log.durationSeconds}s | Intensity: ${log.intensity}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PinkSecondaryContainer
                            ) {
                                Text(
                                    text = "${log.intervalSeconds / 60}m freq",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = DarkPink,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContractionTimerScreenPreview() {
    UmbilicaTheme {
        ContractionTimerScreen(onBack = {})
    }
}
