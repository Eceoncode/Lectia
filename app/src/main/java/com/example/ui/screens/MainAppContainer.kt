package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.model.Book
import com.example.model.Chapter
import com.example.model.LectiaRepository
import com.example.ui.components.ImmersiveReaderEngine

sealed class Screen {
    object Login : Screen()
    object Home : Screen()
    data class BookProfile(val book: Book) : Screen()
    data class ChapterReader(val book: Book, val chapterNumber: Int) : Screen()
}

@Composable
fun MainAppContainer() {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }

    BackHandler(enabled = currentScreen != Screen.Login && currentScreen != Screen.Home) {
        currentScreen = when (val screen = currentScreen) {
            is Screen.BookProfile -> Screen.Home
            is Screen.ChapterReader -> Screen.BookProfile(screen.book)
            else -> Screen.Home
        }
    }

    Crossfade(
        targetState = currentScreen,
        label = "main_screen_navigator",
        modifier = Modifier.fillMaxSize()
    ) { screen ->
        when (screen) {
            is Screen.Login -> {
                LoginScreen(
                    onGuestClick = {
                        currentScreen = Screen.Home
                    }
                )
            }

            is Screen.Home -> {
                MainBottomTabShell(
                    onBookClick = { clickedBook ->
                        currentScreen = Screen.BookProfile(clickedBook)
                    },
                    onDirectReadClick = { clickedBook ->
                        currentScreen = Screen.ChapterReader(clickedBook, 1)
                    },
                    onLogout = {
                        currentScreen = Screen.Login
                    }
                )
            }

            is Screen.BookProfile -> {
                BookProfileScreen(
                    book = screen.book,
                    onBack = { currentScreen = Screen.Home },
                    onReadNow = { book, chNum ->
                        currentScreen = Screen.ChapterReader(book, chNum)
                    }
                )
            }

            is Screen.ChapterReader -> {
                val chapters = LectiaRepository.chaptersMap[screen.book.id] ?: emptyList()
                val targetChapter = chapters.find { it.number == screen.chapterNumber } 
                    ?: chapters.firstOrNull() 
                    ?: Chapter(
                        id = "default",
                        number = 1,
                        title = "Beginning",
                        content = "Content is being loaded...",
                        isLocked = false
                    )

                ImmersiveReaderEngine(
                    book = screen.book,
                    chapter = targetChapter,
                    onBack = {
                        currentScreen = Screen.BookProfile(screen.book)
                    },
                    onChapterUnlocked = {
                        // Kilit açma işlemi burada yönetilebilir
                    },
                    onChapterChange = { newChNum ->
                        currentScreen = Screen.ChapterReader(screen.book, newChNum)
                    }
                )
            }
        }
    }
}
