import 'package:flutter/material.dart';
import 'package:flutter_tts/flutter_tts.dart';
import '../models/models.dart';
import '../repository/lectia_repository.dart';

class ChapterReaderScreen extends StatefulWidget {
  final Book book;
  final int chapterNumber;
  final VoidCallback? onBack;

  const ChapterReaderScreen({
    super.key, 
    required this.book,
    this.chapterNumber = 1,
    this.onBack,
  });

  @override
  State<ChapterReaderScreen> createState() => _ChapterReaderScreenState();
}

class _ChapterReaderScreenState extends State<ChapterReaderScreen> {
  final FlutterTts flutterTts = FlutterTts();
  final repo = LectiaRepository();
  bool isHUDVisible = false;
  bool isListening = false;
  double fontSize = 18.0;
  bool isDarkTheme = true;

  // Örnek içerik (Kotlin'deki generateNovelStyleContent mantığı)
  final String content = "Bu bir örnek bölümdür.\n\n"
      "Lectia okuyucu deneyimi burada başlar. Flutter ve Dart ile geliştirilen bu motor, "
      "yüksek performanslı kaydırma ve kişiselleştirilebilir ayarlar sunar.\n\n"
      "Karanlık mod ve TTS (Seslendirme) desteği ile okuma keyfini artırın.";

  @override
  void dispose() {
    flutterTts.stop();
    super.dispose();
  }

  Future<void> _speak() async {
    if (isListening) {
      await flutterTts.stop();
      setState(() => isListening = false);
    } else {
      setState(() => isListening = true);
      await flutterTts.setLanguage("tr-TR");
      await flutterTts.setPitch(1.0);
      await flutterTts.speak(content);
      flutterTts.setCompletionHandler(() {
        setState(() => isListening = false);
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: isDarkTheme ? const Color(0xFF121212) : Colors.white,
      body: Stack(
        children: [
          // Reading Area
          GestureDetector(
            onTap: () => setState(() => isHUDVisible = !isHUDVisible),
            child: ListView(
              padding: const EdgeInsets.fromLTRB(24, 80, 24, 100),
              children: [
                Text(
                  "Bölüm ${widget.chapterNumber}",
                  style: TextStyle(
                    color: isDarkTheme ? Colors.grey : Colors.black54,
                    fontSize: 12,
                    fontWeight: FontWeight.bold,
                    letterSpacing: 2,
                  ),
                  textAlign: TextAlign.center,
                ),
                const SizedBox(height: 16),
                Text(
                  "Başlangıç",
                  style: TextStyle(
                    color: isDarkTheme ? Colors.white : Colors.black,
                    fontSize: fontSize + 8,
                    fontWeight: FontWeight.bold,
                  ),
                  textAlign: TextAlign.center,
                ),
                const SizedBox(height: 32),
                Text(
                  content,
                  style: TextStyle(
                    color: isDarkTheme ? const Color(0xFFE2E8F0) : Colors.black87,
                    fontSize: fontSize,
                    height: 1.8,
                  ),
                ),
              ],
            ),
          ),

          // Top HUD
          AnimatedPositioned(
            duration: const Duration(milliseconds: 300),
            top: isHUDVisible ? 0 : -100,
            left: 0,
            right: 0,
            child: Container(
              height: 100,
              color: const Color(0xFF1E1E20).withOpacity(0.9),
              padding: const EdgeInsets.only(top: 40),
              child: Row(
                children: [
                  IconButton(
                    icon: const Icon(Icons.arrow_back),
                    onPressed: widget.onBack ?? () => Navigator.pop(context),
                  ),
                  Text(widget.book.title, style: const TextStyle(fontWeight: FontWeight.bold)),
                ],
              ),
            ),
          ),

          // Bottom HUD
          AnimatedPositioned(
            duration: const Duration(milliseconds: 300),
            bottom: isHUDVisible ? 0 : -120,
            left: 0,
            right: 0,
            child: Container(
              padding: const EdgeInsets.all(20),
              decoration: BoxDecoration(
                color: const Color(0xFF1E1E20),
                borderRadius: const BorderRadius.vertical(top: Radius.circular(24)),
                boxShadow: [BoxShadow(color: Colors.black.withOpacity(0.5), blurRadius: 10)],
              ),
              child: Column(
                mainAxisSize: MainAxisSize.min,
                children: [
                  Row(
                    mainAxisAlignment: MainAxisAlignment.spaceAround,
                    children: [
                      IconButton(
                        icon: const Icon(Icons.text_fields),
                        onPressed: () {
                          setState(() {
                            fontSize = (fontSize == 18) ? 22 : 18;
                          });
                        },
                      ),
                      Row(
                        children: [
                          const Text("Koyu"),
                          Switch(
                            value: isDarkTheme,
                            onChanged: (v) => setState(() => isDarkTheme = v),
                            activeColor: const Color(0xFF6C63FF),
                          ),
                        ],
                      ),
                      IconButton(
                        icon: Icon(isListening ? Icons.volume_up : Icons.headset),
                        onPressed: _speak,
                        color: isListening ? const Color(0xFF6C63FF) : null,
                      ),
                    ],
                  ),
                ],
              ),
            ),
          ),
        ],
      ),
    );
  }
}
