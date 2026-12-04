package com.example.ui.components

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Book
import com.example.model.Chapter
import com.example.model.LectiaRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

enum class ReaderTheme(val label: String, val bg: Color, val text: Color, val secondaryText: Color, val cardBg: Color) {
    WHITE("Beyaz", Color(0xFFFFFFFF), Color(0xFF1E293B), Color(0xFF64748B), Color(0xFFF1F5F9)),
    DARK("Koyu", Color(0xFF121212), Color(0xFFE2E8F0), Color(0xFF94A3B8), Color(0xFF1E293B))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImmersiveReaderEngine(
    book: Book,
    chapter: Chapter,
    onBack: () -> Unit,
    onChapterUnlocked: () -> Unit,
    @Suppress("UNUSED_PARAMETER") onChapterChange: (Int) -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // HUD States
    var currentTheme by remember { mutableStateOf(if (LectiaRepository.isDarkMode) ReaderTheme.DARK else ReaderTheme.WHITE) }
    var fontSize by remember { mutableIntStateOf(LectiaRepository.globalFontSize) }
    var isHUDVisible by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var isListening by remember { mutableStateOf(false) }

    val scrollState = rememberLazyListState()
    var isChapterUnlockedState by remember(chapter.number) { mutableStateOf(!chapter.isLocked) }

    // Content split for display
    val displayParagraphs = remember(chapter.content, chapter.paragraphs) {
        if (chapter.paragraphs.isNotEmpty()) chapter.paragraphs 
        else chapter.content.split("\n").filter { it.isNotBlank() }
    }

    // TTS Setup
    var tts: TextToSpeech? by remember { mutableStateOf(null) }
    
    LaunchedEffect(Unit) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.let { engine ->
                    engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                        override fun onStart(utteranceId: String?) {
                            coroutineScope.launch { isListening = true }
                        }
                        override fun onDone(utteranceId: String?) {
                            coroutineScope.launch { isListening = false }
                        }
                        override fun onError(utteranceId: String?) {
                            coroutineScope.launch { isListening = false }
                        }
                    })
                }
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            tts?.stop()
            tts?.shutdown()
        }
    }

    val scrollPercentage by remember {
        derivedStateOf {
            if (displayParagraphs.isEmpty() || !isChapterUnlockedState) 0f else {
                val totalItems = displayParagraphs.size
                val currentItem = scrollState.firstVisibleItemIndex
                (currentItem.toFloat() / totalItems.toFloat() * 100f).coerceIn(0f, 100f)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(currentTheme.bg)) {
        SystemMetaBar(theme = currentTheme, scrollPercentage = scrollPercentage, chapterTitle = "Bölüm ${chapter.number}: ${chapter.title}")

        // Reading Content
        Box(
            modifier = Modifier.fillMaxSize().padding(top = 24.dp).pointerInput(isChapterUnlockedState) {
                detectTapGestures(
                    onTap = { offset ->
                        val width = size.width
                        when {
                            offset.x < width * 0.3f -> coroutineScope.launch { scrollState.animateScrollToItem((scrollState.firstVisibleItemIndex - 1).coerceAtLeast(0)) }
                            offset.x > width * 0.7f && isChapterUnlockedState -> coroutineScope.launch { scrollState.animateScrollToItem((scrollState.firstVisibleItemIndex + 1).coerceAtMost(displayParagraphs.size)) }
                            else -> {
                                isHUDVisible = !isHUDVisible
                                if (!isHUDVisible) { showSettings = false }
                            }
                        }
                    }
                )
            }
        ) {
            LazyColumn(state = scrollState, modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp), contentPadding = PaddingValues(top = 32.dp, bottom = 140.dp)) {
                item {
                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = book.title.uppercase(), color = currentTheme.secondaryText, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = chapter.title, color = currentTheme.text, fontSize = (fontSize + 10).sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center, lineHeight = (fontSize + 16).sp)
                        Box(modifier = Modifier.padding(vertical = 24.dp).width(60.dp).height(2.dp).background(currentTheme.secondaryText.copy(alpha = 0.3f)))
                    }
                }
                itemsIndexed(displayParagraphs.take(if (isChapterUnlockedState) displayParagraphs.size else 2)) { index, paragraph ->
                    val isLockedPreview = !isChapterUnlockedState && index == 1
                    Text(text = paragraph, fontSize = fontSize.sp, lineHeight = (fontSize * 1.8).sp, color = currentTheme.text, modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp).alpha(if (isLockedPreview) 0.3f else 1f))
                }
                if (!isChapterUnlockedState) {
                    item {
                        ContinuousScrollPaywallBox(theme = currentTheme, chapterPrice = chapter.coinPrice, onUnlock = {
                            if (LectiaRepository.userWallet.coins >= chapter.coinPrice) {
                                LectiaRepository.userWallet = LectiaRepository.userWallet.copy(
                                    coins = LectiaRepository.userWallet.coins - chapter.coinPrice
                                )
                                isChapterUnlockedState = true
                                onChapterUnlocked()
                            } else { Toast.makeText(context, "Yetersiz Jeton", Toast.LENGTH_SHORT).show() }
                        })
                    }
                }
            }
        }

        // HUD Panels
        AnimatedVisibility(visible = isHUDVisible, enter = fadeIn() + slideInVertically(), exit = fadeOut() + slideOutVertically()) {
            TopHUDBar(bookTitle = book.title, onBack = onBack)
        }

        AnimatedVisibility(visible = isHUDVisible, modifier = Modifier.align(Alignment.BottomCenter), enter = fadeIn() + slideInVertically { it }, exit = fadeOut() + slideOutVertically { it }) {
            BottomHUDDrawer(
                theme = currentTheme,
                fontSize = fontSize,
                showSettings = showSettings,
                isListening = isListening,
                onToggleSettings = { showSettings = !showSettings },
                onThemeToggle = { 
                    val newTheme = if (currentTheme == ReaderTheme.WHITE) ReaderTheme.DARK else ReaderTheme.WHITE
                    currentTheme = newTheme
                    LectiaRepository.isDarkMode = (newTheme == ReaderTheme.DARK)
                },
                onChangeFontSize = { delta -> fontSize = (fontSize + delta).coerceIn(12, 40) },
                onToggleTTS = {
                    if (isListening) {
                        tts?.stop()
                        isListening = false
                        Toast.makeText(context, "Sesli okuma durduruldu", Toast.LENGTH_SHORT).show()
                    } else {
                        if (displayParagraphs.isNotEmpty()) {
                            val currentLang = LectiaRepository.currentLanguage
                            val locale = when(currentLang) {
                                "Türkçe" -> Locale("tr", "TR")
                                "English" -> Locale.US
                                else -> Locale.getDefault()
                            }
                            
                            tts?.setLanguage(locale)
                            
                            // Tüm kitaplar ve paragraflar için sadece kadın sesini bul
                            val allVoices = tts?.voices?.toList() ?: emptyList()
                            val langVoices = allVoices.filter { it.locale.language.startsWith(locale.language, ignoreCase = true) }
                            
                            val femaleVoice = langVoices.find { v ->
                                val n = v.name.lowercase()
                                n.contains("female") || n.contains("ama") || n.contains("-a-") || n.contains("f0")
                            } ?: langVoices.firstOrNull()

                            if (femaleVoice != null) {
                                tts?.voice = femaleVoice
                            }
                            
                            // Ses tonunu kadın sesi için hafifçe optimize et
                            tts?.setPitch(1.15f)
                            tts?.setSpeechRate(LectiaRepository.ttsRate)

                            // Okumaya Başla
                            displayParagraphs.forEachIndexed { index, paragraph ->
                                val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
                                tts?.speak(paragraph, queueMode, null, "ReaderTTS_$index")
                            }
                            
                            isListening = true
                        }
                    }
                }
            )
        }
    }
}

@Composable
fun SystemMetaBar(theme: ReaderTheme, scrollPercentage: Float, chapterTitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().height(24.dp).background(theme.bg).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = chapterTitle, color = theme.secondaryText, fontSize = 10.sp, fontWeight = FontWeight.Medium)
        LinearProgressIndicator(
            progress = { scrollPercentage / 100f },
            modifier = Modifier.width(100.dp).height(2.dp).clip(CircleShape),
            color = theme.secondaryText,
            trackColor = theme.secondaryText.copy(alpha = 0.1f),
        )
        Text(text = "${scrollPercentage.toInt()}%", color = theme.secondaryText, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopHUDBar(bookTitle: String, onBack: () -> Unit) {
    TopAppBar(
        title = { Text(text = bookTitle, fontSize = 16.sp, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = LocalContentColor.current
        )
    )
}

@Composable
fun BottomHUDDrawer(
    theme: ReaderTheme,
    fontSize: Int,
    showSettings: Boolean,
    isListening: Boolean,
    onToggleSettings: () -> Unit,
    onThemeToggle: () -> Unit,
    onChangeFontSize: (Int) -> Unit,
    onToggleTTS: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = theme.bg.copy(alpha = 0.95f),
        tonalElevation = 8.dp,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp).navigationBarsPadding()) {
            if (showSettings) {
                // Yazı Boyutu Ayarı
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { onChangeFontSize(-2) }) {
                        Icon(Icons.Default.Remove, contentDescription = "Küçült", tint = theme.text)
                    }
                    Text(text = "Yazı Boyutu: $fontSize", modifier = Modifier.padding(horizontal = 24.dp), color = theme.text, fontWeight = FontWeight.Bold)
                    IconButton(onClick = { onChangeFontSize(2) }) {
                        Icon(Icons.Default.Add, contentDescription = "Büyüt", tint = theme.text)
                    }
                }
            }

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                IconButton(
                    onClick = onToggleSettings,
                    modifier = Modifier.align(Alignment.CenterStart)
                ) {
                    Icon(Icons.Default.TextFields, contentDescription = "Ayarlar", tint = if (showSettings) Color(0xFF6C63FF) else theme.text)
                }
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .clickable { onThemeToggle() }
                        .padding(horizontal = 8.dp)
                ) {
                    Text(text = if (theme == ReaderTheme.DARK) "Koyu" else "Beyaz", color = theme.text, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        onClick = { onThemeToggle() },
                        color = Color.Transparent
                    ) {
                        Switch(
                            checked = theme == ReaderTheme.DARK,
                            onCheckedChange = { onThemeToggle() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = Color(0xFF6C63FF),
                                uncheckedThumbColor = Color.Gray,
                                uncheckedTrackColor = Color.LightGray.copy(alpha = 0.5f)
                            )
                        )
                    }
                }

                IconButton(
                    onClick = onToggleTTS,
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Icon(if (isListening) Icons.Default.VolumeUp else Icons.Default.Headset, contentDescription = "Seslendirme", tint = if (isListening) Color(0xFF6C63FF) else theme.text)
                }
            }
        }
    }
}

@Composable
fun ContinuousScrollPaywallBox(theme: ReaderTheme, chapterPrice: Int, onUnlock: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp),
        colors = CardDefaults.cardColors(containerColor = theme.cardBg),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.Lock, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color(0xFFFFD700))
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Okumaya Devam Et", fontSize = 20.sp, fontWeight = FontWeight.Black, color = theme.text)
            Text(text = "Bu bölümü açarak hikayeye devam edebilirsiniz", fontSize = 14.sp, color = theme.secondaryText, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onUnlock,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C63FF)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MonetizationOn, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "$chapterPrice Jeton ile Aç", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
