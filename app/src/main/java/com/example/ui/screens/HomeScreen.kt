package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ActiveIngredient
import com.example.ui.components.IngredientCard
import com.example.viewmodel.FilterMode
import com.example.viewmodel.PharmaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: PharmaViewModel,
    onItemClick: (Int) -> Unit
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val filterMode by viewModel.filterMode.collectAsState()
    val isDailyPlanMode by viewModel.isDailyPlanMode.collectAsState()
    val isBatchReviewMode by viewModel.isBatchReviewMode.collectAsState()
    val selectedBatchIndex by viewModel.selectedBatchIndex.collectAsState()
    val isRandomQuizMode by viewModel.isRandomQuizMode.collectAsState()
    val randomQuizItems by viewModel.randomQuizItems.collectAsState()
    val currentStudyDay by viewModel.currentStudyDay.collectAsState()
    val dailyStudyCount by viewModel.dailyStudyCount.collectAsState()
    val masteredIds by viewModel.masteredIds.collectAsState()

    // Recalculate the visible list whenever a newly generated random batch arrives.
    val ingredients = remember(
        searchQuery, selectedCategory, filterMode, isDailyPlanMode,
        isBatchReviewMode, selectedBatchIndex, isRandomQuizMode,
        randomQuizItems, currentStudyDay, dailyStudyCount, masteredIds
    ) {
        viewModel.filteredIngredients
    }
    val totalCount = viewModel.allIngredients.size
    val todaysDrug = viewModel.todaysDrug
    val batches = viewModel.batches

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalPharmacy,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "مرجع الصيدلي السريري",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "نظام المراجعة الذكية والمجموعات المتوازنة",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Navigation Mode Selector Buttons (4 buttons)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Encyclopedia
                Button(
                    onClick = {
                        viewModel.setDailyPlanMode(false)
                        viewModel.setBatchReviewMode(false)
                        viewModel.exitRandomQuiz()
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isDailyPlanMode && !isBatchReviewMode && !isRandomQuizMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (!isDailyPlanMode && !isBatchReviewMode && !isRandomQuizMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = "الموسوعة", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }

                // Daily Plan (Flexible)
                Button(
                    onClick = { viewModel.setDailyPlanMode(true) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isDailyPlanMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (isDailyPlanMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = "خطة اليوم", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }

                // Batches (25 items)
                Button(
                    onClick = { viewModel.setBatchReviewMode(true, selectedBatchIndex) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isBatchReviewMode) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (isBatchReviewMode) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = "مجموعات 25", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }

                // Random Quiz (12 items)
                Button(
                    onClick = { viewModel.startRandomQuiz() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isRandomQuizMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (isRandomQuizMode) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(2.dp)
                ) {
                    Text(text = "مراجعة عشوائية", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            when {
                isDailyPlanMode -> {
                    // ==========================================
                    // FLEXIBLE DAILY STUDY PLAN MODE
                    // ==========================================
                    val dailyStudyCount by viewModel.dailyStudyCount.collectAsState()

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {
                            Text(
                                text = "📅 خطة الدراسة اليومية المرنة",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "ادرس بوتيرتك الخاصة بدون ضغط أو تراكم إجباري. حدد عدد المواد التي ترغب بدراستها اليوم:",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            // Count options: 1, 2, 3, 5, 10
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(1, 2, 3, 5, 10).forEach { count ->
                                    FilterChip(
                                        selected = dailyStudyCount == count,
                                        onClick = { viewModel.setDailyStudyCount(count) },
                                        label = { Text("$count مواد") },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "الموقع الحالي: مادة رقم $currentStudyDay من $totalCount",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Button(
                                    onClick = { viewModel.advanceStudyProgress() },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text("إنهاء والتقدم للتالي ⏭️", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(ingredients, key = { it.id }) { item ->
                            IngredientCard(
                                ingredient = item,
                                isMastered = masteredIds.contains(item.id),
                                onClick = { onItemClick(item.id) },
                                onToggleMastered = { viewModel.toggleMastered(item.id) }
                            )
                        }
                    }
                }

                isRandomQuizMode -> {
                    // ==========================================
                    // RANDOM QUIZ / REVIEW MODE (10-15 items)
                    // ==========================================
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎲 جلسة مراجعة عشوائية سريعة (12 مادة)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "اختبر معلوماتك في مجموعة عشوائية مركزة لتثبيت الذاكرة دون ضغط مراجعة الكل.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = { viewModel.startRandomQuiz() },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("توليد مجموعة عشوائية جديدة")
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(ingredients, key = { it.id }) { item ->
                            IngredientCard(
                                ingredient = item,
                                isMastered = masteredIds.contains(item.id),
                                onClick = { onItemClick(item.id) },
                                onToggleMastered = { viewModel.toggleMastered(item.id) }
                            )
                        }
                    }
                }

                isBatchReviewMode -> {
                    // ==========================================
                    // BATCH REVIEW MODE (Groups of 25)
                    // ==========================================
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {
                            Text(
                                text = "📁 اختر مجموعة المراجعة (كل مجموعة 25 مادة):",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            // Select exactly one 25-item range at a time.
                            var batchMenuExpanded by remember { mutableStateOf(false) }
                            val selectedBatch = batches.getOrNull(selectedBatchIndex).orEmpty()
                            val selectedStartId = selectedBatch.firstOrNull()?.id ?: 0
                            val selectedEndId = selectedBatch.lastOrNull()?.id ?: 0

                            Box(modifier = Modifier.fillMaxWidth()) {
                                OutlinedButton(
                                    onClick = { batchMenuExpanded = true },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = if (selectedBatch.isNotEmpty()) {
                                            "المجموعة ${selectedBatchIndex + 1}: من $selectedStartId إلى $selectedEndId"
                                        } else {
                                            "اختر مجموعة من 25 مادة"
                                        }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(
                                        imageVector = Icons.Default.ArrowDropDown,
                                        contentDescription = "اختيار المجموعة"
                                    )
                                }

                                DropdownMenu(
                                    expanded = batchMenuExpanded,
                                    onDismissRequest = { batchMenuExpanded = false },
                                    modifier = Modifier.heightIn(max = 320.dp)
                                ) {
                                    batches.forEachIndexed { idx, batch ->
                                        val startId = batch.firstOrNull()?.id ?: 0
                                        val endId = batch.lastOrNull()?.id ?: 0
                                        DropdownMenuItem(
                                            text = {
                                                Text("من $startId إلى $endId (${batch.size} مادة)")
                                            },
                                            onClick = {
                                                viewModel.setSelectedBatchIndex(idx)
                                                batchMenuExpanded = false
                                            },
                                            leadingIcon = {
                                                if (selectedBatchIndex == idx) {
                                                    Icon(
                                                        imageVector = Icons.Default.Check,
                                                        contentDescription = "المجموعة المختارة"
                                                    )
                                                }
                                            }
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "يعرض الآن ${selectedBatch.size} مادة فقط من أصل $totalCount",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(ingredients, key = { it.id }) { item ->
                            IngredientCard(
                                ingredient = item,
                                isMastered = masteredIds.contains(item.id),
                                onClick = { onItemClick(item.id) },
                                onToggleMastered = { viewModel.toggleMastered(item.id) }
                            )
                        }
                    }
                }

                else -> {
                    // ==========================================
                    // FULL ENCYCLOPEDIA VIEW (الموسوعة الشاملة)
                    // ==========================================
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            Image(
                                painter = painterResource(id = R.drawable.pharma_hero),
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        androidx.compose.ui.graphics.Brush.horizontalGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.background.copy(alpha = 0.9f),
                                                MaterialTheme.colorScheme.background.copy(alpha = 0.4f),
                                                androidx.compose.ui.graphics.Color.Transparent
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .fillMaxWidth(0.75f)
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "الموسوعة الشاملة (350 مادة)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "تصفح المرجع الدوائي الكامل مع آليات العمل السريرية",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Search Bar
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = viewModel::setSearchQuery,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("search_bar"),
                        placeholder = { Text("ابحث بالاسم العلمي أو الاستخدام الدوائي...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "بحث",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                    Icon(imageVector = Icons.Default.Clear, contentDescription = "مسح")
                                }
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Category Horizontal Chips Filter
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedCategory == null,
                                onClick = { viewModel.setSelectedCategory(null) },
                                label = { Text("جميع الأقسام ($totalCount)") },
                                modifier = Modifier.testTag("cat_chip_all")
                            )
                        }
                        items(viewModel.categories) { cat ->
                            FilterChip(
                                selected = selectedCategory == cat,
                                onClick = { viewModel.setSelectedCategory(cat) },
                                label = { Text(cat) },
                                modifier = Modifier.testTag("cat_chip_$cat")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Ingredients List
                    if (ingredients.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SearchOff,
                                    contentDescription = null,
                                    modifier = Modifier.size(56.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "لا توجد نتائج مطابقة لبحثك في الموسوعة",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .testTag("ingredients_list"),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            items(ingredients, key = { it.id }) { item ->
                                IngredientCard(
                                    ingredient = item,
                                    isMastered = masteredIds.contains(item.id),
                                    onClick = { onItemClick(item.id) },
                                    onToggleMastered = { viewModel.toggleMastered(item.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
