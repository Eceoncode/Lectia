import 'package:flutter/material.dart';
import '../repository/lectia_repository.dart';

class SettingsTab extends StatefulWidget {
  final VoidCallback onLogout;

  const SettingsTab({super.key, required this.onLogout});

  @override
  State<SettingsTab> createState() => _SettingsTabState();
}

class _SettingsTabState extends State<SettingsTab> {
  final repo = LectiaRepository();

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text("Ayarlar", style: TextStyle(fontWeight: FontWeight.bold, fontSize: 28, fontFamily: 'Georgia')),
      ),
      body: ListView(
        padding: const EdgeInsets.all(20),
        children: [
          // Profile Header
          Container(
            padding: const EdgeInsets.all(20),
            decoration: BoxDecoration(
              color: const Color(0xFF1E1E20),
              borderRadius: BorderRadius.circular(24),
            ),
            child: Row(
              children: [
                Stack(
                  children: [
                    CircleAvatar(
                      radius: 32,
                      backgroundColor: const Color(0xFF6C63FF).withOpacity(0.1),
                      child: const Icon(Icons.person, color: Color(0xFF6C63FF), size: 32),
                    ),
                    Positioned(
                      bottom: 0,
                      right: 0,
                      child: Container(
                        padding: const EdgeInsets.all(4),
                        decoration: const BoxDecoration(color: Color(0xFF6C63FF), shape: BoxShape.circle),
                        child: const Icon(Icons.camera_alt, size: 12, color: Colors.white),
                      ),
                    ),
                  ],
                ),
                const SizedBox(width: 16),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(repo.userName, style: const TextStyle(fontWeight: FontWeight.bold, fontSize: 18)),
                      Text(repo.userEmail, style: const TextStyle(color: Colors.grey, fontSize: 12)),
                    ],
                  ),
                ),
                IconButton(
                  icon: const Icon(Icons.edit, color: Color(0xFF6C63FF), size: 20),
                  onPressed: () {},
                ),
              ],
            ),
          ),
          const SizedBox(height: 32),
          
          _sectionHeader("HESAP"),
          _settingItem(Icons.favorite_rounded, "Favoriler"),
          _settingItem(Icons.rate_review_rounded, "Değerlendirmeler"),
          _settingItem(
            Icons.notifications_rounded, 
            "Bildirimler", 
            trailing: Switch(
              value: true, 
              onChanged: (v) {},
              activeColor: const Color(0xFF6C63FF),
            ),
          ),
          
          const SizedBox(height: 24),
          _sectionHeader("UYGULAMA"),
          _settingItem(Icons.menu_book_rounded, "Okuma Ayarları"),
          _settingItem(Icons.volume_up_rounded, "Ses Ayarları"),
          _settingItem(Icons.language_rounded, "Dil", value: repo.currentLanguage),
          
          const SizedBox(height: 24),
          _sectionHeader("DESTEK"),
          _settingItem(Icons.help_rounded, "Yardım Merkezi"),
          _settingItem(Icons.privacy_tip_rounded, "Gizlilik Politikası"),
          _settingItem(Icons.info_rounded, "Hakkında"),
          
          const SizedBox(height: 32),
          TextButton.icon(
            onPressed: widget.onLogout,
            icon: const Icon(Icons.logout_rounded, color: Colors.redAccent),
            label: const Text("Oturumu Kapat", style: TextStyle(color: Colors.redAccent, fontWeight: FontWeight.bold)),
          ),
          const SizedBox(height: 40),
        ],
      ),
    );
  }

  Widget _sectionHeader(String title) {
    return Padding(
      padding: const EdgeInsets.only(bottom: 12, left: 4),
      child: Text(
        title,
        style: const TextStyle(color: Colors.grey, fontSize: 12, fontWeight: FontWeight.bold, letterSpacing: 1.2),
      ),
    );
  }

  Widget _settingItem(IconData icon, String title, {Widget? trailing, String? value}) {
    return ListTile(
      contentPadding: const EdgeInsets.symmetric(horizontal: 4),
      leading: Icon(icon, color: Colors.grey, size: 22),
      title: Text(title, style: const TextStyle(fontSize: 16)),
      trailing: trailing ?? Row(
        mainAxisSize: MainAxisSize.min,
        children: [
          if (value != null) Text(value, style: const TextStyle(color: Colors.grey, fontSize: 14)),
          const SizedBox(width: 8),
          const Icon(Icons.chevron_right_rounded, color: Colors.white24),
        ],
      ),
      onTap: () {},
    );
  }
}
