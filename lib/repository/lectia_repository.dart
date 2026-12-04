import 'package:flutter/material.dart';
import '../models/models.dart';

class LectiaRepository extends ChangeNotifier {
  static final LectiaRepository _instance = LectiaRepository._internal();
  factory LectiaRepository() => _instance;
  LectiaRepository._internal();

  String currentLanguage = "Türkçe";
  bool isDarkMode = true;
  String userName = "Ece";
  String userEmail = "ece@example.com";
  
  int totalPagesRead = 85;
  int readingStreak = 4;
  Duration totalReadingTime = const Duration(hours: 2, minutes: 25);
  List<int> weeklyActivity = [40, 70, 30, 80, 50, 90, 20];

  final List<Book> allAvailableBooks = [
    Book(
      id: "tk_1",
      title: "Eylül",
      author: "Mehmet Rauf",
      tags: ["Psikolojik", "Aşk"],
      synopsis: "Türk edebiyatının ilk psikolojik romanı. Suat, Süreyya ve Necip arasındaki hüzünlü ve yasak bir aşkın ruhsal tahlillerle dolu hikayesi.",
      colorStart: const Color(0xFF6C63FF),
      colorEnd: const Color(0xFF4B43D6),
    ),
    Book(
      id: "tk_4",
      title: "Çalıkuşu",
      author: "Reşat Nuri Güntekin",
      tags: ["Aşk", "Anadolu"],
      synopsis: "İstanbullu köklü bir ailenin kızı olan Feride'nin, nişanlısı tarafından ihanete uğramasıyla Anadolu'nun mahrumiyet bölgelerine kaçışını ve bir kadın öğretmen olarak varoluş mücadelesini anlatır.",
    ),
    Book(
      id: "tk_9",
      title: "Kuyucaklı Yusuf",
      author: "Sabahattin Ali",
      tags: ["Toplumsal", "Aşk"],
      synopsis: "Kasaba hayatının riyakarlığına ve adaletsizliğine karşı duran, doğanın kucağından gelen Yusuf'un Muazzez'e olan saf sevdası ve trajik sonu.",
    ),
    Book(
      id: "tk_5",
      title: "Mai ve Siyah",
      author: "Halid Ziya Uşaklıgil",
      tags: ["Servet-i Fünun", "Hayal"],
      synopsis: "Ahmet Cemil'in mavi hayallerle başladığı edebiyat yolculuğunun, hayatın siyah gerçekleri karşısında nasıl hüsrana dönüştüğünü anlatan bir kuşak romanı.",
    ),
    Book(
      id: "tk_12",
      title: "Tutunamayanlar",
      author: "Oğuz Atay",
      tags: ["Modernizm", "Birey"],
      synopsis: "Modern şehir hayatı içinde kendine yer bulamayan, toplumun kurallarına 'tutunamayan' aydınların içsel dünyasına ironik ve sarsıcı bir bakış.",
    ),
    Book(
      id: "dk_4",
      title: "Suç ve Ceza",
      author: "Fyodor Dostoyevski",
      tags: ["Psikolojik", "Klasik"],
    ),
    Book(
      id: "dk_2",
      title: "Dönüşüm",
      author: "Franz Kafka",
      tags: ["Absürt", "Varoluşçuluk"],
    ),
    Book(
      id: "dk_1",
      title: "1984",
      author: "George Orwell",
      tags: ["Distopya", "Politik"],
    ),
  ];

  List<Book> myLibrary = [];

  void addBook(Book book) {
    if (!myLibrary.any((b) => b.id == book.id)) {
      myLibrary.add(book);
      notifyListeners();
    }
  }

  void removeBook(String id) {
    myLibrary.removeWhere((b) => b.id == id);
    notifyListeners();
  }

  void updateProfile(String name, String email) {
    userName = name;
    userEmail = email;
    notifyListeners();
  }
}
