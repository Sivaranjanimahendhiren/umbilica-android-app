package com.example.umbilica.ui.tools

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MedicalServices
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.umbilica.ui.navigation.AppRoute
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme

data class ToolItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: AppRoute,
    val badge: String? = null
)

@Composable
fun ToolsScreen(
    onNavigateToRoute: (AppRoute) -> Unit,
    modifier: Modifier = Modifier
) {
    val toolItems = listOf(
        ToolItem(
            title = "AI Medical Analyser",
            subtitle = "OCR scan extraction, CNN abnormality detection & PDF summary",
            icon = Icons.Rounded.AutoAwesome,
            route = AppRoute.AiMedicalAnalyser,
            badge = "AI"
        ),
        ToolItem(
            title = "Doctor Connect",
            subtitle = "Teleconsultations with Obstetricians, Pediatricians & Specialists",
            icon = Icons.Rounded.MedicalServices,
            route = AppRoute.DoctorConnect,
            badge = "Live"
        ),
        ToolItem(
            title = "Emergency SOS",
            subtitle = "One-touch emergency dispatch, GPS broadcast & ambulance tracking",
            icon = Icons.Rounded.WarningAmber,
            route = AppRoute.EmergencySos,
            badge = "SOS"
        ),
        ToolItem(
            title = "Mental Wellness",
            subtitle = "Daily emotional check-in, stress tracking & breathing routines",
            icon = Icons.Rounded.Eco,
            route = AppRoute.MentalWellness
        ),
        ToolItem(
            title = "Smartwatch Vitals",
            subtitle = "Maternal & fetal heart rate, HRV, SpO2 & sleep stages",
            icon = Icons.Rounded.MonitorHeart,
            route = AppRoute.SmartwatchVitals,
            badge = "Live"
        ),
        ToolItem(
            title = "Kick Tracker",
            subtitle = "Monitor fetal movement sessions & frequency",
            icon = Icons.Rounded.Timer,
            route = AppRoute.KickTracker
        ),
        ToolItem(
            title = "Contraction Timer",
            subtitle = "Track frequency, duration & intensity during labor",
            icon = Icons.Rounded.Speed,
            route = AppRoute.ContractionTimer
        ),
        ToolItem(
            title = "Is It Safe? Database",
            subtitle = "Search foods, meds & activities with clinical guidance",
            icon = Icons.Rounded.Security,
            route = AppRoute.IsItSafe,
            badge = "Verified"
        ),
        ToolItem(
            title = "Bumpie Journal",
            subtitle = "Weekly pregnancy photo timeline & weight log",
            icon = Icons.Rounded.AddPhotoAlternate,
            route = AppRoute.BumpieJournal
        ),
        ToolItem(
            title = "Symptom Logger",
            subtitle = "Record daily symptoms, severity & clinical notes",
            icon = Icons.Rounded.MedicalServices,
            route = AppRoute.SymptomLogger
        ),
        ToolItem(
            title = "Document Vault",
            subtitle = "Secure scans, ultrasound PDFs & insurance cards",
            icon = Icons.Rounded.Favorite,
            route = AppRoute.DocumentVault
        ),
        ToolItem(
            title = "Hospital & OB Network",
            subtitle = "Find emergency maternity wards & trusted doctors",
            icon = Icons.Rounded.LocalHospital,
            route = AppRoute.HospitalFinder
        )
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Healthcare Tools & Trackers",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color = DeepBerry
            )
        )
        Text(
            text = "Clinical-grade companion tools for every trimester",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 96.dp)
        ) {
            items(toolItems) { item ->
                ToolCard(
                    item = item,
                    onClick = { onNavigateToRoute(item.route) }
                )
            }
        }
    }
}

@Composable
fun ToolCard(
    item: ToolItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = PremiumWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = PinkSecondaryContainer,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = DarkPink,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                item.badge?.let { badge ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = LightPinkBlush
                    ) {
                        Text(
                            text = badge,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DarkPink
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Column {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepBerry
                    ),
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp
                    ),
                    maxLines = 2
                )
            }
        }
    }
}

@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun ToolsScreenPreview() {
    UmbilicaTheme {
        ToolsScreen(onNavigateToRoute = {})
    }
}
