import 'package:flutter/material.dart';
import '../models/models.dart';
import 'library_tab.dart';
import 'browse_tab.dart';
import 'stats_tab.dart';
import 'settings_tab.dart';

class MainShell extends StatefulWidget {
  final Function(Book) onBookClick;
  final Function(Book) onDirectReadClick;
  final VoidCallback onLogout;

  const MainShell({
    super.key,
    required this.onBookClick,
    required this.onDirectReadClick,
    required this.onLogout,
  });

  @override
  State<MainShell> createState() => _MainShellState();
}

class _MainShellState extends State<MainShell> {
  int _selectedIndex = 0;

  @override
  Widget build(BuildContext context) {
    // Sekmelere tıklandığında ne olacağını alt tablara iletiyoruz
    final List<Widget> _tabs = [
      LibraryTab(onBookClick: widget.onBookClick),
      BrowseTab(onBookClick: widget.onBookClick),
      const StatsTab(),
      SettingsTab(onLogout: widget.onLogout),
    ];

    return Scaffold(
      body: IndexedStack(
        index: _selectedIndex,
        children: _tabs,
      ),
      bottomNavigationBar: Container(
        decoration: BoxDecoration(
          border: Border(top: BorderSide(color: Colors.white.withOpacity(0.05), width: 0.5)),
        ),
        child: BottomNavigationBar(
          currentIndex: _selectedIndex,
          onTap: (index) => setState(() => _selectedIndex = index),
          type: BottomNavigationBarType.fixed,
          backgroundColor: const Color(0xFF0F0F10),
          selectedItemColor: const Color(0xFF6C63FF),
          unselectedItemColor: Colors.grey,
          selectedFontSize: 12,
          unselectedFontSize: 12,
          elevation: 0,
          items: const [
            BottomNavigationBarItem(icon: Icon(Icons.menu_book_rounded), label: 'Kütüphane'),
            BottomNavigationBarItem(icon: Icon(Icons.explore_rounded), label: 'Keşfet'),
            BottomNavigationBarItem(icon: Icon(Icons.trending_up_rounded), label: 'İstatistik'),
            BottomNavigationBarItem(icon: Icon(Icons.settings_rounded), label: 'Ayarlar'),
          ],
        ),
      ),
    );
  }
}
