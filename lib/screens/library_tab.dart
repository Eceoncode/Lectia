import 'package:flutter/material.dart';
import '../repository/lectia_repository.dart';
import '../models/models.dart';

class LibraryTab extends StatefulWidget {
  final Function(Book) onBookClick;

  const LibraryTab({super.key, required this.onBookClick});

  @override
  State<LibraryTab> createState() => _LibraryTabState();
}

class _LibraryTabState extends State<LibraryTab> {
  final repo = LectiaRepository();
  bool isSearching = false;
  final TextEditingController _searchController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    List<Book> filteredBooks = repo.myLibrary.where((book) {
      return book.title.toLowerCase().contains(_searchController.text.toLowerCase()) ||
             book.author.toLowerCase().contains(_searchController.text.toLowerCase());
    }).toList();

    return Scaffold(
      appBar: AppBar(
        title: isSearching 
          ? TextField(
              controller: _searchController,
              autofocus: true,
              decoration: const InputDecoration(
                hintText: "Kitap ara...",
                border: InputBorder.none,
              ),
              onChanged: (value) => setState(() {}),
            )
          : const Text("Kütüphane", style: TextStyle(fontWeight: FontWeight.bold, fontSize: 24)),
        actions: [
          IconButton(
            icon: Icon(isSearching ? Icons.close : Icons.search),
            onPressed: () {
              setState(() {
                isSearching = !isSearching;
                if (!isSearching) _searchController.clear();
              });
            },
          ),
        ],
      ),
      body: Column(
        children: [
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: 16),
            child: Row(
              children: [
                ActionChip(
                  label: const Text("Tümü"),
                  backgroundColor: const Color(0xFF6C63FF),
                  onPressed: () {},
                ),
                const SizedBox(width: 12),
                IconButton(
                  icon: const Icon(Icons.add_circle_outline, color: Colors.grey),
                  onPressed: () {
                    // Ekleme modalı açılabilir
                  },
                )
              ],
            ),
          ),
          Expanded(
            child: repo.myLibrary.isEmpty 
              ? const Center(child: Text("Henüz kitap eklenmemiş", style: TextStyle(color: Colors.grey)))
              : ListView.builder(
                  padding: const EdgeInsets.all(16),
                  itemCount: filteredBooks.length,
                  itemBuilder: (context, index) {
                    final book = filteredBooks[index];
                    return _LibraryBookItem(
                      book: book,
                      onTap: () => widget.onBookClick(book),
                      onRemove: () {
                        setState(() {
                          repo.removeBook(book.id);
                        });
                      },
                    );
                  },
                ),
          ),
        ],
      ),
    );
  }
}

class _LibraryBookItem extends StatelessWidget {
  final Book book;
  final VoidCallback onTap;
  final VoidCallback onRemove;

  const _LibraryBookItem({required this.book, required this.onTap, required this.onRemove});

  @override
  Widget build(BuildContext context) {
    return Container(
      margin: const EdgeInsets.only(bottom: 16),
      decoration: BoxDecoration(
        color: const Color(0xFF1E1E20),
        borderRadius: BorderRadius.circular(16),
      ),
      child: ListTile(
        onTap: onTap,
        contentPadding: const EdgeInsets.all(12),
        leading: Container(
          width: 60,
          height: 90,
          decoration: BoxDecoration(
            color: book.colorStart,
            borderRadius: BorderRadius.circular(8),
          ),
          child: Center(child: Text(book.iconEmoji, style: const TextStyle(fontSize: 24))),
        ),
        title: Text(book.title, style: const TextStyle(fontWeight: FontWeight.bold)),
        subtitle: Text(book.author, style: const TextStyle(color: Colors.grey, fontSize: 12)),
        trailing: IconButton(
          icon: const Icon(Icons.close, color: Colors.white24, size: 20),
          onPressed: onRemove,
        ),
      ),
    );
  }
}
