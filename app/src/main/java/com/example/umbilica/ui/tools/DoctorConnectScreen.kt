package com.example.umbilica.ui.tools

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
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.Appointment
import com.example.umbilica.data.model.AppointmentType
import com.example.umbilica.data.model.Doctor
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorConnectScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val doctors by repository.doctors.collectAsStateWithLifecycle()
    val appointments by repository.appointments.collectAsStateWithLifecycle()

    var selectedSpecialty by remember { mutableStateOf("All") }
    var selectedDoctorForBooking by remember { mutableStateOf<Doctor?>(null) }
    var activeChatDoctor by remember { mutableStateOf<Doctor?>(null) }
    var activeVideoAppointment by remember { mutableStateOf<Appointment?>(null) }

    val specialties = listOf("All", "Obstetrician", "Pediatrician", "Psychiatrist")

    val filteredDoctors = if (selectedSpecialty == "All") {
        doctors
    } else {
        doctors.filter { it.specialty.contains(selectedSpecialty, ignoreCase = true) }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Doctor Connect & Teleconsultation",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Text(
                            text = "Consult OB/GYNs, Pediatricians & Perinatal Psychiatrists",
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
            // Active Appointments Section if any
            if (appointments.isNotEmpty()) {
                item {
                    Text(
                        text = "Upcoming Consultations & Appointments",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                items(appointments.filter { it.status == com.example.umbilica.data.model.AppointmentStatus.UPCOMING }) { app ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = PinkSecondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = CircleShape,
                                        color = DarkPink,
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Rounded.CalendarMonth,
                                                contentDescription = null,
                                                tint = PremiumWhite,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = app.doctorName,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = DeepBerry
                                            )
                                        )
                                        Text(
                                            text = "${app.specialty} • ${app.appointmentDate} at ${app.appointmentTimeSlot}",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = DeepBerry.copy(alpha = 0.8f)
                                            )
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = LightPinkBlush
                                ) {
                                    Text(
                                        text = app.type.name.replace("_", " "),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = DarkPink
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (app.type == AppointmentType.VIDEO_CALL) {
                                    Button(
                                        onClick = { activeVideoAppointment = app },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Icon(Icons.Rounded.Videocam, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("Join Video Call")
                                    }
                                }
                                OutlinedButton(
                                    onClick = {
                                        val doc = doctors.find { it.id == app.doctorId }
                                        activeChatDoctor = doc ?: doctors.firstOrNull()
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Icon(Icons.AutoMirrored.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Secure Chat")
                                }
                            }
                        }
                    }
                }
            }

            // Filter Chips
            item {
                Text(
                    text = "Specialist Directory",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepBerry
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(specialties) { specialty ->
                        FilterChip(
                            selected = selectedSpecialty == specialty,
                            onClick = { selectedSpecialty = specialty },
                            label = { Text(specialty) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DarkPink,
                                selectedLabelColor = PremiumWhite
                            )
                        )
                    }
                }
            }

            // Doctor List
            items(filteredDoctors) { doctor ->
                DoctorCard(
                    doctor = doctor,
                    onBookClick = { selectedDoctorForBooking = doctor },
                    onChatClick = { activeChatDoctor = doctor }
                )
            }
        }
    }

    // Appointment Booking Dialog
    selectedDoctorForBooking?.let { doctor ->
        AppointmentBookingDialog(
            doctor = doctor,
            onDismiss = { selectedDoctorForBooking = null },
            onConfirmBooking = { slot, type, date ->
                repository.bookAppointment(
                    doctorId = doctor.id,
                    date = date,
                    slot = slot,
                    type = type
                )
                selectedDoctorForBooking = null
            }
        )
    }

    // Secure Messaging Preview Dialog
    activeChatDoctor?.let { doctor ->
        SecureChatDialog(
            doctor = doctor,
            onDismiss = { activeChatDoctor = null }
        )
    }

    // Video Consultation Simulator Dialog
    activeVideoAppointment?.let { app ->
        VideoConsultationDialog(
            appointment = app,
            onDismiss = { activeVideoAppointment = null }
        )
    }
}

@Composable
fun DoctorCard(
    doctor: Doctor,
    onBookClick: () -> Unit,
    onChatClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PremiumWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PinkSecondaryContainer,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.LocalHospital,
                                contentDescription = null,
                                tint = DarkPink,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = doctor.name,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Text(
                            text = doctor.title,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = DarkPink,
                                fontWeight = FontWeight.Medium
                            )
                        )
                        Text(
                            text = doctor.hospital,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = PinkSecondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = DarkPink,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${doctor.rating} (${doctor.reviewCount})",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkPink
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = doctor.bio,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                maxLines = 2
            )

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Consultation Fee",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Text(
                        text = "$${doctor.consultationFeeDollars.toInt()}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onChatClick,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Chat")
                    }
                    Button(
                        onClick = onBookClick,
                        colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Book Visit")
                    }
                }
            }
        }
    }
}

@Composable
fun AppointmentBookingDialog(
    doctor: Doctor,
    onDismiss: () -> Unit,
    onConfirmBooking: (slot: String, type: AppointmentType, date: String) -> Unit
) {
    var selectedSlot by remember { mutableStateOf(doctor.availableSlots.firstOrNull() ?: "09:00 AM") }
    var selectedType by remember { mutableStateOf(AppointmentType.VIDEO_CALL) }
    val sampleDate = "Tomorrow, Mar 21"

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Book Appointment with ${doctor.name}",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "${doctor.specialty} • ${doctor.hospital}",
                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )

                Text(
                    text = "Select Consultation Type",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AppointmentType.entries.forEach { type ->
                        FilterChip(
                            selected = selectedType == type,
                            onClick = { selectedType = type },
                            label = { Text(type.name.replace("_", " "), fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DarkPink,
                                selectedLabelColor = PremiumWhite
                            )
                        )
                    }
                }

                Text(
                    text = "Available Time Slots ($sampleDate)",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(doctor.availableSlots) { slot ->
                        FilterChip(
                            selected = selectedSlot == slot,
                            onClick = { selectedSlot = slot },
                            label = { Text(slot) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PinkSecondaryContainer,
                                selectedLabelColor = DarkPink
                            )
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirmBooking(selectedSlot, selectedType, sampleDate) },
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
            ) {
                Text("Confirm Booking")
            }
        },
        dismissButton = {
            OutlinedButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun SecureChatDialog(
    doctor: Doctor,
    onDismiss: () -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(
            listOf(
                Pair(doctor.name, "Hello! I am ${doctor.name}. How can I assist you with your pregnancy or postpartum care today?")
            )
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = CircleShape, color = PinkSecondaryContainer, modifier = Modifier.size(36.dp)) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Rounded.LocalHospital, contentDescription = null, tint = DarkPink, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(doctor.name, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    Text("Secure HIPAA-Compliant Chat", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp))
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { (sender, msg) ->
                        val isMe = sender == "You"
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = if (isMe) Alignment.End else Alignment.Start
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isMe) DarkPink else PinkSecondaryContainer
                            ) {
                                Text(
                                    text = msg,
                                    modifier = Modifier.padding(12.dp),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = if (isMe) PremiumWhite else DeepBerry
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Type secure message...") },
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (messageText.isNotBlank()) {
                                messages = messages + Pair("You", messageText)
                                messageText = ""
                                // Simulate automated doctor response
                                messages = messages + Pair(doctor.name, "Thank you for sharing. I've logged this in your clinical record and will review your latest vitals shortly.")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
                    ) {
                        Text("Send")
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = DarkPink)) {
                Text("Close")
            }
        }
    )
}

@Composable
fun VideoConsultationDialog(
    appointment: Appointment,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Rounded.Videocam, contentDescription = null, tint = DarkPink, modifier = Modifier.size(36.dp)) },
        title = { Text("Video Consultation Room") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = DeepBerry
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Rounded.Videocam, contentDescription = null, tint = PremiumWhite, modifier = Modifier.size(48.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Connected to ${appointment.doctorName}",
                                style = MaterialTheme.typography.titleMedium.copy(color = PremiumWhite, fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = "Secure HD Video Feed • 00:04:12",
                                style = MaterialTheme.typography.bodySmall.copy(color = PremiumWhite.copy(alpha = 0.7f))
                            )
                        }
                    }
                }
                Text(
                    text = "Meeting Link: ${appointment.meetingLink ?: "https://umbilica.care/telehealth/live"}",
                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
            ) {
                Text("End Call")
            }
        }
    )
}

@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun DoctorConnectScreenPreview() {
    UmbilicaTheme {
        DoctorConnectScreen(onBack = {})
    }
}
