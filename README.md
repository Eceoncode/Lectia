<div align="center">

<img src="app/src/main/res/drawable/ic_launcher_foreground.png" alt="Lectia Logo" width="160">

<h1><b>LECTIA - DİJİTAL KİTAPLIK</b></h1>

</div>

<br>

<hr>

<br>

<h2><b>✨ HAKKINDA</b></h2>

<b>Lectia</b>, modern yazılım standartları ile geliştirilmiş, kullanıcı odaklı bir dijital kitaplık ve okuma takip platformudur. Uygulama, hem <b>iOS</b> hem de <b>Android</b> işletim sistemlerinde yüksek performansla çalışmak üzere <b>Flutter SDK</b> kullanılarak çapraz platform mimarisiyle tasarlanmıştır.

Okurların kişisel kütüphanelerini oluşturmalarına, okuma performanslarını istatistiksel verilerle izlemelerine ve metinden sese dönüşüm teknolojisiyle içerikleri sesli olarak dinleyebilmelerine olanak tanır. Tip güvenli veri yönetimi ve akıcı kullanıcı arayüzü bileşenleri kullanılarak optimize edilmiş bir okuma ekosistemi sunar.

<br>

<hr>

<br>

<h2><b>📊 VERİ YÖNETİMİ VE TEKNİK ALTYAPI</b></h2>

| **BİLEŞEN** | **KULLANILAN YÖNTEM** | **TEKNİK DETAY** |
| :--- | :--- | :--- |
| 💾 **Veri Saklama** | In-Memory Caching | Veriler çalışma süresince `LectiaRepository` üzerinde singleton olarak tutulur. |
| 🌐 **Veri Kaynağı** | Mock Data / Static List | Kitap ve bölüm içerikleri uygulama içerisindeki optimize edilmiş statik modellerden sağlanır. |
| 🔄 **Senkronizasyon** | ChangeNotifier | Uygulama içi tüm veri değişiklikleri UI katmanına anlık olarak yansıtılır. |
| 🛡️ **Güvenlik** | Sandbox Isolation | Kullanıcı verileri işletim sistemi bazlı izole edilmiş alanlarda (Private Storage) saklanır. |

<br>

<hr>

<br>

<h2><b>🚀 ÖNE ÇIKAN ÖZELLİKLER</b></h2>

| **MODÜL** | **FONKSİYONEL ÖZELLİKLER** |
| :--- | :--- |
| 📚 **Kütüphane Yönetimi** | Kitap ekleme/çıkarma, kişisel raf oluşturma ve koleksiyon takibi. |
| 🧭 **İçerik Keşfi** | Türk ve Dünya Klasikleri kategorilerinde filtreleme ve akıllı içerik arama. |
| 📊 **Okuma İstatistikleri** | Günlük okuma süresi, toplam sayfa sayısı ve haftalık aktivite grafik paneli. |
| 🎧 **Sesli Dinleme** | `flutter_tts` motoru ile kitap içeriklerini doğal ses tonuyla dinleyebilme. |
| 🖥️ **Okuyucu Ayarları** | Dinamik yazı boyutu kontrolü ve Material 3 tabanlı karanlık mod desteği. |
| ⚙️ **Profil & Ayarlar** | Çoklu dil desteği (TR, EN, DE, FR), profil düzenleme ve bildirim yönetimi. |
| 🔐 **Kimlik Doğrulama** | Kayıt olma, giriş yapma ve misafir modu ile erişim kontrolü. |

<br>

<hr>

<br>

<h2><b>🛠️ TEKNOLOJİK BİLEŞENLER </b></h2>

*   📱 **Framework:** **Flutter SDK (v3.0.0+)** - Tek kod tabanlı multi-platform geliştirme.
*   🎯 **Yazılım Dili:** **Dart** - Tip güvenli, asenkron uygulama mantığı.
*   🐘 **Native Katman:** **Kotlin (v2.0.0+)** - Android platform yapılandırması ve sistem servisleri.
*   🎨 **Tasarım Sistemi:** **Material Design 3** - Dinamik renk paletleri ve modern UI bileşenleri.
*   🎧 **Ses Motoru:** **flutter_tts** - Metinden sese dönüştürme altyapısı.
*   🖼️ **Görsel Yönetimi:** **cached_network_image** - Akıllı önbellekleme ve optimize görsel yükleme.
*   🌍 **Yerelleştirme:** **intl** - Tarih, sayı ve dil biçimlendirme standartları.
*   ☕ **Temel SDK'lar:** **JDK 17** & **Android SDK (Target API 36)**.

<br>

<hr>

<br>

<h2><b>📂 PROJE YAPISI</b></h2>

```text
lib/
├── 📦 models/         # Veri yapıları ve POJO sınıfları (Book, Chapter, User)
├── 📂 repository/     # Veri erişim katmanı ve iş mantığı (LectiaRepository)
├── 🎨 screens/        # UI Ekranları (Library, Browse, Stats, Settings, Login)
├── 🧩 components/     # Tekrar kullanılabilir UI bileşenleri (Kartlar, Grafikler)
└── 🎭 theme/          # Material 3 Renk, Tipografi ve Tema yapılandırması (AppTheme)
```

<br>

<hr>

<br>

<h2><b>💻 GELİŞTİRME ORTAMI</b></h2>

| **ARAÇ** | **GEREKSİNİM** |
| :--- | :--- |
| **İşletim Sistemi** | macOS (Önerilen), Windows veya Linux |
| **IDE** | Android Studio (Ladybug+) veya VS Code |
| **Frameworks** | Flutter SDK v3.0.0+ / Dart SDK v3.0.0+ |
| **Java / SDK** | JDK 17 / Android API Level 24 - 36 |

<br>

<hr>

<br>

<h2><b>🏁 KURULUM VE ÇALIŞTIRMA</b></h2>

1.  **Depoyu Klonlayın:**
    ```bash
    git clone https://github.com/Eceoncode/lectia.git
    ```

2.  **Bağımlılıkları Yükleyin:**
    ```bash
    flutter pub get
    ```

3.  **Uygulamayı Çalıştırın:**
    ```bash
    flutter run
    ```

<br>

