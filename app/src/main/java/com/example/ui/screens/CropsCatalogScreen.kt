package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BookData
import com.example.data.PlantCategory
import com.example.data.PlantItem
import com.example.ui.theme.*
import com.example.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropsCatalogScreen(
    viewModel: BookViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    val filteredPlants = remember(uiState.searchQuery, uiState.selectedCategory) {
        BookData.plantsList.filter { plant ->
            val matchesQuery = uiState.searchQuery.isBlank() ||
                    plant.name.contains(uiState.searchQuery.trim(), ignoreCase = true) ||
                    plant.description.contains(uiState.searchQuery.trim(), ignoreCase = true)
            val matchesCategory = uiState.selectedCategory == null || plant.category == uiState.selectedCategory
            matchesQuery && matchesCategory
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "دليل الأشجار والثمار المطلوبة",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "صفحات 7 - 8 - 9 من الكتاب (${BookData.plantsList.size} نبتة ومحصول)",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Search Bar
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.setSearchQuery(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                placeholder = { Text("ابحث عن محصول أو شجرة (مثلاً: طماط، بن، نعناع...)") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (uiState.searchQuery.isNotBlank()) {
                        IconButton(onClick = { viewModel.setSearchQuery("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "مسح")
                        }
                    }
                },
                shape = RoundedCornerShape(14.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ForestGreen40,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline
                )
            )

            // Category Filter Chips
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = uiState.selectedCategory == null,
                        onClick = { viewModel.setCategoryFilter(null) },
                        label = { Text("الكل (${BookData.plantsList.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreen40,
                            selectedLabelColor = Color.White
                        )
                    )
                }

                items(PlantCategory.values()) { category ->
                    val count = BookData.plantsList.count { it.category == category }
                    FilterChip(
                        selected = uiState.selectedCategory == category,
                        onClick = { viewModel.setCategoryFilter(category) },
                        label = { Text("${category.titleArabic} ($count)") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ForestGreen40,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Crops List
            if (filteredPlants.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.SearchOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(56.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "لا توجد نتائج مطابقة لبحثك",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredPlants, key = { it.id }) { plant ->
                        CropPlantCard(
                            plant = plant,
                            onClick = { viewModel.selectPlantDetail(plant) },
                            onAddToGarden = { viewModel.addToGarden(plant) }
                        )
                    }
                }
            }
        }
    }

    // Crop Details Bottom Sheet
    uiState.selectedPlantDetail?.let { plant ->
        ModalBottomSheet(
            onDismissRequest = { viewModel.selectPlantDetail(null) }
        ) {
            PlantDetailSheetContent(
                plant = plant,
                onAddToGarden = {
                    viewModel.addToGarden(plant)
                    viewModel.selectPlantDetail(null)
                }
            )
        }
    }
}

@Composable
private fun CropPlantCard(
    plant: PlantItem,
    onClick: () -> Unit,
    onAddToGarden: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = LeafGreen40.copy(alpha = 0.15f),
                modifier = Modifier.size(46.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = null,
                        tint = ForestGreen40,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = plant.name,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        color = SurfaceContainerLight,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "ص ${plant.bookPage}",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = ForestGreen40,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = plant.description,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = HarvestGold80.copy(alpha = 0.25f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = plant.wateringRule.labelArabic,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = HarvestGold40,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Surface(
                        color = ForestGreen40.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = plant.spaceNeeded,
                            fontSize = 11.sp,
                            color = ForestGreen40,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            IconButton(
                onClick = onAddToGarden,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "أضف لحديقتي",
                    tint = ForestGreen40
                )
            }
        }
    }
}

@Composable
private fun PlantDetailSheetContent(
    plant: PlantItem,
    onAddToGarden: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = ForestGreen40.copy(alpha = 0.15f),
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Eco,
                        contentDescription = null,
                        tint = ForestGreen40,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = plant.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${plant.category.titleArabic} • صفحة ${plant.bookPage} في الكتاب",
                    fontSize = 12.sp,
                    color = ForestGreen40
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = plant.description,
            fontSize = 14.sp,
            lineHeight = 22.sp,
            color = MaterialTheme.colorScheme.onSurface
        )

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        DetailRow(
            icon = Icons.Default.Layers,
            label = "عمق غرس البذور:",
            value = plant.plantingDepth,
            sub = if (plant.plantingDepth.contains("سطح")) "البذور الصغيرة توضع قريبة من السطح (ص 10)" else "البذور الكبيرة لا بأس بانغماسها (ص 10)"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DetailRow(
            icon = Icons.Default.SquareFoot,
            label = "المساحة والدعائم:",
            value = plant.spaceNeeded,
            sub = if (plant.supportNeeded) "تحتاج دعائم وحبال للأغصان (ص 11)" else "نمو طبيعي"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DetailRow(
            icon = Icons.Default.WaterDrop,
            label = "طريقة وجدول الري:",
            value = plant.wateringRule.description,
            sub = "من إرشادات الري في صفحة 11"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DetailRow(
            icon = Icons.Default.Agriculture,
            label = "طريقة جني وحصاد الثمار:",
            value = plant.harvestType,
            sub = "من أنواع الحصاد الأربعة المذكورة في صفحة 13"
        )

        Spacer(modifier = Modifier.height(10.dp))

        DetailRow(
            icon = Icons.Default.Shield,
            label = "حفظ البذور لموسم آخر:",
            value = plant.seedPreservationTip,
            sub = "حفظ في أغلفة ضد الرطوبة وتشميس (ص 14)"
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onAddToGarden,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ForestGreen40)
        ) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("إضافة إلى مخطط حديقتي المنزلية")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun DetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    sub: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ForestGreen40,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(20.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = ForestGreen40
            )
            Text(
                text = value,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )
            Text(
                text = sub,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
