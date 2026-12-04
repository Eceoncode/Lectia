import 'package:flutter/material.dart';
import '../models/models.dart';
import '../repository/lectia_repository.dart';
import 'login_screen.dart';
import 'main_shell.dart';
import 'book_profile_screen.dart';
import 'chapter_reader_screen.dart';

abstract class Screen {}

class LoginScreenState extends Screen {}

class HomeScreenState extends Screen {}

class BookProfileScreenState extends Screen {
  final Book book;
  BookProfileScreenState(this.book);
}

class ChapterReaderScreenState extends Screen {
  final Book book;
  final int chapterNumber;
  ChapterReaderScreenState(this.book, this.chapterNumber);
}

class MainAppContainer extends StatefulWidget {
  const MainAppContainer({super.key});

  @override
  State<MainAppContainer> createState() => _MainAppContainerState();
}

class _MainAppContainerState extends State<MainAppContainer> {
  Screen _currentScreen = LoginScreenState();

  void _navigateTo(Screen screen) {
    setState(() {
      _currentScreen = screen;
    });
  }

  @override
  Widget build(BuildContext context) {
    return PopScope(
      canPop: _currentScreen is LoginScreenState || _currentScreen is HomeScreenState,
      onPopInvokedWithResult: (didPop, result) {
        if (didPop) return;
        
        setState(() {
          if (_currentScreen is BookProfileScreenState) {
            _currentScreen = HomeScreenState();
          } else if (_currentScreen is ChapterReaderScreenState) {
            final state = _currentScreen as ChapterReaderScreenState;
            _currentScreen = BookProfileScreenState(state.book);
          }
        });
      },
      child: Scaffold(
        body: AnimatedSwitcher(
          duration: const Duration(milliseconds: 400),
          transitionBuilder: (Widget child, Animation<double> animation) {
            return FadeTransition(opacity: animation, child: child);
          },
          child: _buildCurrentScreen(),
        ),
      ),
    );
  }

  Widget _buildCurrentScreen() {
    final screen = _currentScreen;

    if (screen is LoginScreenState) {
      return LoginScreen(
        key: const ValueKey('Login'),
        onGuestClick: () => _navigateTo(HomeScreenState()),
      );
    }

    if (screen is HomeScreenState) {
      return MainShell(
        key: const ValueKey('Home'),
        onBookClick: (book) => _navigateTo(BookProfileScreenState(book)),
        onDirectReadClick: (book) => _navigateTo(ChapterReaderScreenState(book, 1)),
        onLogout: () => _navigateTo(LoginScreenState()),
      );
    }

    if (screen is BookProfileScreenState) {
      return BookProfileScreen(
        key: ValueKey('Profile_${screen.book.id}'),
        book: screen.book,
        onBack: () => _navigateTo(HomeScreenState()),
        onReadNow: (book, chapterNum) => _navigateTo(ChapterReaderScreenState(book, chapterNum)),
      );
    }

    if (screen is ChapterReaderScreenState) {
      return ChapterReaderScreen(
        key: ValueKey('Reader_${screen.book.id}_${screen.chapterNumber}'),
        book: screen.book,
        chapterNumber: screen.chapterNumber,
        onBack: () => _navigateTo(BookProfileScreenState(screen.book)),
      );
    }

    return const SizedBox.shrink();
  }
}
