import 'package:flutter/material.dart';
import '../repository/lectia_repository.dart';
import '../models/models.dart';

class BrowseTab extends StatelessWidget {
  final Function(Book) onBookClick;

  const BrowseTab({super.key, required this.onBookClick});

  @override
  Widget build(BuildContext context) {
    final repo = LectiaRepository();
    
    final turkishClassics = repo.allAvailableBooks.where((b) => b.id.startsWith("tk_")).toList();
    final worldClassics = repo.allAvailableBooks.where((b) => b.id.startsWith("dk_")).toList();

    return Scaffold(
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.all(20),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                "Keşfet",
                style: TextStyle(fontSize: 32, fontWeight: FontWeight.bold, fontFamily: 'Georgia'),
              ),
              const SizedBox(height: 20),
              
              // Search Bar
              Container(
                padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 12),
                decoration: BoxDecoration(
                  color: const Color(0xFF1E1E20),
                  borderRadius: BorderRadius.circular(12),
                ),
                child: const Row(
                  children: [
                    Icon(Icons.search, color: Colors.grey, size: 20),
                    SizedBox(width: 12),
                    Text("Kitap ara...", style: TextStyle(color: Colors.grey, fontSize: 14)),
                  ],
                ),
              ),
              const SizedBox(height: 32),

              _buildSection(context, "Türk Klasikleri", turkishClassics),
              const SizedBox(height: 32),
              _buildSection(context, "Dünya Klasikleri", worldClassics),
            ],
          ),
        ),
      ),
    );
  }

  Widget _buildSection(BuildContext context, String title, List<Book> books) {
    return Column(
      children: [
        Row(
          mainAxisAlignment: MainAxisAlignment.spaceBetween,
          children: [
            Text(title, style: const TextStyle(fontSize: 20, fontWeight: FontWeight.bold, fontFamily: 'Georgia')),
            const Text("Tümü", style: TextStyle(color: Color(0xFF6C63FF), fontWeight: FontWeight.bold, fontSize: 12)),
          ],
        ),
        const SizedBox(height: 16),
        SizedBox(
          height: 220,
          child: ListView.builder(
            scrollDirection: Axis.horizontal,
            itemCount: books.length,
            itemBuilder: (context, index) {
              final book = books[index];
              return _BookCard(
                book: book,
                onTap: () => onBookClick(book),
              );
            },
          ),
        ),
      ],
    );
  }
}

class _BookCard extends StatelessWidget {
  final Book book;
  final VoidCallback onTap;

  const _BookCard({required this.book, required this.onTap});

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        width: 110,
        margin: const EdgeInsets.only(right: 16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Container(
              height: 160,
              decoration: BoxDecoration(
                color: book.colorStart,
                borderRadius: BorderRadius.circular(8),
              ),
              child: Center(child: Text(book.iconEmoji, style: const TextStyle(fontSize: 32))),
            ),
            const SizedBox(height: 8),
            Text(
              book.title,
              maxLines: 1,
              overflow: TextOverflow.ellipsis,
              style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 13),
            ),
            Text(
              book.author,
              maxLines: 1,
              style: const TextStyle(color: Colors.grey, fontSize: 11),
            ),
          ],
        ),
      ),
    );
  }
}
