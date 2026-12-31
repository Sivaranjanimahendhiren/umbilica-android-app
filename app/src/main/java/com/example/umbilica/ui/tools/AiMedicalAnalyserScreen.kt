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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.MedicalScanReport
import com.example.umbilica.data.model.RiskLevel
import com.example.umbilica.data.model.ScanCategory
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
fun AiMedicalAnalyserScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val reports by repository.medicalReports.collectAsStateWithLifecycle()

    var selectedReport by remember { mutableStateOf<MedicalScanReport?>(reports.firstOrNull()) }
    var isAnalyzing by remember { mutableStateOf(false) }
    var showDownloadDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "AI Medical Report & Scan Analyser",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Text(
                            text = "OCR Text Extraction & Ultrasound CNN Anomaly Detection",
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
            // Upload & Mockup Picker Section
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
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = PinkSecondaryContainer,
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.UploadFile,
                                    contentDescription = "Upload",
                                    tint = DarkPink,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Upload Report Mockup or PDF Scan",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DeepBerry
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Select from sample clinical reports or simulate document pick",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    isAnalyzing = true
                                    val newReport = MedicalScanReport(
                                        id = "rep_${UUID.randomUUID().toString().take(6)}",
                                        title = "Fetal Morphology Scan (28W)",
                                        category = ScanCategory.ULTRASOUND,
                                        date = "Today",
                                        doctorName = "Dr. Eleanor Vance",
                                        facilityName = "San Francisco Maternal Care Center",
                                        summary = "Detailed fetal biometric evaluation indicates normal growth progression with excellent amniotic fluid index.",
                                        aiFindings = listOf(
                                            "BPD (Biparietal Diameter): 7.2 cm (52nd percentile)",
                                            "AC (Abdominal Circumference): 24.1 cm (48th percentile)",
                                            "FL (Femur Length): 5.3 cm (55th percentile)",
                                            "Estimated Fetal Weight (EFW): 1050g"
                                        ),
                                        ocrFindings = listOf(
                                            "HOSPITAL: SF MATERNAL FERTILITY CLINIC",
                                            "PATIENT: Jane Doe | GA: 28w 2d",
                                            "PLACENTA: Anterior, grade 1 maturity",
                                            "AMNIOTIC FLUID: AFI 12.4 cm (Normal range 8-18cm)",
                                            "DOPPLER: Umbilical artery RI 0.58 (Normal)"
                                        ),
                                        scanImageSummary = "Clear fetal facial profile and cardiac 4-chamber view visualized without anomaly.",
                                        cnnConfidenceScore = 0.985,
                                        riskAssessment = RiskLevel.LOW,
                                        recommendations = listOf(
                                            "Continue daily prenatal vitamins & hydration",
                                            "Follow-up growth scan scheduled in 4 weeks",
                                            "Monitor daily kick counts regularly"
                                        ),
                                        keyMetrics = mapOf("BPD" to "7.2 cm", "EFW" to "1050g", "AFI" to "12.4 cm")
                                    )
                                    repository.addMedicalReport(newReport)
                                    selectedReport = newReport
                                    isAnalyzing = false
                                },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Upload 28W Scan")
                            }

                            OutlinedButton(
                                onClick = {
                                    isAnalyzing = true
                                    val gttReport = MedicalScanReport(
                                        id = "rep_${UUID.randomUUID().toString().take(6)}",
                                        title = "Glucose Tolerance Test (GTT)",
                                        category = ScanCategory.GLUCOSE_TEST,
                                        date = "Today",
                                        doctorName = "Dr. Marcus Chen",
                                        facilityName = "Bay Area Diagnostics",
                                        summary = "Oral glucose tolerance test results are within normal limits, ruling out gestational diabetes.",
                                        aiFindings = listOf(
                                            "Fasting Glucose: 84 mg/dL (Normal < 92)",
                                            "1-Hour Post 75g Load: 135 mg/dL (Normal < 180)",
                                            "2-Hour Post 75g Load: 118 mg/dL (Normal < 153)"
                                        ),
                                        ocrFindings = listOf(
                                            "LAB: BAY AREA PATHOLOGY LAB",
                                            "TEST: 2-Hour Oral Glucose Tolerance",
                                            "FASTING: 84 mg/dL",
                                            "1-HR: 135 mg/dL",
                                            "2-HR: 118 mg/dL",
                                            "CONCLUSION: Normal Glucose Tolerance"
                                        ),
                                        scanImageSummary = "Biochemistry profile stable.",
                                        cnnConfidenceScore = 0.992,
                                        riskAssessment = RiskLevel.LOW,
                                        recommendations = listOf(
                                            "Maintain balanced low-glycemic nutrition plan",
                                            "Routine recheck at 32 weeks"
                                        ),
                                        keyMetrics = mapOf("Fasting" to "84 mg/dL", "2-hr" to "118 mg/dL")
                                    )
                                    repository.addMedicalReport(gttReport)
                                    selectedReport = gttReport
                                    isAnalyzing = false
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Upload GTT PDF")
                            }
                        }
                    }
                }
            }

            if (isAnalyzing) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = PremiumWhite),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            CircularProgressIndicator(color = DarkPink)
                            Column {
                                Text(
                                    text = "Running CNN Image Inference & OCR...",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = DeepBerry)
                                )
                                Text(
                                    text = "Analyzing biometric tensors & extracting diagnostic text",
                                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                                )
                            }
                        }
                    }
                }
            }

            selectedReport?.let { report ->
                // AI Findings Summary Card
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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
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
                                                imageVector = Icons.Rounded.AutoAwesome,
                                                contentDescription = null,
                                                tint = DarkPink,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = report.title,
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = DeepBerry
                                            )
                                        )
                                        Text(
                                            text = "${report.facilityName} • ${report.date}",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = LightPinkBlush
                                ) {
                                    Text(
                                        text = report.category.name,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = DarkPink
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Clinical Summary",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBerry
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = report.summary,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "Key AI Findings",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBerry
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            report.aiFindings.forEach { finding ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = DarkPink,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = finding,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            color = DeepBerry,
                                            fontWeight = FontWeight.Medium
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                // Ultrasound CNN / ANN Abnormality Detection Confidence Scores Card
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
                                text = "Ultrasound CNN / ANN Anomaly Detection",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBerry
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Model: ResNet-50 + DenseNet-121 Multi-Task Clinical Ensemble",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            ConfidenceMetricBar(
                                label = "Overall Normalcy Confidence",
                                score = report.cnnConfidenceScore,
                                status = "Low Risk (Normal)"
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            ConfidenceMetricBar(
                                label = "Fetal Growth & Biometry Integrity",
                                score = 0.972,
                                status = "Optimal"
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            ConfidenceMetricBar(
                                label = "Placental Blood Flow & Perfusion",
                                score = 0.958,
                                status = "Normal"
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            ConfidenceMetricBar(
                                label = "Cardiac 4-Chamber Structure",
                                score = 0.991,
                                status = "Normal"
                            )
                        }
                    }
                }

                // OCR Text Extraction Preview Card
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
                                text = "OCR Text Extraction Preview",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBerry
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Raw extracted text from uploaded report image / PDF",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.background
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    report.ocrFindings.forEach { line ->
                                        Text(
                                            text = "• $line",
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                                                color = DeepBerry
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Downloadable PDF Summary Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = PinkSecondaryContainer),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = DarkPink,
                                    modifier = Modifier.size(44.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Rounded.PictureAsPdf,
                                            contentDescription = null,
                                            tint = PremiumWhite,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(
                                        text = report.pdfMetadata?.fileName ?: "Clinical_Summary_Report.pdf",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = DeepBerry
                                        )
                                    )
                                    Text(
                                        text = "${report.pdfMetadata?.fileSizeMb ?: 2.4} MB • Certified AI Report",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = DeepBerry.copy(alpha = 0.7f)
                                        )
                                    )
                                }
                            }

                            Button(
                                onClick = { showDownloadDialog = true },
                                colors = ButtonDefaults.buttonColors(containerColor = DarkPink),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Download")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDownloadDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showDownloadDialog = false },
            icon = { Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = DarkPink) },
            title = { Text("PDF Downloaded Successfully") },
            text = { Text("The certified AI analysis summary PDF has been saved to your Document Vault and downloads folder.") },
            confirmButton = {
                Button(
                    onClick = { showDownloadDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
                ) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun ConfidenceMetricBar(
    label: String,
    score: Double,
    status: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = DeepBerry
                )
            )
            Text(
                text = "${(score * 100).toInt()}% • $status",
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DarkPink
                )
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { score.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = DarkPink,
            trackColor = PinkSecondaryContainer
        )
    }
}

@Preview(showBackground = true, device = "id:pixel_6")
@Composable
fun AiMedicalAnalyserScreenPreview() {
    UmbilicaTheme {
        AiMedicalAnalyserScreen(onBack = {})
    }
}
