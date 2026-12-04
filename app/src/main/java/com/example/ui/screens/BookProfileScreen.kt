package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lectia.R
import com.example.model.AppTheme
import com.example.model.Book
import com.example.model.LectiaRepository

enum class ProfileSubTab { ABOUT, CHAPTERS }

@Composable
fun BookProfileScreen(
    book: Book,
    onBack: () -> Unit,
    onReadNow: (Book, Int) -> Unit
) {
    val context = LocalContext.current
    var activeSubTab by remember { mutableStateOf(ProfileSubTab.ABOUT) }
    val theme = LectiaRepository.currentTheme
    
    var inLibraryState by remember { 
        mutableStateOf(LectiaRepository.books.any { it.id == book.id })
    }

    val drawableName = book.coverUrl.substringAfterLast("/")
    val resourceId = remember(drawableName) {
        context.resources.getIdentifier(drawableName, "drawable", context.packageName)
    }

    Box(modifier = Modifier.fillMaxSize().background(theme.background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Header Bölümü - Kitap adı ve kapak
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                // Arka Plan Gradyanı - Daha koyu ve belirgin yapıldı
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(book.colorStart.copy(alpha = 0.8f), theme.background)
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(top = 80.dp, bottom = 40.dp), // Boşluklar artırıldı
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Kitap kapağı
                    Surface(
                        modifier = Modifier
                            .width(160.dp)
                            .height(240.dp)
                            .shadow(30.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        color = theme.surface
                    ) {
                        if (resourceId != 0) {
                            Image(
                                painter = painterResource(id = resourceId),
                                contentDescription = book.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Brush.linearGradient(listOf(book.colorStart, book.colorEnd))),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(book.iconEmoji, fontSize = 64.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Kitap Adı - Görünürlük için net beyaz ve daha kalın font kullanıldı
                    Text(
                        text = book.title,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Serif,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 28.dp)
                    )
                    Text(
                        text = book.author,
                        fontSize = 18.sp,
                        color = theme.textSecondary,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            // Puan ve İnceleme Satırı - Aşağı doğru hizalandı
            Spacer(modifier = Modifier.height(40.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ProfileStatItem("Puan", if(book.rating == 0f) "4.9" else book.rating.toString(), theme)
                ProfileStatItem("İnceleme", if(book.reviewsCount == "0") "2.4K" else book.reviewsCount, theme)
                ProfileStatItem("Okunma", if(book.views == "0") "120K" else book.views, theme)
            }
            Spacer(modifier = Modifier.height(40.dp))

            // Aksiyon Butonları
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { onReadNow(book, 1) },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = theme.primary)
                ) {
                    Text("Şimdi Oku", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                
                OutlinedButton(
                    onClick = {
                        if (inLibraryState) {
                            LectiaRepository.removeBook(book.id)
                            inLibraryState = false
                            Toast.makeText(context, "Kütüphaneden çıkarıldı", Toast.LENGTH_SHORT).show()
                        } else {
                            LectiaRepository.addBook(book)
                            inLibraryState = true
                            Toast.makeText(context, "Kütüphaneye eklendi", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, theme.primary)
                ) {
                    Text(
                        if (inLibraryState) "Kütüphanede" else "Kütüphaneye Ekle",
                        color = theme.primary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }
            }

            // Sekmeler
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp)
                    .background(theme.surface)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    TabItem("Hakkında", activeSubTab == ProfileSubTab.ABOUT, theme) { activeSubTab = ProfileSubTab.ABOUT }
                }
                Box(modifier = Modifier.weight(1f)) {
                    TabItem("Bölümler", activeSubTab == ProfileSubTab.CHAPTERS, theme) { activeSubTab = ProfileSubTab.CHAPTERS }
                }
            }

            Box(modifier = Modifier.fillMaxWidth().heightIn(min = 400.dp)) {
                Crossfade(targetState = activeSubTab, label = "profile_tab_fade") { tab ->
                    when (tab) {
                        ProfileSubTab.ABOUT -> AboutSection(book, theme)
                        ProfileSubTab.CHAPTERS -> ChaptersSection(book, theme, onReadNow)
                    }
                }
            }
        }

        // Sabit Geri Dön Butonu
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .statusBarsPadding()
                .padding(12.dp)
                .align(Alignment.TopStart)
                .background(Color.Black.copy(alpha = 0.3f), CircleShape)
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack, 
                contentDescription = "Geri", 
                tint = Color.White
            )
        }

        // Sosyal Medya Linkleri
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .padding(12.dp)
                .align(Alignment.TopEnd),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            SocialIconProfile(iconRes = R.drawable.ic_facebook, size = 28.dp) {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com")))
            }
            SocialIconProfile(iconRes = R.drawable.ic_google, size = 22.dp) {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com")))
            }
            SocialIconProfile(iconRes = R.drawable.ic_twitter, size = 18.dp) {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.x.com")))
            }
        }
    }
}

@Composable
fun SocialIconProfile(iconRes: Int, size: Dp, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.size(40.dp),
        shape = CircleShape,
        color = Color.Black.copy(alpha = 0.3f),
        onClick = onClick
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = Color.Unspecified,
                modifier = Modifier.size(size)
            )
        }
    }
}

@Composable
fun ProfileStatItem(label: String, value: String, theme: AppTheme) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, color = theme.textPrimary)
        Text(label, fontSize = 13.sp, color = theme.textSecondary, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
fun TabItem(text: String, isSelected: Boolean, theme: AppTheme, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 18.dp)
            .drawBehind {
                if (isSelected) {
                    drawRect(
                        color = theme.primary,
                        topLeft = Offset(0f, this.size.height - 3.dp.toPx()),
                        size = Size(this.size.width, 3.dp.toPx())
                    )
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) theme.primary else theme.textSecondary,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontSize = 16.sp
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutSection(book: Book, theme: AppTheme) {
    Column(modifier = Modifier.padding(24.dp)) {
        Text("Özet", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = theme.textPrimary)
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = book.synopsis.ifEmpty { "Bu kitap için henüz bir özet eklenmemiş." }, 
            color = theme.textSecondary, 
            lineHeight = 26.sp,
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        Text("Etiketler", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = theme.textPrimary)
        Spacer(modifier = Modifier.height(14.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (book.tags.isEmpty()) {
                TagChip("Klasik", theme)
                TagChip("Edebiyat", theme)
            } else {
                book.tags.forEach { tag ->
                    TagChip(tag, theme)
                }
            }
        }
        Spacer(modifier = Modifier.height(60.dp))
    }
}

@Composable
fun TagChip(tag: String, theme: AppTheme) {
    Surface(
        color = theme.primary.copy(alpha = 0.12f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            tag,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = theme.primary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun ChaptersSection(
    book: Book,
    theme: AppTheme,
    onChapterClick: (Book, Int) -> Unit
) {
    val chapters = LectiaRepository.chaptersMap[book.id] ?: emptyList()

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        if (chapters.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Bu kitap için henüz bölüm bulunmuyor.",
                    color = theme.textSecondary,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            chapters.forEach { chapter ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onChapterClick(book, chapter.number)
                        }
                        .padding(vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(44.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = theme.primary.copy(alpha = 0.12f)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = chapter.number.toString(),
                                color = theme.primary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = chapter.title,
                            color = theme.textPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Bölüm ${chapter.number}",
                            color = theme.textSecondary,
                            fontSize = 13.sp
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Bölümü aç",
                        tint = theme.textSecondary
                    )
                }

                HorizontalDivider(
                    color = theme.textSecondary.copy(alpha = 0.12f)
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
