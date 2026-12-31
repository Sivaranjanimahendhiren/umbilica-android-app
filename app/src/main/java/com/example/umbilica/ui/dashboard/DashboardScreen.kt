package com.example.umbilica.ui.dashboard

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.DashboardStory
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.LightPink
import com.example.umbilica.ui.theme.LightPinkBlush
import com.example.umbilica.ui.theme.PinkPrimaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.UmbilicaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    modifier: Modifier = Modifier
) {
    val maternalProfile by viewModel.maternalProfile.collectAsStateWithLifecycle()
    val babyProfile by viewModel.babyProfile.collectAsStateWithLifecycle()
    val digitalTwin by viewModel.digitalTwin.collectAsStateWithLifecycle()
    val stories by viewModel.dashboardStories.collectAsStateWithLifecycle()
    val selectedStory by viewModel.selectedStory.collectAsStateWithLifecycle()
    val isBabyModalVisible by viewModel.isBabyModalVisible.collectAsStateWithLifecycle()

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
            .padding(bottom = 96.dp)
    ) {
        // Top Header with gestational navigation
        GestationalHeader(
            weeks = maternalProfile.gestationalAgeWeeks,
            days = maternalProfile.gestationalAgeDays,
            onPreviousDay = { viewModel.adjustGestationalDays(-1) },
            onNextDay = { viewModel.adjustGestationalDays(1) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Central Baby Card
        CentralBabyCard(
            babyName = babyProfile.name,
            gestationalWeek = maternalProfile.gestationalAgeWeeks,
            fruitComparison = babyProfile.fruitComparison,
            onSeeUpCloseClick = { viewModel.setBabyModalVisible(true) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Greeting Card
        GreetingCard(
            fullName = maternalProfile.fullName,
            daysToGo = digitalTwin.daysToGo,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Today's stories Carousel
        TodaysStoriesSection(
            stories = stories,
            onStoryClick = { viewModel.selectStory(it) },
            modifier = Modifier.fillMaxWidth()
        )
    }

    // Story Detail Sheet
    selectedStory?.let { story ->
        StoryDetailBottomSheet(
            story = story,
            onDismiss = { viewModel.selectStory(null) }
        )
    }

    // 3D Fetus Detail Modal
    if (isBabyModalVisible) {
        Baby3DDetailBottomSheet(
            babyName = babyProfile.name,
            gestationalWeek = maternalProfile.gestationalAgeWeeks,
            lengthCm = babyProfile.estimatedLengthCm,
            weightGrams = babyProfile.estimatedWeightGrams,
            fruitComparison = babyProfile.fruitComparison,
            onDismiss = { viewModel.setBabyModalVisible(false) }
        )
    }
}

@Composable
fun GestationalHeader(
    weeks: Int,
    days: Int,
    onPreviousDay: () -> Unit,
    onNextDay: () -> Unit,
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
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onPreviousDay,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(LightPinkBlush)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                    contentDescription = "Previous week/day",
                    tint = DarkPink
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$weeks weeks & $days days",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = "Gestational Timeline",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            IconButton(
                onClick = onNextDay,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(LightPinkBlush)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                    contentDescription = "Next week/day",
                    tint = DarkPink
                )
            }
        }
    }
}

@Composable
fun CentralBabyCard(
    babyName: String,
    gestationalWeek: Int,
    fruitComparison: String,
    onSeeUpCloseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            DarkPink,
            Color(0xFFE91E63),
            LightPink
        )
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(340.dp)
            .shadow(12.dp, shape = RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBrush)
        ) {
            // Background Canvas ambient graphics
            Canvas(modifier = Modifier.fillMaxSize()) {
                val centerOffset = Offset(size.width * 0.45f, size.height * 0.45f)
                drawCircle(
                    color = Color.White.copy(alpha = 0.15f),
                    radius = size.width * 0.38f,
                    center = centerOffset
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.10f),
                    radius = size.width * 0.48f,
                    center = centerOffset
                )

                // Soft anatomical outline simulation
                val path = Path().apply {
                    moveTo(size.width * 0.3f, size.height * 0.3f)
                    cubicTo(
                        size.width * 0.6f, size.height * 0.2f,
                        size.width * 0.7f, size.height * 0.6f,
                        size.width * 0.35f, size.height * 0.75f
                    )
                }
                drawPath(
                    path = path,
                    color = Color.White.copy(alpha = 0.25f),
                    style = Stroke(width = 4f)
                )
            }

            // Central Baby Illustration Overlay
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .align(Alignment.CenterStart)
                    .padding(start = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                // Glow ring
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f))
                        .border(2.dp, Color.White.copy(alpha = 0.5f), CircleShape)
                )

                // Fetus Icon/Graphic representation
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = "Baby 3D Fetus Visual",
                        tint = PremiumWhite,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Fetal Age: $gestationalWeek W",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = PremiumWhite,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Text(
                        text = fruitComparison,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = PremiumWhite.copy(alpha = 0.9f)
                        )
                    )
                }
            }

            // Circular progress icons on right side
            Column(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Leaf icon (organ / size development)
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = CircleShape,
                    color = PremiumWhite,
                    shadowElevation = 6.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Eco,
                            contentDescription = "Development stage leaf icon",
                            tint = Color(0xFF2E7D32),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Mother profile / heart icon
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = CircleShape,
                    color = PremiumWhite,
                    shadowElevation = 6.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = "Mother health status",
                            tint = DarkPink,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Gestational week badge "12"
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = CircleShape,
                    color = PremiumWhite,
                    shadowElevation = 6.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "$gestationalWeek",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = DeepBerry
                            )
                        )
                    }
                }
            }

            // Floating pill button: "See Sophia up close"
            Surface(
                onClick = onSeeUpCloseClick,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 20.dp),
                shape = RoundedCornerShape(50),
                color = PremiumWhite,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Visibility,
                        contentDescription = null,
                        tint = DarkPink,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "See $babyName up close",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry,
                            fontSize = 15.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingCard(
    fullName: String,
    daysToGo: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.shadow(4.dp, shape = RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = LightPinkBlush),
        border = CardDefaults.outlinedCardBorder().copy(brush = Brush.horizontalGradient(listOf(LightPink, DarkPink.copy(alpha = 0.3f))))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(LightPink),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "💛",
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "Great to see you, $fullName 💛",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$daysToGo days to go. You've got this!",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = DarkPink
                    )
                )
            }
        }
    }
}

@Composable
fun TodaysStoriesSection(
    stories: List<DashboardStory>,
    onStoryClick: (DashboardStory) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's stories",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )
            Text(
                text = "See all",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = DarkPink,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable { }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(stories, key = { it.id }) { story ->
                StoryCard(
                    story = story,
                    onClick = { onStoryClick(story) }
                )
            }
        }
    }
}

@Composable
fun StoryCard(
    story: DashboardStory,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(260.dp)
            .height(200.dp)
            .shadow(6.dp, shape = RoundedCornerShape(20.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                // Category Tag
                Surface(
                    shape = RoundedCornerShape(50),
                    color = LightPinkBlush
                ) {
                    Text(
                        text = story.categoryBadge,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkPink,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Action Title
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 22.sp
                    ),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${story.readTimeMinutes} min read",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = LightPink,
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = "Read story",
                            tint = DeepBerry
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryDetailBottomSheet(
    story: DashboardStory,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = LightPinkBlush
                ) {
                    Text(
                        text = story.categoryBadge,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkPink
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Row {
                    IconButton(onClick = { }) {
                        Icon(Icons.Rounded.BookmarkBorder, contentDescription = "Bookmark", tint = DarkPink)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Rounded.Share, contentDescription = "Share", tint = DarkPink)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = story.title,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = story.summary,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium,
                    color = DarkPink
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = story.fullContent,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 24.sp
                    ),
                    modifier = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
            ) {
                Text("Got it!", color = PremiumWhite)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Baby3DDetailBottomSheet(
    babyName: String,
    gestationalWeek: Int,
    lengthCm: Double,
    weightGrams: Int,
    fruitComparison: String,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$babyName - Week $gestationalWeek",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DeepBerry
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Size of a $fruitComparison",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = DarkPink,
                    fontWeight = FontWeight.SemiBold
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 3D Fetus Visual Container
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.radialGradient(
                            colors = listOf(LightPink, DarkPink)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = PremiumWhite,
                    modifier = Modifier.size(100.dp)
                )
                Text(
                    text = "3D Interactive View Active",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PremiumWhite.copy(alpha = 0.8f)
                    ),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Card(
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = LightPinkBlush)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Length", style = MaterialTheme.typography.labelMedium, color = DarkPink)
                        Text("$lengthCm cm", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = DeepBerry)
                    }
                }

                Card(
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = LightPinkBlush)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Weight", style = MaterialTheme.typography.labelMedium, color = DarkPink)
                        Text("$weightGrams g", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = DeepBerry)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "At 12 weeks, your baby's reflexes are developing! Fingers start to open and close, toes will curl, and eye muscles clench. Brain development is progressing rapidly.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = DarkPink)
            ) {
                Text("Close View", color = PremiumWhite)
            }
        }
    }
}
