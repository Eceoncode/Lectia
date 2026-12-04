import 'package:flutter/material.dart';
import '../repository/lectia_repository.dart';

class StatsTab extends StatelessWidget {
  const StatsTab({super.key});

  @override
  Widget build(BuildContext context) {
    final repo = LectiaRepository();

    return Scaffold(
      appBar: AppBar(
        title: const Text("İstatistik", style: TextStyle(fontWeight: FontWeight.bold, fontSize: 28, fontFamily: 'Georgia')),
      ),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(20),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            GridView.count(
              shrinkWrap: true,
              physics: const NeverScrollableScrollPhysics(),
              crossAxisCount: 2,
              crossAxisSpacing: 15,
              mainAxisSpacing: 15,
              childAspectRatio: 1.4,
              children: [
                _StatCard(Icons.access_time_rounded, "Okuma Süresi", "${repo.totalReadingTime.inHours}s ${repo.totalReadingTime.inMinutes % 60}d", Colors.purpleAccent),
                _StatCard(Icons.menu_book_rounded, "Sayfa", repo.totalPagesRead.toString(), Colors.redAccent),
                _StatCard(Icons.check_circle_outline_rounded, "Bitirilen", "5", Colors.greenAccent),
                _StatCard(Icons.whatshot_rounded, "Seri", "${repo.readingStreak} Gün", Colors.orangeAccent),
              ],
            ),
            const SizedBox(height: 32),
            const Text("Haftalık Aktivite", style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
            const SizedBox(height: 20),
            _ActivityChart(data: repo.weeklyActivity),
            const SizedBox(height: 32),
            const Text("Kütüphane Analizi", style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
            const SizedBox(height: 16),
            _AnalysisItem("📈", "Okuma Artışı", "Geçen haftaya göre okuma süreniz arttı.", "+%12"),
            _AnalysisItem("🎯", "Odaklanma", "Kesintisiz ortalama okuma süreniz.", "45 dk"),
          ],
        ),
      ),
    );
  }

  Widget _AnalysisItem(String emoji, String title, String desc, String trend) {
    return Container(
      margin: const EdgeInsets.only(bottom: 12),
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1E1E20),
        borderRadius: BorderRadius.circular(16),
      ),
      child: Row(
        children: [
          Text(emoji, style: const TextStyle(fontSize: 24)),
          const SizedBox(width: 16),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(title, style: const TextStyle(color: Colors.grey, fontSize: 12)),
                Text(desc, style: const TextStyle(fontWeight: FontWeight.w500)),
              ],
            ),
          ),
          Text(trend, style: const TextStyle(color: Color(0xFF6C63FF), fontWeight: FontWeight.bold)),
        ],
      ),
    );
  }
}

class _StatCard extends StatelessWidget {
  final IconData icon;
  final String title;
  final String value;
  final Color color;

  const _StatCard(this.icon, this.title, this.value, this.color);

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1E1E20),
        borderRadius: BorderRadius.circular(20),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Row(
            children: [
              Icon(icon, size: 16, color: color),
              const SizedBox(width: 8),
              Text(title, style: const TextStyle(color: Colors.grey, fontSize: 11)),
            ],
          ),
          const Spacer(),
          Text(value, style: const TextStyle(fontSize: 22, fontWeight: FontWeight.bold)),
        ],
      ),
    );
  }
}

class _ActivityChart extends StatelessWidget {
  final List<int> data;
  const _ActivityChart({required this.data});

  @override
  Widget build(BuildContext context) {
    final maxVal = data.reduce((a, b) => a > b ? a : b);
    final days = ["Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz"];

    return Container(
      height: 200,
      padding: const EdgeInsets.all(20),
      decoration: BoxDecoration(
        color: const Color(0xFF1E1E20),
        borderRadius: BorderRadius.circular(20),
      ),
      child: Row(
        mainAxisAlignment: MainAxisAlignment.spaceBetween,
        crossAxisAlignment: CrossAxisAlignment.end,
        children: List.generate(data.length, (i) {
          final barHeight = (data[i] / maxVal) * 120;
          return Column(
            mainAxisAlignment: MainAxisAlignment.end,
            children: [
              Container(
                width: 12,
                height: barHeight,
                decoration: BoxDecoration(
                  gradient: const LinearGradient(
                    begin: Alignment.topCenter,
                    end: Alignment.bottomCenter,
                    colors: [Color(0xFF6C63FF), Color(0x4D6C63FF)],
                  ),
                  borderRadius: BorderRadius.circular(6),
                ),
              ),
              const SizedBox(height: 8),
              Text(days[i], style: const TextStyle(fontSize: 10, color: Colors.grey)),
            ],
          );
        }),
      ),
    );
  }
}
