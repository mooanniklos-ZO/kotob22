package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BookChapter
import com.example.data.BookData
import com.example.ui.theme.*
import com.example.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookReaderScreen(
    viewModel: BookViewModel,
    onNavigateToPlant: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentChapter = BookData.chapters.find { it.pageNumber == uiState.selectedPage }
        ?: BookData.chapters.first()

    var showIndexSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "صفحة ${currentChapter.pageNumber} من ${BookData.chapters.size}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = ForestGreen40
                        )
                        Text(
                            text = currentChapter.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                },
                actions = {
                    // TTS Read Aloud
                    IconButton(
                        onClick = { viewModel.toggleReadAloud(currentChapter) }
                    ) {
                        Icon(
                            imageVector = if (uiState.isTtsSpeaking) Icons.Default.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "قراءة صوتية",
                            tint = if (uiState.isTtsSpeaking) AccentOrange else MaterialTheme.colorScheme.primary
                        )
                    }

                    // Font size down
                    IconButton(onClick = { viewModel.changeFontSize(-2f) }) {
                        Text("A-", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }

                    // Font size up
                    IconButton(onClick = { viewModel.changeFontSize(2f) }) {
                        Text("A+", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }

                    // Bookmark
                    val isBookmarked = uiState.bookmarkedPages.contains(currentChapter.pageNumber)
                    IconButton(onClick = { viewModel.toggleBookmark(currentChapter.pageNumber) }) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "حفظ الصفحة",
                            tint = if (isBookmarked) HarvestGold40 else MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Index button
                    IconButton(onClick = { showIndexSheet = true }) {
                        Icon(Icons.Default.List, contentDescription = "فهرس الصفحات")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 6.dp,
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Next Page (in RTL, next goes to right/page + 1)
                    FilledTonalButton(
                        onClick = {
                            if (currentChapter.pageNumber < BookData.chapters.size) {
                                viewModel.selectPage(currentChapter.pageNumber + 1)
                            }
                        },
                        enabled = currentChapter.pageNumber < BookData.chapters.size
                    ) {
                        Text("الصفحة التالية")
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }

                    Text(
                        text = "${currentChapter.pageNumber} / ${BookData.chapters.size}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Previous Page
                    FilledTonalButton(
                        onClick = {
                            if (currentChapter.pageNumber > 1) {
                                viewModel.selectPage(currentChapter.pageNumber - 1)
                            }
                        },
                        enabled = currentChapter.pageNumber > 1
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("السابقة")
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp)
        ) {
            // Audio reading status bar if active
            item {
                AnimatedVisibility(visible = uiState.isTtsSpeaking) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        colors = CardDefaults.cardColors(containerColor = AccentOrange.copy(alpha = 0.15f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, tint = AccentOrange)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "جاري القراءة الصوتية لصفحة ${currentChapter.pageNumber}...",
                                color = AccentOrange,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { viewModel.toggleReadAloud(currentChapter) }, modifier = Modifier.size(28.dp)) {
                                Icon(Icons.Default.Close, contentDescription = "إيقاف", tint = AccentOrange)
                            }
                        }
                    }
                }
            }

            // Chapter Specific Content Renderer
            item {
                when {
                    currentChapter.isCover -> CoverPageContent(currentChapter, uiState.fontSizeSp)
                    currentChapter.isDedication -> DedicationPageContent(currentChapter, uiState.fontSizeSp)
                    currentChapter.pageNumber == 12 -> WarningPageContent(currentChapter, uiState.fontSizeSp)
                    currentChapter.isConclusion -> ConclusionPageContent(currentChapter, uiState.fontSizeSp)
                    else -> StandardChapterContent(
                        chapter = currentChapter,
                        fontSize = uiState.fontSizeSp,
                        onNavigateToPlant = onNavigateToPlant
                    )
                }
            }

            // Share Page Quote Button
            item {
                Spacer(modifier = Modifier.height(24.dp))
                OutlinedButton(
                    onClick = { viewModel.shareBook() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("مشاركة نصوص من كتاب إستكفي مما تزرع")
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // Table of contents modal bottom sheet
    if (showIndexSheet) {
        ModalBottomSheet(
            onDismissRequest = { showIndexSheet = false }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "فهرس صفحات الكتاب",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyColumn(
                    modifier = Modifier.heightIn(max = 400.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(BookData.chapters) { chapter ->
                        val isSelected = chapter.pageNumber == currentChapter.pageNumber
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) ForestGreen40.copy(alpha = 0.15f) else Color.Transparent,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.selectPage(chapter.pageNumber)
                                    showIndexSheet = false
                                }
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelected) ForestGreen40 else MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.size(28.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${chapter.pageNumber}",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = chapter.title,
                                        fontSize = 14.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSelected) ForestGreen40 else MaterialTheme.colorScheme.onSurface
                                    )
                                    if (chapter.subtitle != null) {
                                        Text(
                                            text = chapter.subtitle,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                if (uiState.bookmarkedPages.contains(chapter.pageNumber)) {
                                    Icon(
                                        Icons.Default.Bookmark,
                                        contentDescription = "محفوظة",
                                        tint = HarvestGold40,
                                        modifier = Modifier.size(18.dp)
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
private fun CoverPageContent(chapter: BookChapter, fontSize: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "بسم الله الرحمن الرحيم",
                fontSize = (fontSize * 1.1).sp,
                fontWeight = FontWeight.Bold,
                color = ForestGreen40
            )

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                color = ForestGreen40,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "كتاب",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = BookData.BOOK_TITLE,
                fontSize = (fontSize * 1.5).sp,
                fontWeight = FontWeight.ExtraBold,
                color = ForestGreen40,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                color = HarvestGold80.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "رقم الهاتف: ${BookData.AUTHOR_PHONE}",
                    fontSize = (fontSize * 0.9).sp,
                    fontWeight = FontWeight.Bold,
                    color = ForestGreen40,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "إعداد وتأليف",
                fontSize = (fontSize * 0.85).sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = BookData.AUTHOR_NAME,
                fontSize = (fontSize * 1.15).sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 18.dp),
                color = MaterialTheme.colorScheme.outline
            )

            Surface(
                color = SurfaceContainerLight,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "فكرة الكتاب:",
                        fontWeight = FontWeight.Bold,
                        fontSize = (fontSize * 0.95).sp,
                        color = ForestGreen40
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = BookData.BOOK_CONCEPT,
                        fontSize = fontSize.sp,
                        lineHeight = (fontSize * 1.6).sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "البداية كانت يوم: ${BookData.START_DATE}",
                fontSize = (fontSize * 0.85).sp,
                fontWeight = FontWeight.SemiBold,
                color = HarvestGold40
            )
        }
    }
}

@Composable
private fun DedicationPageContent(chapter: BookChapter, fontSize: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = HarvestGold40.copy(alpha = 0.15f),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "الإهداء",
                    fontSize = (fontSize * 1.3).sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = HarvestGold40,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = Color(0xFFC2410C),
                modifier = Modifier.size(36.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = chapter.rawContent,
                fontSize = (fontSize * 1.05).sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                lineHeight = (fontSize * 1.8).sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "كتاب إستكفي مما تزرع • إعداد وتأليف الدكتور مالك الرميمة",
                fontSize = (fontSize * 0.75).sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun WarningPageContent(chapter: BookChapter, fontSize: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(AccentOrange))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = AccentOrange,
                shape = CircleShape,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "تنبيه زراعي هام",
                fontSize = (fontSize * 1.3).sp,
                fontWeight = FontWeight.ExtraBold,
                color = AccentOrange
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = chapter.importantNotice ?: chapter.rawContent,
                fontSize = (fontSize * 1.1).sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                lineHeight = (fontSize * 1.8).sp,
                color = Color(0xFF4E2600)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                color = Color.White,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "السبب العلمي:",
                        fontWeight = FontWeight.Bold,
                        fontSize = (fontSize * 0.9).sp,
                        color = ForestGreen40
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "المشي على التربة المبتلة بعد المطر يتسبب في ضغط مسام التربة (Soil Compaction) وطرد الهواء والأكسجين من جذور الشتلات، مما يعيق نمو النبات ويؤدي لتصحر السطح.",
                        fontSize = (fontSize * 0.85).sp,
                        lineHeight = (fontSize * 1.5).sp,
                        color = Color(0xFF333333)
                    )
                }
            }
        }
    }
}

@Composable
private fun ConclusionPageContent(chapter: BookChapter, fontSize: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                color = ForestGreen40,
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "الخاتمة",
                    fontSize = (fontSize * 1.2).sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = chapter.rawContent,
                fontSize = (fontSize * 1.05).sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                lineHeight = (fontSize * 1.8).sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                color = SurfaceContainerLight,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "تم بحمد الله",
                        fontWeight = FontWeight.Bold,
                        fontSize = (fontSize * 1.1).sp,
                        color = ForestGreen40
                    )
                    Text(
                        text = "تم إنهاء الكتاب في يوم ${BookData.START_DATE}",
                        fontSize = (fontSize * 0.9).sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun StandardChapterContent(
    chapter: BookChapter,
    fontSize: Float,
    onNavigateToPlant: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Header
            Text(
                text = chapter.title,
                fontSize = (fontSize * 1.25).sp,
                fontWeight = FontWeight.Bold,
                color = ForestGreen40
            )

            if (chapter.subtitle != null) {
                Text(
                    text = chapter.subtitle,
                    fontSize = (fontSize * 0.9).sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline,
                modifier = Modifier.padding(bottom = 14.dp)
            )

            // Raw Intro
            if (chapter.rawContent.isNotBlank() && !chapter.isIndex) {
                Text(
                    text = chapter.rawContent,
                    fontSize = fontSize.sp,
                    lineHeight = (fontSize * 1.6).sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 14.dp)
                )
            }

            // Bullet points / items from PDF
            if (chapter.bulletPoints.isNotEmpty()) {
                chapter.bulletPoints.forEachIndexed { index, point ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = LeafGreen40.copy(alpha = 0.15f),
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = ForestGreen40,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = point,
                            fontSize = fontSize.sp,
                            lineHeight = (fontSize * 1.6).sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // If this is one of pages 7, 8, 9 (Crops Catalog in Book)
            if (chapter.pageNumber in 7..9) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    color = SurfaceContainerLight,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Eco, contentDescription = null, tint = ForestGreen40)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "يمكنك استعراض تفاصيل طرق زراعة وري هذه النباتات في قسم دليل النباتات.",
                            fontSize = (fontSize * 0.85).sp,
                            color = ForestGreen40,
                            lineHeight = (fontSize * 1.4).sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}
