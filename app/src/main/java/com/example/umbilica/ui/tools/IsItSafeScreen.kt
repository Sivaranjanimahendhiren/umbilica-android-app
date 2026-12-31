package com.example.umbilica.ui.tools

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.umbilica.data.model.IsItSafeEntry
import com.example.umbilica.data.model.SafetyCategory
import com.example.umbilica.data.model.SafetyStatus
import com.example.umbilica.data.repository.RepositoryProvider
import com.example.umbilica.ui.theme.DarkPink
import com.example.umbilica.ui.theme.DeepBerry
import com.example.umbilica.ui.theme.PinkSecondaryContainer
import com.example.umbilica.ui.theme.PremiumWhite
import com.example.umbilica.ui.theme.StatusAmber
import com.example.umbilica.ui.theme.StatusAmberContainer
import com.example.umbilica.ui.theme.StatusGreen
import com.example.umbilica.ui.theme.StatusGreenContainer
import com.example.umbilica.ui.theme.StatusRed
import com.example.umbilica.ui.theme.StatusRedContainer
import com.example.umbilica.ui.theme.UmbilicaTheme
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IsItSafeScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val repository = RepositoryProvider.repository
    val entries by repository.isItSafeEntries.collectAsStateWithLifecycle()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<SafetyCategory?>(null) }
    var selectedEntryDetail by remember { mutableStateOf<IsItSafeEntry?>(null) }

    val filteredEntries = entries.filter { entry ->
        val matchesSearch = entry.itemTitle.contains(searchQuery, ignoreCase = true) ||
                entry.guidance.contains(searchQuery, ignoreCase = true)
        val matchesCategory = selectedCategory == null || entry.category == selectedCategory
        matchesSearch && matchesCategory
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Is It Safe? Clinical Database", fontWeight = FontWeight.Bold) },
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
                .padding(16.dp)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search food, medications, activities...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DarkPink,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Category Filter Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null },
                        label = { Text("All") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DarkPink,
                            selectedLabelColor = PremiumWhite
                        )
                    )
                }
                items(SafetyCategory.entries) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category.name.lowercase(Locale.getDefault()).replaceFirstChar { it.titlecase(Locale.getDefault()) }) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DarkPink,
                            selectedLabelColor = PremiumWhite
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Entries List
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                items(filteredEntries) { entry ->
                    SafeEntryCard(
                        entry = entry,
                        onClick = { selectedEntryDetail = entry },
                        onFavoriteClick = { repository.toggleIsItSafeFavorite(entry.id) }
                    )
                }
            }
        }
    }

    // Detail Bottom Sheet
    selectedEntryDetail?.let { entry ->
        ModalBottomSheet(
            onDismissRequest = { selectedEntryDetail = null },
            sheetState = rememberModalBottomSheetState()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = entry.itemTitle,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )
                    SafetyBadge(status = entry.safetyStatus)
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = PinkSecondaryContainer
                ) {
                    Text(
                        text = "Category: ${entry.category.name}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DarkPink
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                Text(
                    text = "Clinical Guidance",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepBerry
                    )
                )
                Text(
                    text = entry.guidance,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )

                Text(
                    text = "Evidence & References",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DeepBerry
                    )
                )
                Text(
                    text = entry.evidenceSummary,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}

@Composable
fun SafeEntryCard(
    entry: IsItSafeEntry,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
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
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = entry.itemTitle,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DeepBerry
                        )
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = entry.guidance,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(8.dp))
                SafetyBadge(status = entry.safetyStatus)
            }

            Spacer(modifier = Modifier.width(12.dp))

            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if (entry.isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (entry.isFavorite) DarkPink else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun SafetyBadge(status: SafetyStatus, modifier: Modifier = Modifier) {
    val (bgColor, textColor, text) = when (status) {
        SafetyStatus.SAFE -> Triple(StatusGreenContainer, StatusGreen, "SAFE")
        SafetyStatus.CAUTION -> Triple(StatusAmberContainer, StatusAmber, "CAUTION")
        SafetyStatus.UNSAFE -> Triple(StatusRedContainer, StatusRed, "AVOID")
        SafetyStatus.CONSULT_DOCTOR -> Triple(StatusAmberContainer, StatusAmber, "CONSULT")
    }

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bgColor,
        modifier = modifier
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = textColor
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun IsItSafeScreenPreview() {
    UmbilicaTheme {
        IsItSafeScreen(onBack = {})
    }
}
