<div align="center">
 <img src="app/src/main/res/drawable/ic_launcher_foreground.png" alt="Lectia Logo" width="130">

 <h1><b>LECTIA - DİJİTAL KİTAPLIK</b></h1>

 <p>
 <img src="https://img.shields.io/badge/FRAMEWORK-FLUTTER-02569B?style=for-the-badge&logo=flutter&logoColor=white" alt="Flutter">
 <img src="https://img.shields.io/badge/LANGUAGE-DART-0175C2?style=for-the-badge&logo=dart&logoColor=white" alt="Dart">
 <img src="https://img.shields.io/badge/LANGUAGE-KOTLIN-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin">
 <img src="https://img.shields.io/badge/UI-JETPACK_COMPOSE-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
 <img src="https://img.shields.io/badge/DESIGN-MATERIAL_3-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material 3">
 </p>
</div>

✨ HAKKINDA

Lectia, modern yazılım standartları ile geliştirilmiş, kullanıcı odaklı bir dijital kitaplık ve okuma platformudur. Uygulama, hem iOS hem de Android işletim sistemlerinde yüksek performansla çalışmak üzere Flutter SDK kullanılarak çapraz platform mimarisiyle geliştirilmiştir.

Uygulamanın temel amacı, kullanıcılara klasik edebiyat eserlerinden popüler türlere kadar uzanan geniş bir arşivi dijital ortamda en yüksek konforla sunmaktır. Okuma alışkanlıklarını istatistiksel verilerle takip eden, metinden sese dönüşüm (TTS) teknolojisi ile kitapları seslendirebilen ve her okurun görsel tercihlerine göre tamamen kişiselleştirilebilen modüler bir yapıya sahiptir.

📊 VERİ YÖNETİMİ VE TEKNİK ALTYAPI
BİLEŞEN	KULLANILAN YÖNTEM	AÇIKLAMA
💾 Veri Saklama	In-Memory Caching	Veriler uygulama çalışma süresince bellekte (LectiaRepository) tutulur.
🌐 API / Servis	Mock Data / Statik Veri	Kitap ve bölüm içerikleri uygulama içerisindeki optimize edilmiş statik listelerden sağlanır.
🔄 Senkronizasyon	ChangeNotifier	Uygulama içi tüm veri değişiklikleri UI katmanına anlık olarak yansıtılır.
🛡️ Güvenlik	Sandbox Isolation	Kullanıcı verileri işletim sistemi bazlı izole edilmiş alanlarda saklanır.
🚀 ÖNE ÇIKAN ÖZELLİKLER
MODÜL	FONKSİYONEL DETAYLAR
📚 Kütüphane Yönetimi	Kişisel raf yönetimi, kitap ekleme/çıkarma ve dinamik liste güncellemeleri.
🧭 İçerik Keşfi	Türk ve Dünya Klasikleri kategorilerinde filtreleme ve akıllı içerik arama.
📊 Okuma İstatistikleri	Günlük okuma süresi, sayfa sayısı ve haftalık aktivite grafik paneli.
🎧 Sesli Kitap (TTS)	Entegre ses motoru ile kitap içeriklerini sesli olarak dinleyebilme.
📖 Kitap Profili	Eser özetleri, yazar bilgileri ve anlık "Şimdi Oku" entegrasyonu.
🖥️ Okuyucu Motoru	Dinamik yazı boyutu kontrolü ve Material 3 tabanlı karanlık mod desteği.
⚙️ Ayarlar & Profil	Çoklu dil desteği, kullanıcı profil yönetimi ve tema tercihleri.
🛠️ TEKNOLOJİK BİLEŞENLER
1. Yazılım Dilleri ve Framework
   Framework: Flutter SDK (v3.0.0+) – iOS ve Android için tek kod tabanlı geliştirme altyapısı.
   Dil: Dart – Tip güvenli asenkron uygulama mimarisi.
   Native Katman: Kotlin – Android platform yapılandırmaları.
2. Kullanılan Kütüphaneler (Dependencies)
   flutter_tts: Kitapların seslendirilmesi için metinden sese dönüşüm motoru.
   cached_network_image: Görsellerin akıllı önbellekleme ile yüklenmesi.
   fl_chart: Okuma istatistiklerinin görselleştirilmesi için dinamik grafik motoru.
   google_fonts: Modern ve temiz tipografi desteği.
   intl: Çoklu dil desteği, tarih ve sayı biçimlendirme standartları.
   📂 PROJE YAPISI
   text
   lib/
   ├── 📦 models/         # Veri yapıları (Book, Chapter, User)
   ├── 📂 repository/     # Merkezi veri erişim ve iş mantığı (LectiaRepository)
   ├── 🎨 screens/        # UI Ekranları (Library, Browse, Stats, Settings, Login)
   ├── 🧩 components/     # Tekrar kullanılabilir UI bileşenleri (Kartlar, Grafikler)
   └── 🎭 theme/          # Material 3 Renk, Tipografi ve Tema tanımları
   🏁 KURULUM VE ÇALIŞTIRMA
   💻 Gereksinimler
   Sisteminizde Flutter SDK yüklü olmalıdır.
   Android Studio veya Visual Studio Code (Flutter eklentisi ile).
   Bağlı bir mobil cihaz veya aktif bir emülatör.
   🛠️ Kurulum Adımları

1. Depoyu Klonlayın:

bash
git clone https://github.com/Eceoncode/Lectia.git


2. Bağımlılıkları Yükleyin:

bash
flutter pub get


3. Uygulamayı Çalıştırın:

bash
flutter run