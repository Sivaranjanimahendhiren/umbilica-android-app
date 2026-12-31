package com.example.umbilica.ui.tools

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SelfImprovement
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.MoodLog
import com.example.umbilica.data.model.RoutineCategory
import com.example.umbilica.data.model.WellnessRoutine
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MentalWellnessScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val moodLogs by repository.moodLogs.collectAsStateWithLifecycle()
    val routines by repository.wellnessRoutines.collectAsStateWithLifecycle()

    var selectedMoodScore by remember { mutableIntStateOf(4) }
    var journalNotes by remember { mutableStateOf("") }
    var selectedFeelings by remember { mutableStateOf(listOf("Grateful", "Calm")) }
    var activeRoutine by remember { mutableStateOf<WellnessRoutine?>(null) }

    val feelingOptions = listOf("Grateful", "Calm", "Energized", "Anxious", "Tired", "Overwhelmed", "Nauseous")

    val moodLabels = mapOf(
        1 to "Overwhelmed 🌧️",
        2 to "Anxious ☁️",
        3 to "Neutral 🌤️",
        4 to "Calm ☀️",
        5 to "Radiant ✨"
    )

    val breathingTransition = rememberInfiniteTransition(label = "breathing")
    val breathingScale by breathingTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathScale"
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Mental Wellness & Postpartum Care",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Text(
                            text = "Emotional Check-ins, EPDS Stress Tracking & Guided Routines",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 11.sp
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = DeepBerry
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PremiumWhite)
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Daily Emotional Check-in Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PremiumWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = PinkSecondaryContainer,
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.Eco,
                                        contentDescription = null,
                                        tint = DarkPink,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Daily Emotional Check-in",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DeepBerry
                                    )
                                )
                                Text(
                                    text = "How are you feeling today?",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            (1..5).forEach { score ->
                                val isSelected = selectedMoodScore == score
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelected) DarkPink else PinkSecondaryContainer,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(Color.Transparent, CircleShape)
                                        .padding(4.dp),
                                    onClick = { selectedMoodScore = score }
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = score.toString(),
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected) PremiumWhite else DeepBerry
                                            )
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Status: ${moodLabels[selectedMoodScore] ?: ""}",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkPink
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Select feelings",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(feelingOptions) { feeling ->
                                val isSelected = selectedFeelings.contains(feeling)
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedFeelings = if (isSelected) {
                                            selectedFeelings - feeling
                                        } else {
                                            selectedFeelings + feeling
                                        }
                                    },
                                    label = { Text(feeling) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = DarkPink,
                                        selectedLabelColor = PremiumWhite
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        TextField(
                            value = journalNotes,
                            onValueChange = { journalNotes = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Write personal reflections or notes...") },
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                val newLog = MoodLog(
                                    id = "mood_${UUID.randomUUID().toString().take(6)}",
                                    date = "Today",
                                    moodScore = selectedMoodScore,
                                    moodLabel = moodLabels[selectedMoodScore] ?: "Calm",
                                    selectedFeelings = selectedFeelings,
                                    journalNotes = journalNotes
                                )
                                repository.logMood(newLog)
                                journalNotes = ""
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Save Emotional Check-in")
                        }
                    }
                }
            }

            // Guided Meditation & Breathing Routines
            item {
                Text(
                    text = "Guided Meditation & Breathing Routines",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepBerry
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(routines) { routine ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PremiumWhite),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = PinkSecondaryContainer,
                                modifier = Modifier.size(44.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Rounded.SelfImprovement,
                                        contentDescription = null,
                                        tint = DarkPink,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = routine.title,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DeepBerry
                                    )
                                )
                                Text(
                                    text = "${routine.durationMinutes} mins • ${routine.category.name.replace("_", " ")}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }

                        Button(
                            onClick = { activeRoutine = routine },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (routine.isCompletedToday) LightPinkBlush else DarkPink
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(
                                imageVector = if (routine.isCompletedToday) Icons.Rounded.CheckCircle else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                tint = if (routine.isCompletedToday) DarkPink else PremiumWhite,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (routine.isCompletedToday) "Completed" else "Start",
                                color = if (routine.isCompletedToday) DarkPink else PremiumWhite
                            )
                        }
                    }
                }
            }

            // Recent Emotional Check-in History
            if (moodLogs.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Recent Check-in History",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(moodLogs.take(3)) { log ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PremiumWhite)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = log.moodLabel,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = DeepBerry
                                    )
                                )
                                Text(
                                    text = log.date,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                            if (log.selectedFeelings.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Feelings: ${log.selectedFeelings.joinToString(", ")}",
                                    style = MaterialTheme.typography.bodySmall.copy(color = DarkPink)
                                )
                            }
                            if (log.journalNotes.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = log.journalNotes,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Breathing Routine Active Session Dialog
    activeRoutine?.let { routine ->
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { activeRoutine = null },
            icon = { Icon(Icons.Rounded.SelfImprovement, contentDescription = null, tint = DarkPink, modifier = Modifier.size(36.dp)) },
            title = { Text(routine.title) },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PinkSecondaryContainer,
                        modifier = Modifier
                            .size(140.dp)
                            .scale(breathingScale)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Breathe\nIn / Out",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DarkPink
                                ),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = routine.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        repository.toggleRoutineCompletion(routine.id)
                        activeRoutine = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
                ) {
                    Text("Complete Routine")
                }
            }
        )
    }
}

@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun MentalWellnessScreenPreview() {
    UmbilicaTheme {
        MentalWellnessScreen(onBack = {})
    }
}
