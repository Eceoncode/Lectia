import 'package:flutter/material.dart';
import '../models/models.dart';
import '../repository/lectia_repository.dart';

class BookProfileScreen extends StatefulWidget {
  final Book book;
  final VoidCallback? onBack;
  final Function(Book, int)? onReadNow;

  const BookProfileScreen({
    super.key, 
    required this.book,
    this.onBack,
    this.onReadNow,
  });

  @override
  State<BookProfileScreen> createState() => _BookProfileScreenState();
}

class _BookProfileScreenState extends State<BookProfileScreen> {
  final repo = LectiaRepository();
  late bool inLibrary;

  @override
  void initState() {
    super.initState();
    inLibrary = repo.myLibrary.any((b) => b.id == widget.book.id);
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Stack(
        children: [
          // Background Gradient
          Container(
            decoration: BoxDecoration(
              gradient: LinearGradient(
                begin: Alignment.topCenter,
                end: Alignment.bottomCenter,
                colors: [
                  widget.book.colorStart.withOpacity(0.8),
                  const Color(0xFF0F0F10),
                ],
              ),
            ),
          ),
          SingleChildScrollView(
            child: Column(
              children: [
                const SizedBox(height: 100),
                // Cover Image
                Center(
                  child: Container(
                    width: 160,
                    height: 240,
                    decoration: BoxDecoration(
                      color: widget.book.colorStart,
                      borderRadius: BorderRadius.circular(12),
                      boxShadow: [
                        BoxShadow(
                          color: Colors.black.withOpacity(0.5),
                          blurRadius: 30,
                          offset: const Offset(0, 10),
                        ),
                      ],
                    ),
                    child: Center(
                      child: Text(widget.book.iconEmoji, style: const TextStyle(fontSize: 64)),
                    ),
                  ),
                ),
                const SizedBox(height: 32),
                Text(
                  widget.book.title,
                  style: const TextStyle(fontSize: 30, fontWeight: FontWeight.bold, fontFamily: 'Georgia'),
                  textAlign: TextAlign.center,
                ),
                const SizedBox(height: 8),
                Text(widget.book.author, style: const TextStyle(color: Colors.grey, fontSize: 18)),
                const SizedBox(height: 40),
                // Stats Row
                Row(
                  mainAxisAlignment: MainAxisAlignment.spaceEvenly,
                  children: [
                    _buildStat("Puan", widget.book.rating.toString()),
                    _buildStat("İnceleme", widget.book.reviewsCount),
                    _buildStat("Okunma", widget.book.views),
                  ],
                ),
                const SizedBox(height: 40),
                // Action Buttons
                Padding(
                  padding: const EdgeInsets.symmetric(horizontal: 24),
                  child: Row(
                    children: [
                      Expanded(
                        child: ElevatedButton(
                          onPressed: () {
                            if (widget.onReadNow != null) {
                              widget.onReadNow!(widget.book, 1);
                            }
                          },
                          style: ElevatedButton.styleFrom(
                            backgroundColor: const Color(0xFF6C63FF),
                            padding: const EdgeInsets.all(16),
                            shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                          ),
                          child: const Text("Şimdi Oku", style: TextStyle(fontWeight: FontWeight.bold)),
                        ),
                      ),
                      const SizedBox(width: 12),
                      Expanded(
                        child: OutlinedButton(
                          onPressed: () {
                            setState(() {
                              if (inLibrary) {
                                repo.removeBook(widget.book.id);
                              } else {
                                repo.addBook(widget.book);
                              }
                              inLibrary = !inLibrary;
                            });
                          },
                          style: OutlinedButton.styleFrom(
                            padding: const EdgeInsets.all(16),
                            side: const BorderSide(color: Color(0xFF6C63FF)),
                            shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                          ),
                          child: Text(
                            inLibrary ? "Kütüphanede" : "Kütüphaneye Ekle",
                            style: const TextStyle(color: Color(0xFF6C63FF), fontWeight: FontWeight.bold),
                          ),
                        ),
                      ),
                    ],
                  ),
                ),
                const SizedBox(height: 40),
                // Synopsis Section
                Padding(
                  padding: const EdgeInsets.all(24),
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      const Text("Özet", style: TextStyle(fontSize: 20, fontWeight: FontWeight.bold)),
                      const SizedBox(height: 14),
                      Text(
                        widget.book.synopsis,
                        style: const TextStyle(color: Colors.grey, height: 1.6),
                      ),
                    ],
                  ),
                ),
              ],
            ),
          ),
          SafeArea(
            child: IconButton(
              icon: const Icon(Icons.arrow_back),
              onPressed: widget.onBack ?? () => Navigator.pop(context),
            ),
          ),
        ],
      ),
    );
  }

  Widget _buildStat(String label, String value) {
    return Column(
      children: [
        Text(value, style: const TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
        Text(label, style: const TextStyle(color: Colors.grey, fontSize: 13)),
      ],
    );
  }
}
