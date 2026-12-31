package com.example.umbilica.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Event
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.CalendarEvent
import com.example.umbilica.data.model.CalendarEventType
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPink
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PremiumWhite

@Composable
fun CalendarScreen(
    viewModel: CalendarViewModel,
    modifier: Modifier = Modifier
) {
    val maternalProfile by viewModel.maternalProfile.collectAsStateWithLifecycle()
    val calendarEvents by viewModel.calendarEvents.collectAsStateWithLifecycle()
    val selectedDate by viewModel.selectedDate.collectAsStateWithLifecycle()
    val selectedMonth by viewModel.selectedMonth.collectAsStateWithLifecycle()
    val isLogMenuExpanded by viewModel.isLogMenuExpanded.collectAsStateWithLifecycle()
    val activeLogDialog by viewModel.activeLogDialog.collectAsStateWithLifecycle()

    val trimesterName = when {
        maternalProfile.gestationalAgeWeeks <= 13 -> "1st trimester"
        maternalProfile.gestationalAgeWeeks <= 27 -> "2nd trimester"
        else -> "3rd trimester"
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(bottom = 80.dp)
        ) {
            // Calendar Header
            CalendarHeader(
                weekSummary = "${maternalProfile.gestationalAgeWeeks} weeks, $trimesterName",
                monthIndicator = selectedMonth,
                onMenuClick = { viewModel.toggleLogMenu() }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Interactive Calendar Month Grid
            CalendarMonthGrid(
                selectedDate = selectedDate,
                events = calendarEvents,
                onDateSelected = { date -> viewModel.selectDate(date) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // + Add new event Button styled in deep dark pink
            Button(
                onClick = { viewModel.openLogDialog(LogDialogType.NEW_EVENT) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    tint = PremiumWhite
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "+ Add new event",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = PremiumWhite
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Timeline Cards List for Selected Date
            val eventsForSelectedDate = calendarEvents.filter { it.date == selectedDate }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Events & Logs for $selectedDate",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (eventsForSelectedDate.isEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = LightPinkBlush),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "No events logged for this date. Tap '+ Add new event' or '+' below to log notes, symptoms, or bumpies!",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.padding(16.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(eventsForSelectedDate, key = { it.id }) { event ->
                            TimelineCard(event = event)
                        }
                    }
                }
            }
        }

        // Floating Log Popup Menu overlay
        if (isLogMenuExpanded) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable { viewModel.closeLogMenu() },
                contentAlignment = Alignment.BottomEnd
            ) {
                Column(
                    modifier = Modifier
                        .padding(bottom = 100.dp, end = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    LogMenuItem(
                        icon = Icons.Rounded.EditNote,
                        label = "📝 Note",
                        onClick = { viewModel.openLogDialog(LogDialogType.NOTE) }
                    )
                    LogMenuItem(
                        icon = Icons.Rounded.MedicalServices,
                        label = "🩺 Symptoms",
                        onClick = { viewModel.openLogDialog(LogDialogType.SYMPTOM) }
                    )
                    LogMenuItem(
                        icon = Icons.Rounded.CameraAlt,
                        label = "📸 Bumpie",
                        onClick = { viewModel.openLogDialog(LogDialogType.BUMPIE) }
                    )
                }
            }
        }

        // Main FAB "+" Button
        FloatingActionButton(
            onClick = { viewModel.toggleLogMenu() },
            containerColor = DarkPink,
            contentColor = PremiumWhite,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 96.dp, end = 24.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = "Log entry popup menu",
                modifier = Modifier.size(28.dp)
            )
        }
    }

    // Active Log Dialog
    activeLogDialog?.let { dialogType ->
        LogEntryDialog(
            dialogType = dialogType,
            onDismiss = { viewModel.closeLogDialog() },
            onConfirm = { title, desc, type ->
                viewModel.addEvent(title, desc, type)
            }
        )
    }
}

@Composable
fun CalendarHeader(
    weekSummary: String,
    monthIndicator: String,
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = weekSummary,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = monthIndicator,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPink
                    )
                )
            }

            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = "Calendar menu",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun CalendarMonthGrid(
    selectedDate: String,
    events: List<CalendarEvent>,
    onDateSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val daysOfWeek = listOf("S", "M", "T", "W", "T", "F", "S")

    Card(
        modifier = modifier.shadow(4.dp, shape = RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Days of week header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                daysOfWeek.forEach { day ->
                    Text(
                        text = day,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.width(36.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Days Grid for Feb 2025 (28 days, Feb 1 2025 starts on Saturday -> 6 empty slots)
            val totalSlots = 35 // 5 rows of 7
            val leadingEmptySlots = 6 // Feb 1 2025 is Saturday

            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
                userScrollEnabled = false
            ) {
                items(totalSlots) { index ->
                    val dayNum = index - leadingEmptySlots + 1
                    if (dayNum in 1..28) {
                        val formattedDayStr = if (dayNum < 10) "0$dayNum" else "$dayNum"
                        val dateStr = "2025-02-$formattedDayStr"
                        val isSelected = dateStr == selectedDate
                        val hasEvents = events.any { it.date == dateStr }

                        Box(
                            modifier = Modifier
                                .padding(2.dp)
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isSelected) DarkPink else Color.Transparent
                                )
                                .clickable { onDateSelected(dateStr) },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$dayNum",
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Normal,
                                        color = if (isSelected) PremiumWhite else MaterialTheme.colorScheme.onSurface
                                    )
                                )
                                if (hasEvents) {
                                    Box(
                                        modifier = Modifier
                                            .size(4.dp)
                                            .clip(CircleShape)
                                            .background(if (isSelected) PremiumWhite else DarkPink)
                                    )
                                }
                            }
                        }
                    } else {
                        Box(modifier = Modifier.size(36.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun TimelineCard(
    event: CalendarEvent,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            val (icon, iconBg) = when (event.type) {
                CalendarEventType.MILESTONE -> Icons.Rounded.Event to LightPink
                CalendarEventType.BUMPIE -> Icons.Rounded.CameraAlt to LightPinkBlush
                CalendarEventType.SYMPTOM -> Icons.Rounded.MedicalServices to LightPink
                CalendarEventType.NOTE -> Icons.Rounded.EditNote to LightPinkBlush
                CalendarEventType.APPOINTMENT -> Icons.Rounded.Favorite to LightPink
            }

            Surface(
                modifier = Modifier.size(44.dp),
                shape = CircleShape,
                color = iconBg
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = DarkPink,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = LightPinkBlush
                ) {
                    Text(
                        text = event.categoryBadge,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkPink
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )

                if (event.description.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = event.description,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun LogMenuItem(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = PremiumWhite,
        shadowElevation = 6.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = DarkPink,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepBerry
                )
            )
        }
    }
}

@Composable
fun LogEntryDialog(
    dialogType: LogDialogType,
    onDismiss: () -> Unit,
    onConfirm: (title: String, description: String, type: CalendarEventType) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val (dialogTitle, eventType) = when (dialogType) {
        LogDialogType.NOTE -> "Add Note 📝" to CalendarEventType.NOTE
        LogDialogType.SYMPTOM -> "Log Symptom 🩺" to CalendarEventType.SYMPTOM
        LogDialogType.BUMPIE -> "Add Bumpie Photo Log 📸" to CalendarEventType.BUMPIE
        LogDialogType.NEW_EVENT -> "Add New Event 📅" to CalendarEventType.MILESTONE
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = dialogTitle,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepBerry
                )
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title / Main detail") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Notes / Description (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onConfirm(title, description, eventType)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
            ) {
                Text("Save Event", color = PremiumWhite)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    )
}
