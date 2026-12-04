import 'package:flutter/material.dart';

class Book {
  final String id;
  final String title;
  final String author;
  final String coverUrl;
  final double rating;
  final String reviewsCount;
  final String views;
  final List<String> tags;
  final String synopsis;
  final String genre;
  final Color colorStart;
  final Color colorEnd;
  final String iconEmoji;
  final int chapterCount;

  Book({
    required this.id,
    required this.title,
    required this.author,
    this.coverUrl = "",
    this.rating = 4.9,
    this.reviewsCount = "2.4K",
    this.views = "120K",
    this.tags = const ["Klasik", "Edebiyat"],
    this.synopsis = "",
    this.genre = "Edebiyat",
    this.colorStart = const Color(0xFF6C63FF),
    this.colorEnd = const Color(0xFF4B43D6),
    this.iconEmoji = "📖",
    this.chapterCount = 5,
  });
}

class Chapter {
  final String id;
  final int number;
  final String title;
  final String content;
  final bool isLocked;

  Chapter({
    required this.id,
    required this.number,
    required this.title,
    required this.content,
    this.isLocked = false,
  });
}
