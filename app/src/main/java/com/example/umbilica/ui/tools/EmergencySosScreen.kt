package com.example.umbilica.ui.tools

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.SosDispatchStage
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencySosScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val sosState by repository.sosState.collectAsStateWithLifecycle()
    val emergencyContacts by repository.emergencyContacts.collectAsStateWithLifecycle()

    var isCountingDown by remember { mutableStateOf(false) }
    var countdownSeconds by remember { mutableIntStateOf(5) }

    // Countdown effect
    LaunchedEffect(isCountingDown, countdownSeconds) {
        if (isCountingDown) {
            if (countdownSeconds > 0) {
                delay(1000L)
                countdownSeconds -= 1
            } else {
                isCountingDown = false
                repository.triggerSos()
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "sosPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "One-Touch Emergency SOS",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Text(
                            text = "Instant 24/7 Maternity Emergency Dispatch & GPS Broadcast",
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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Big Emergency SOS Button Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (sosState.isSosActive) Color(0xFFD32F2F) else PremiumWhite
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (isCountingDown) {
                            Text(
                                text = "TRIGGERING SOS IN $countdownSeconds...",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Red
                                )
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            LinearProgressIndicator(
                                progress = { countdownSeconds / 5f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = Color.Red,
                                trackColor = LightPinkBlush
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Button(
                                onClick = {
                                    isCountingDown = false
                                    countdownSeconds = 5
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PremiumWhite),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("CANCEL COUNTDOWN", color = DeepBerry, fontWeight = FontWeight.Bold)
                            }
                        } else if (sosState.isSosActive) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = null,
                                tint = PremiumWhite,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "EMERGENCY SOS ACTIVE",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PremiumWhite
                                ),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = sosState.statusText,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = PremiumWhite.copy(alpha = 0.9f)
                                ),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Button(
                                onClick = { repository.cancelSos() },
                                colors = ButtonDefaults.buttonColors(containerColor = PremiumWhite),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("CANCEL EMERGENCY SOS", color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Surface(
                                shape = CircleShape,
                                color = Color(0xFFD32F2F).copy(alpha = 0.15f),
                                modifier = Modifier
                                    .size(140.dp)
                                    .scale(pulseScale)
                                    .clickable {
                                        isCountingDown = true
                                        countdownSeconds = 5
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Surface(
                                        shape = CircleShape,
                                        color = Color(0xFFD32F2F),
                                        modifier = Modifier.size(110.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Icon(
                                                    imageVector = Icons.Rounded.WarningAmber,
                                                    contentDescription = "SOS",
                                                    tint = PremiumWhite,
                                                    modifier = Modifier.size(40.dp)
                                                )
                                                Text(
                                                    text = "SOS",
                                                    style = MaterialTheme.typography.titleLarge.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        color = PremiumWhite
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Tap for One-Touch Emergency SOS",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBerry
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Alerts emergency contacts, broadcasts GPS & dispatches ambulance",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Dispatch Status Tracking Card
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
                            .padding(20.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = "Dispatch & Hospital Bed Status",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Spacer(modifier = Modifier.height(12.dp))

                        DispatchStepRow(
                            stepNumber = "1",
                            title = "Emergency Profile Broadcast",
                            detail = "Blood Type O+, Allergies: Penicillin, 28W Gestation",
                            isCompleted = sosState.isSosActive || sosState.dispatchStage != SosDispatchStage.IDLE
                        )
                        DispatchStepRow(
                            stepNumber = "2",
                            title = "GPS Coordinates Shared",
                            detail = "${sosState.currentAddress} (${sosState.latitude}, ${sosState.longitude})",
                            isCompleted = sosState.isSosActive
                        )
                        DispatchStepRow(
                            stepNumber = "3",
                            title = "Emergency Contacts Notified",
                            detail = "${emergencyContacts.count { it.notifyOnSos }} contacts alerted via SMS & Call",
                            isCompleted = sosState.isSosActive
                        )
                        DispatchStepRow(
                            stepNumber = "4",
                            title = "Hospital Bed & Ambulance Dispatch",
                            detail = "St. Jude Maternity Ward ER - Bed #4 Reserved. Ambulance en route (ETA 6m)",
                            isCompleted = sosState.isSosActive
                        )
                    }
                }
            }

            // Emergency Contacts Broadcast Card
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
                        Text(
                            text = "Broadcast Emergency Contacts",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        emergencyContacts.forEach { contact ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = CircleShape,
                                        color = PinkSecondaryContainer,
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = Icons.Rounded.Phone,
                                                contentDescription = null,
                                                tint = DarkPink,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = contact.name,
                                            style = MaterialTheme.typography.titleSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = DeepBerry
                                            )
                                        )
                                        Text(
                                            text = "${contact.relationship} • ${contact.phoneNumber}",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (contact.isPrimary) DarkPink else PinkSecondaryContainer
                                ) {
                                    Text(
                                        text = if (contact.isPrimary) "Primary" else "Contact",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (contact.isPrimary) PremiumWhite else DarkPink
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
}

@Composable
fun DispatchStepRow(
    stepNumber: String,
    title: String,
    detail: String,
    isCompleted: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = if (isCompleted) DarkPink else PinkSecondaryContainer,
            modifier = Modifier.size(32.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = PremiumWhite,
                        modifier = Modifier.size(18.dp)
                    )
                } else {
                    Text(
                        text = stepNumber,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkPink
                        )
                    )
                }
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepBerry
                )
            )
            Text(
                text = detail,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun EmergencySosScreenPreview() {
    UmbilicaTheme {
        EmergencySosScreen(onBack = {})
    }
}
