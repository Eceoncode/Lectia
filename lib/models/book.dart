class Book {
  final String id;
  final String title;
  final String author;
  final String coverUrl;
  final double rating;
  final List<String> tags;
  final String synopsis;

  Book({
    required this.id,
    required this.title,
    required this.author,
    required this.coverUrl,
    this.rating = 0.0,
    this.tags = const [],
    this.synopsis = "",
  });
}
