package com.example.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.model.AppTheme
import com.example.model.Book
import com.example.model.LectiaRepository
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun MainBottomTabShell(
    onBookClick: (Book) -> Unit,
    onDirectReadClick: (Book) -> Unit,
    onLogout: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()

    Scaffold(
        containerColor = theme.background,
        bottomBar = {
            NavigationBar(
                containerColor = theme.surface,
                tonalElevation = 8.dp
            ) {
                val items = listOf(
                    Triple(0, strings.library, Icons.AutoMirrored.Filled.MenuBook),
                    Triple(1, strings.browse, Icons.Default.Explore),
                    Triple(2, strings.stats, Icons.AutoMirrored.Filled.TrendingUp),
                    Triple(3, strings.settings, Icons.Default.Settings)
                )

                items.forEach { (index, label, icon) ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        label = { Text(label, fontSize = 10.sp) },
                        icon = { Icon(icon, contentDescription = label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = theme.primary,
                            selectedTextColor = theme.primary,
                            unselectedIconColor = theme.textSecondary,
                            unselectedTextColor = theme.textSecondary,
                            indicatorColor = theme.primary.copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(theme.background)
        ) {
            when (selectedTab) {
                0 -> LibraryTab(onBookClick, onDirectReadClick)
                1 -> BrowseTab(onBookClick)
                2 -> StatsTab()
                3 -> SettingsTab(onLogout)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryTab(onBookClick: (Book) -> Unit, onDirectReadClick: (Book) -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    val context = LocalContext.current
    
    var isSearching by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var showAddBookSheet by remember { mutableStateOf(false) }

    val filteredBooks = if (isSearching) {
        LectiaRepository.books.filter { 
            it.title.contains(searchQuery, ignoreCase = true) || 
            it.author.contains(searchQuery, ignoreCase = true) 
        }
    } else {
        LectiaRepository.books
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (-10).dp)
                .padding(top = 0.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (isSearching) {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text(strings.searchBooks) },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedTextColor = theme.textPrimary,
                        unfocusedTextColor = theme.textPrimary,
                        cursorColor = theme.primary
                    ),
                    trailingIcon = {
                        IconButton(onClick = { isSearching = false; searchQuery = "" }) {
                            Icon(Icons.Default.Close, contentDescription = null, tint = theme.textPrimary)
                        }
                    },
                    singleLine = true
                )
            } else {
                Text(
                    text = strings.library,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 30.sp,
                        fontFamily = FontFamily.Serif
                    ),
                    color = theme.textPrimary
                )
                Row {
                    IconButton(onClick = { 
                        Toast.makeText(context, "Yükleniyor...", Toast.LENGTH_SHORT).show() 
                    }) {
                        Icon(Icons.Default.Upload, contentDescription = "Yükle", tint = theme.textPrimary)
                    }
                    IconButton(onClick = { isSearching = true }) {
                        Icon(Icons.Default.Search, contentDescription = "Ara", tint = theme.textPrimary)
                    }
                }
            }
        }

        // Filters
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = (-10).dp)
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = theme.primary,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.padding(end = 12.dp)
            ) {
                Text(
                    text = strings.all,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp),
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
            IconButton(
                onClick = { showAddBookSheet = true },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Ekle", tint = theme.textSecondary)
            }
        }

        // Book List
        LazyColumn(
            modifier = Modifier.offset(y = (-10).dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(filteredBooks) { book ->
                LibraryBookItem(
                    book = book,
                    onClick = { onBookClick(book) },
                    onRemove = { LectiaRepository.removeBook(book.id) }
                )
            }
        }
    }

    if (showAddBookSheet) {
        ModalBottomSheet(
            onDismissRequest = { showAddBookSheet = false },
            containerColor = theme.surface,
            dragHandle = { BottomSheetDefaults.DragHandle(color = theme.divider) }
        ) {
            val availableToAdd = LectiaRepository.allAvailableBooks.filter { available ->
                !LectiaRepository.books.any { it.id == available.id }
            }
            
            Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
                Text(
                    "Kütüphaneye Ekle",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = theme.textPrimary,
                    modifier = Modifier.padding(bottom = 20.dp)
                )
                
                if (availableToAdd.isEmpty()) {
                    Text(strings.noBooksToAdd, color = theme.textSecondary, modifier = Modifier.padding(bottom = 40.dp))
                } else {
                    LazyColumn(modifier = Modifier.heightIn(max = 450.dp)) {
                        items(availableToAdd) { book ->
                            val drawableName = book.coverUrl.substringAfterLast("/")
                            val resourceId = remember(drawableName) {
                                context.resources.getIdentifier(drawableName, "drawable", context.packageName)
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { 
                                        LectiaRepository.addBook(book)
                                        showAddBookSheet = false
                                    }
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (resourceId != 0) {
                                    Image(
                                        painter = painterResource(id = resourceId),
                                        contentDescription = null,
                                        modifier = Modifier
                                            .width(48.dp)
                                            .height(72.dp)
                                            .clip(RoundedCornerShape(4.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                } else {
                                    Box(
                                        modifier = Modifier
                                            .width(48.dp)
                                            .height(72.dp)
                                            .background(book.colorStart, RoundedCornerShape(4.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(book.iconEmoji, fontSize = 20.sp)
                                    }
                                }
                                Column(modifier = Modifier.padding(start = 16.dp)) {
                                    Text(book.title, color = theme.textPrimary, fontWeight = FontWeight.Bold)
                                    Text(book.author, color = theme.textSecondary, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}

@Composable
fun LibraryBookItem(book: Book, onClick: () -> Unit, onRemove: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val context = LocalContext.current
    
    val drawableName = book.coverUrl.substringAfterLast("/")
    val resourceId = remember(drawableName) {
        context.resources.getIdentifier(drawableName, "drawable", context.packageName)
    }

    Surface(
        color = theme.surface,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (resourceId != 0) {
                Image(
                    painter = painterResource(id = resourceId),
                    contentDescription = null,
                    modifier = Modifier
                        .width(60.dp)
                        .height(90.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .width(60.dp)
                        .height(90.dp)
                        .background(book.colorStart, RoundedCornerShape(6.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(book.iconEmoji, fontSize = 28.sp)
                }
            }

            Column(
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f)
            ) {
                Text(
                    text = book.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = theme.textPrimary,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
                Text(
                    text = book.author,
                    style = MaterialTheme.typography.bodySmall,
                    color = theme.textSecondary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            IconButton(onClick = onRemove) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = "Kaldır",
                    tint = theme.textSecondary.copy(alpha = 0.6f),
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrowseTab(onBookClick: (Book) -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    val context = LocalContext.current
    
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val turkishClassics = LectiaRepository.allAvailableBooks.filter { it.id.startsWith("tk_") }
    val worldClassics = LectiaRepository.allAvailableBooks.filter { it.id.startsWith("dk_") }
    val popularBooks = LectiaRepository.allAvailableBooks.filter { it.id.startsWith("p_") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        if (selectedCategory == null) {
            Text(
                text = strings.browse,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Serif
                ),
                color = theme.textPrimary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Search Bar
            Surface(
                color = theme.surface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = theme.textSecondary, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Kitap ara...",
                        color = theme.textSecondary,
                        fontSize = 14.sp
                    )
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(32.dp),
                contentPadding = PaddingValues(bottom = 32.dp)
            ) {
                item {
                    BrowseSection(
                        title = "Türk Klasikleri",
                        books = turkishClassics,
                        onBookClick = onBookClick,
                        onSeeAllClick = { selectedCategory = "Türk Klasikleri" }
                    )
                }
                item {
                    BrowseSection(
                        title = "Dünya Klasikleri",
                        books = worldClassics,
                        onBookClick = onBookClick,
                        onSeeAllClick = { selectedCategory = "Dünya Klasikleri" }
                    )
                }
                item {
                    BrowseSection(
                        title = "Popüler",
                        books = popularBooks,
                        onBookClick = onBookClick,
                        onSeeAllClick = { selectedCategory = "Popüler" }
                    )
                }
            }
        } else {
            val categoryBooks = when (selectedCategory) {
                "Türk Klasikleri" -> turkishClassics
                "Dünya Klasikleri" -> worldClassics
                "Popüler" -> popularBooks
                else -> emptyList()
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-10).dp)
                    .padding(top = 0.dp, bottom = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { selectedCategory = null }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri", tint = theme.textPrimary)
                }
                Text(
                    text = selectedCategory!!,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        fontSize = 24.sp
                    ),
                    color = theme.textPrimary
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(bottom = 32.dp),
                modifier = Modifier.offset(y = (-10).dp)
            ) {
                items(categoryBooks) { book ->
                    LargeBookCard(book = book, onClick = { onBookClick(book) })
                }
            }
        }
    }
}

@Composable
fun BrowseSection(
    title: String,
    books: List<Book>,
    onBookClick: (Book) -> Unit,
    onSeeAllClick: () -> Unit
) {
    val theme = LectiaRepository.currentTheme
    
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                ),
                color = theme.textPrimary
            )
            Text(
                text = "Tümü",
                color = theme.primary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onSeeAllClick() }
            )
        }
        
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(end = 20.dp)
        ) {
            items(books) { book ->
                BrowseBookCard(book = book, onClick = { onBookClick(book) })
            }
        }
    }
}

@Composable
fun BrowseBookCard(book: Book, onClick: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val context = LocalContext.current
    
    val drawableName = book.coverUrl.substringAfterLast("/")
    val resourceId = remember(drawableName) {
        context.resources.getIdentifier(drawableName, "drawable", context.packageName)
    }

    Column(
        modifier = Modifier
            .width(110.dp)
            .clickable { onClick() }
    ) {
        if (resourceId != 0) {
            Image(
                painter = painterResource(id = resourceId),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(book.colorStart, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(book.iconEmoji, fontSize = 32.sp)
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = book.title,
            color = theme.textPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = book.author,
            color = theme.textSecondary,
            fontSize = 10.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun LargeBookCard(book: Book, onClick: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val context = LocalContext.current
    
    val drawableName = book.coverUrl.substringAfterLast("/")
    val resourceId = remember(drawableName) {
        context.resources.getIdentifier(drawableName, "drawable", context.packageName)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        if (resourceId != 0) {
            Image(
                painter = painterResource(id = resourceId),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.7f)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.7f)
                    .background(book.colorStart, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(book.iconEmoji, fontSize = 48.sp)
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Text(
            text = book.title,
            color = theme.textPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = book.author,
            color = theme.textSecondary,
            fontSize = 14.sp,
            maxLines = 1
        )
    }
}

@Composable
fun StatsTab() {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    
    var liveMinutes by remember { mutableLongStateOf(LectiaRepository.totalReadingMinutes) }
    LaunchedEffect(Unit) {
        while(true) {
            delay(5000)
            liveMinutes = LectiaRepository.totalReadingMinutes
        }
    }

    val hours = liveMinutes / 60
    val minutes = liveMinutes % 60
    val timeStr = if (hours > 0) "${hours}s ${minutes}d" else "${minutes}d"

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 32.dp, top = 10.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = strings.stats,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        fontFamily = FontFamily.Serif
                    ),
                    color = theme.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                val infiniteTransition = rememberInfiniteTransition(label = "live_pulse")
                val dotAlpha by infiniteTransition.animateFloat(
                    initialValue = 1f,
                    targetValue = 0.3f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(1000),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "dot_alpha"
                )
                
                Surface(
                    color = Color(0xFF4CAF50).copy(alpha = 0.2f),
                    shape = CircleShape,
                    modifier = Modifier.size(16.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(Color(0xFF4CAF50).copy(alpha = dotAlpha), CircleShape)
                        )
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Okuma Süresi",
                        value = timeStr,
                        icon = Icons.Default.AccessTime,
                        color = Color(0xFF6C63FF),
                        details = "• Haftalık Toplam: ${LectiaRepository.weeklyActivity.sum()} dk\n• Günlük Ort: ${LectiaRepository.weeklyActivity.sum() / 7} dk\n• Toplam Süre: $timeStr"
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Sayfa",
                        value = LectiaRepository.totalPagesRead.toString(),
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        color = Color(0xFFFF5252),
                        details = "• Toplam Sayfa: ${LectiaRepository.totalPagesRead}\n• Hız: 2.1 dk/sayfa\n• Bugün: 42 sayfa"
                    )
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Bitirilen Kitap",
                        value = LectiaRepository.finishedBookIds.size.toString(),
                        icon = Icons.Default.CheckCircle,
                        color = Color(0xFF4CAF50),
                        details = "• Kitaplıkta: ${LectiaRepository.books.size} kitap\n• Yıllık Hedef: 50 kitap\n• Tamamlanma: %0"
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    StatCard(
                        title = "Okuma Serisi",
                        value = "${LectiaRepository.readingStreak} Gün",
                        icon = Icons.Default.Whatshot,
                        color = Color(0xFFFF9800),
                        details = "• Mevcut Seri: ${LectiaRepository.readingStreak} gün\n• En Uzun Seri: 24 Gün\n• İstikrar Skoru: %85"
                    )
                }
            }
        }

        item {
            Text(
                "Haftalık Aktivite",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp),
                color = theme.textPrimary,
                modifier = Modifier.padding(top = 10.dp)
            )
            Spacer(modifier = Modifier.height(18.dp))
            ActivityChart(LectiaRepository.weeklyActivity, theme)
        }

        item {
            Text(
                "Kütüphane Analizi",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp),
                color = theme.textPrimary,
                modifier = Modifier.padding(top = 10.dp)
            )
            Spacer(modifier = Modifier.height(18.dp))
            LibraryAnalysisSection(theme)
        }
    }
}

@Composable
fun StatCard(title: String, value: String, icon: ImageVector, color: Color, details: String) {
    var showDetails by remember { mutableStateOf(false) }
    val theme = LectiaRepository.currentTheme

    Surface(
        color = theme.surface,
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { showDetails = !showDetails }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = color.copy(alpha = 0.15f),
                    shape = CircleShape,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        icon,
                        contentDescription = null,
                        modifier = Modifier.padding(6.dp),
                        tint = color
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(title, color = theme.textSecondary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(value, color = theme.textPrimary, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            
            AnimatedVisibility(
                visible = showDetails,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp), color = theme.divider)
                    Text(
                        text = details,
                        color = theme.textSecondary,
                        fontSize = 11.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ActivityChart(data: List<Int>, theme: AppTheme) {
    val days = listOf("Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz")
    val maxVal = (data.maxOrNull() ?: 1).toFloat().coerceAtLeast(100f)

    Surface(
        color = theme.surface,
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.fillMaxWidth().height(220.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            data.forEachIndexed { index, value ->
                val barHeight = remember { Animatable(0f) }
                LaunchedEffect(value) {
                    barHeight.animateTo(
                        targetValue = (value / maxVal),
                        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessLow)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .width(18.dp)
                            .height(140.dp * barHeight.value)
                            .background(
                                brush = Brush.verticalGradient(
                                    listOf(theme.primary, theme.primary.copy(alpha = 0.3f))
                                ),
                                shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                            )
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(days[index], color = theme.textSecondary, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun LibraryAnalysisSection(theme: AppTheme) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        AnalysisItem(
            emoji = "📈",
            title = "Okuma Artışı",
            desc = "Geçen haftaya göre okuma süreniz arttı.",
            trend = "+%12",
            theme = theme
        )
        AnalysisItem(
            emoji = "🎯",
            title = "Odaklanma Süresi",
            desc = "Kesintisiz ortalama okuma süreniz.",
            trend = "45 dk",
            theme = theme
        )
        AnalysisItem(
            emoji = "✍️",
            title = "Favori Yazar",
            desc = "En çok eserini okuduğunuz yazar.",
            trend = "Reşat Nuri",
            theme = theme
        )
    }
}

@Composable
fun AnalysisItem(emoji: String, title: String, desc: String, trend: String, theme: AppTheme) {
    Surface(
        color = theme.surface,
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(emoji, fontSize = 16.sp)
            }
            Column(
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .weight(1f)
            ) {
                Text(title, color = theme.textSecondary, fontSize = 10.sp)
                Text(desc, color = theme.textPrimary, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Text(trend, color = theme.primary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsTab(onLogout: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    val context = LocalContext.current
    
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showReadingSettings by remember { mutableStateOf(false) }
    var showSoundSettings by remember { mutableStateOf(false) }
    var showEditProfile by remember { mutableStateOf(false) }
    
    var showFavoritesDialog by remember { mutableStateOf(false) }
    var showReviewsDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> uri?.let { LectiaRepository.profileImageUri = it } }
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        item {
            Text(
                text = strings.settings,
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp,
                    fontFamily = FontFamily.Serif
                ),
                color = theme.textPrimary,
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        // Profile Section
        item {
            Surface(
                color = theme.surface,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box {
                        Surface(
                            modifier = Modifier.size(64.dp),
                            shape = CircleShape,
                            color = theme.primary.copy(alpha = 0.1f),
                            border = androidx.compose.foundation.BorderStroke(2.dp, theme.primary)
                        ) {
                            if (LectiaRepository.profileImageUri != null) {
                                AsyncImage(
                                    model = LectiaRepository.profileImageUri,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize().clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    modifier = Modifier.padding(12.dp),
                                    tint = theme.primary
                                )
                            }
                        }
                        Surface(
                            modifier = Modifier
                                .size(24.dp)
                                .align(Alignment.BottomEnd)
                                .clickable { photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                            shape = CircleShape,
                            color = theme.primary
                        ) {
                            Icon(
                                Icons.Default.CameraAlt,
                                contentDescription = "Fotoğraf Yükle",
                                modifier = Modifier.padding(4.dp),
                                tint = Color.White
                            )
                        }
                    }
                    
                    Column(modifier = Modifier.padding(start = 16.dp).weight(1f)) {
                        Text(
                            text = LectiaRepository.userName,
                            color = theme.textPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = LectiaRepository.userEmail,
                            color = theme.textSecondary,
                            fontSize = 12.sp
                        )
                    }
                    
                    IconButton(onClick = { showEditProfile = true }) {
                        Icon(Icons.Default.Edit, contentDescription = "Düzenle", tint = theme.primary, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }

        // HESAP
        item { SettingsSectionHeader(strings.account, theme) }
        item {
            SettingsItem(
                icon = Icons.Default.Favorite,
                title = strings.favorites,
                theme = theme,
                onClick = { showFavoritesDialog = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.Default.RateReview,
                title = strings.reviews,
                theme = theme,
                onClick = { showReviewsDialog = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.Default.Notifications,
                title = strings.notifications,
                theme = theme,
                showSwitch = true,
                switchChecked = LectiaRepository.isNotificationsEnabled,
                onSwitchChange = { LectiaRepository.isNotificationsEnabled = it },
                onClick = {}
            )
        }

        // UYGULAMA
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { SettingsSectionHeader(strings.application, theme) }
        item {
            SettingsItem(
                icon = Icons.AutoMirrored.Filled.MenuBook,
                title = strings.readingSettings,
                theme = theme,
                onClick = { showReadingSettings = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.AutoMirrored.Filled.VolumeUp,
                title = strings.soundSettings,
                theme = theme,
                onClick = { showSoundSettings = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.Default.Language,
                title = strings.language,
                theme = theme,
                onClick = { showLanguageDialog = true }
            )
        }

        // DESTEK
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { SettingsSectionHeader(strings.support, theme) }
        item {
            SettingsItem(
                icon = Icons.AutoMirrored.Filled.Help,
                title = strings.helpCenter,
                theme = theme,
                onClick = { showHelpDialog = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.Default.PrivacyTip,
                title = strings.privacyPolicy,
                theme = theme,
                onClick = { showPrivacyDialog = true }
            )
        }
        item {
            SettingsItem(
                icon = Icons.Default.Info,
                title = strings.about,
                theme = theme,
                onClick = { showAboutDialog = true }
            )
        }

        // Logout
        item { Spacer(modifier = Modifier.height(32.dp)) }
        item {
            Surface(
                color = Color.Transparent,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { 
                        onLogout()
                    }
                    .padding(vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = Color(0xFFFF5252), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = strings.logout,
                        color = Color(0xFFFF5252),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            containerColor = theme.surface,
            title = { Text(strings.selectLanguage, color = theme.textPrimary) },
            text = {
                Column {
                    val languages = listOf("Türkçe", "English", "Deutsch", "Français")
                    languages.forEach { lang ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { 
                                    LectiaRepository.currentLanguage = lang
                                    showLanguageDialog = false
                                }
                                .padding(vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = LectiaRepository.currentLanguage == lang,
                                onClick = { 
                                    LectiaRepository.currentLanguage = lang
                                    showLanguageDialog = false
                                },
                                colors = RadioButtonDefaults.colors(selectedColor = theme.primary)
                            )
                            Text(
                                text = lang,
                                modifier = Modifier.padding(start = 16.dp),
                                color = theme.textPrimary
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguageDialog = false }) {
                    Text(strings.cancel, color = theme.primary)
                }
            }
        )
    }

    if (showReadingSettings) {
        ReadingSettingsDialog(onDismiss = { showReadingSettings = false })
    }

    if (showSoundSettings) {
        SoundSettingsDialog(onDismiss = { showSoundSettings = false })
    }

    if (showEditProfile) {
        EditProfileDialog(onDismiss = { showEditProfile = false })
    }
    
    if (showFavoritesDialog) {
        SimpleInfoDialog(
            title = strings.favorites,
            content = "Favori kitaplarınız burada listelenir. Henüz bir kitabı favorilerinize eklemediniz.",
            onDismiss = { showFavoritesDialog = false }
        )
    }
    
    if (showReviewsDialog) {
        SimpleInfoDialog(
            title = strings.reviews,
            content = "Kitaplara yaptığınız yorumlar ve puanlamalar bu bölümde yer alır.",
            onDismiss = { showReviewsDialog = false }
        )
    }
    
    if (showHelpDialog) {
        HelpCenterDialog(onDismiss = { showHelpDialog = false })
    }
    
    if (showPrivacyDialog) {
        PrivacyPolicyDialog(onDismiss = { showPrivacyDialog = false })
    }

    if (showAboutDialog) {
        AboutDialog(onDismiss = { showAboutDialog = false })
    }
}

@Composable
fun HelpCenterDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text(strings.helpCenter, color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text("Sıkça Sorulan Sorular", color = theme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
                
                HelpItem("Nasıl kitap okurum?", "Kütüphanenizden veya Keşfet sekmesinden bir kitaba tıklayarak okumaya başlayabilirsiniz.", theme)
                HelpItem("Okuma ayarlarını nasıl değiştiririm?", "Okuma sırasında ekranın ortasına dokunarak ayarlar panelini açabilir veya Ayarlar sekmesini kullanabilirsiniz.", theme)
                HelpItem("Gece modu var mı?", "Evet, hem uygulama genelinde hem de okuyucu içinde koyu tema desteği mevcuttur.", theme)
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = theme.divider)
                Text("Bize Ulaşın", color = theme.textPrimary, fontWeight = FontWeight.Bold)
                Text("E-posta: destek@lectia.com", color = theme.textSecondary, fontSize = 14.sp)
                Text("Çalışma Saatleri: 09:00 - 18:00", color = theme.textSecondary, fontSize = 14.sp)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Tamam", color = theme.primary) }
        }
    )
}

@Composable
fun HelpItem(question: String, answer: String, theme: AppTheme) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(question, color = theme.textPrimary, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        Text(answer, color = theme.textSecondary, fontSize = 13.sp)
    }
}

@Composable
fun PrivacyPolicyDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text(strings.privacyPolicy, color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                PrivacySection("1. Veri Toplama", "E-posta adresiniz ve profil bilgileriniz sadece size daha iyi bir hizmet sunmak amacıyla toplanır.", theme)
                PrivacySection("2. Veri Kullanımı", "Okuma alışkanlıklarınız, size özel kitap önerileri sunmak ve istatistiklerinizi tutmak için kullanılır.", theme)
                PrivacySection("3. Üçüncü Taraflar", "Verileriniz kesinlikle üçüncü taraf reklam şirketleri veya kurumlarla paylaşılmaz.", theme)
                PrivacySection("4. Güvenlik", "Tüm verileriniz endüstri standardı şifreleme yöntemleri ile korunmaktadır.", theme)
                
                Text("\nSon Güncelleme: Ocak 2026", color = theme.textSecondary, fontSize = 11.sp)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("Kabul Ediyorum", color = theme.primary) }
        }
    )
}

@Composable
fun PrivacySection(title: String, content: String, theme: AppTheme) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(title, color = theme.textPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
        Text(content, color = theme.textSecondary, fontSize = 13.sp)
    }
}

@Composable
fun SimpleInfoDialog(title: String, content: String, onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text(title, color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = { Text(content, color = theme.textPrimary) },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tamam", color = theme.primary)
            }
        }
    )
}

@Composable
fun AboutDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = {
            Text(
                text = strings.about,
                color = theme.textPrimary,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Lectia 📖",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontFamily = FontFamily.Serif
                    ),
                    color = theme.primary
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Designed & Developed by Ece",
                    style = MaterialTheme.typography.bodyMedium,
                    color = theme.textPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "© 2026 Lectia",
                    style = MaterialTheme.typography.bodySmall,
                    color = theme.textSecondary
                )
                Text(
                    text = "Versiyon 1.0.0",
                    style = MaterialTheme.typography.labelSmall,
                    color = theme.textSecondary.copy(alpha = 0.7f)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Kapat", color = theme.primary, fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun ReadingSettingsDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text(strings.readingSettings, color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(text = "${strings.fontSize}: ${LectiaRepository.globalFontSize}", color = theme.textPrimary, fontSize = 14.sp)
                Slider(
                    value = LectiaRepository.globalFontSize.toFloat(),
                    onValueChange = { LectiaRepository.globalFontSize = it.toInt() },
                    valueRange = 12f..32f,
                    colors = SliderDefaults.colors(thumbColor = theme.primary, activeTrackColor = theme.primary)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "${strings.lineHeight}: ${"%.1f".format(Locale.US, LectiaRepository.readingLineHeight)}", color = theme.textPrimary, fontSize = 14.sp)
                Slider(
                    value = LectiaRepository.readingLineHeight,
                    onValueChange = { LectiaRepository.readingLineHeight = it },
                    valueRange = 1.0f..2.5f,
                    colors = SliderDefaults.colors(thumbColor = theme.primary, activeTrackColor = theme.primary)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.save, color = theme.primary, fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun SoundSettingsDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text(strings.soundSettings, color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                Text(text = "${strings.ttsRate}: ${"%.1f".format(Locale.US, LectiaRepository.ttsRate)}", color = theme.textPrimary, fontSize = 14.sp)
                Slider(
                    value = LectiaRepository.ttsRate,
                    onValueChange = { LectiaRepository.ttsRate = it },
                    valueRange = 0.5f..2.0f,
                    colors = SliderDefaults.colors(thumbColor = theme.primary, activeTrackColor = theme.primary)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "${strings.ttsPitch}: ${"%.1f".format(Locale.US, LectiaRepository.ttsPitch)}", color = theme.textPrimary, fontSize = 14.sp)
                Slider(
                    value = LectiaRepository.ttsPitch,
                    onValueChange = { LectiaRepository.ttsPitch = it },
                    valueRange = 0.5f..2.0f,
                    colors = SliderDefaults.colors(thumbColor = theme.primary, activeTrackColor = theme.primary)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.save, color = theme.primary, fontWeight = FontWeight.Bold)
            }
        }
    )
}

@Composable
fun EditProfileDialog(onDismiss: () -> Unit) {
    val theme = LectiaRepository.currentTheme
    val strings = LectiaRepository.getStrings()
    val context = LocalContext.current
    
    var tempName by remember { mutableStateOf(LectiaRepository.userName) }
    var tempEmail by remember { mutableStateOf(LectiaRepository.userEmail) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = theme.surface,
        title = { Text("Profili Düzenle", color = theme.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(modifier = Modifier.padding(vertical = 8.dp)) {
                OutlinedTextField(
                    value = tempName,
                    onValueChange = { tempName = it },
                    label = { Text(strings.name) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = theme.textPrimary,
                        unfocusedTextColor = theme.textPrimary,
                        focusedBorderColor = theme.primary,
                        unfocusedBorderColor = theme.divider
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = tempEmail,
                    onValueChange = { tempEmail = it },
                    label = { Text(strings.email) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = theme.textPrimary,
                        unfocusedTextColor = theme.textPrimary,
                        focusedBorderColor = theme.primary,
                        unfocusedBorderColor = theme.divider
                    )
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                LectiaRepository.userName = tempName
                LectiaRepository.userEmail = tempEmail
                Toast.makeText(context, strings.profileUpdated, Toast.LENGTH_SHORT).show()
                onDismiss()
            }) {
                Text(strings.save, color = theme.primary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.cancel, color = theme.textSecondary)
            }
        }
    )
}

@Composable
fun SettingsSectionHeader(title: String, theme: AppTheme) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelLarge,
        color = theme.textSecondary,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 12.dp)
    )
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    theme: AppTheme,
    showSwitch: Boolean = false,
    switchChecked: Boolean = false,
    onSwitchChange: (Boolean) -> Unit = {},
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !showSwitch) { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = theme.textSecondary,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = title,
            modifier = Modifier.padding(start = 16.dp).weight(1f),
            color = theme.textPrimary,
            fontSize = 16.sp
        )
        if (showSwitch) {
            Switch(
                checked = switchChecked,
                onCheckedChange = onSwitchChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = theme.primary,
                    uncheckedThumbColor = theme.textSecondary,
                    uncheckedTrackColor = theme.divider
                )
            )
        } else {
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = theme.textSecondary.copy(alpha = 0.5f),
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
