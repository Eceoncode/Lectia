<div align="center">

<img src="app/src/main/res/drawable/ic_launcher_foreground.png" alt="Lectia Logo" width="200" height="200">

<h1><b>LECTIA - Dijital Kitaplık</b></h1>

[![Flutter](https://img.shields.io/badge/Framework-Flutter-02569B?style=for-the-badge&logo=flutter&logoColor=white)](https://flutter.dev/)
[![Dart](https://img.shields.io/badge/Language-Dart-0175C2?style=for-the-badge&logo=dart&logoColor=white)](https://dart.dev/)
[![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://www.android.com/)
[![iOS](https://img.shields.io/badge/Platform-iOS-000000?style=for-the-badge&logo=apple&logoColor=white)](https://www.apple.com/ios/)
[![Material 3](https://img.shields.io/badge/Design-Material_3-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white)](https://m3.material.io/)

</div>

<div align="center">
  <a href="#-hakkinda"> Hakkında</a> &nbsp;
  <a href="#-veri-yonetimi-ve-teknik-altyapi"> Veri Yönetimi ve Altyapı</a> &nbsp;
  <a href="#-öne-çıkan-özellikler"> Temel Özellikler</a> &nbsp;
  <a href="#-teknolojik-bileşenler"> Kullanılan Teknolojiler</a> &nbsp;
  <a href="#-proje-yapisi"> Proje Yapısı</a> &nbsp;
  <a href="#-kurulum-ve-çalıştırma"> Kurulum ve Çalıştırma</a> &nbsp;
  <a href="#-lisans"> Lisans</a>
</div>
<hr>

<h3><b>✨ HAKKINDA</b></h3>

<b>Lectia</b>, modern yazılım standartları ile geliştirilmiş, kullanıcı odaklı bir dijital kitaplık ve okuma platformudur. Uygulama, hem <b>iOS</b> hem de <b>Android</b> işletim sistemlerinde yüksek performansla çalışmak üzere <b>Flutter SDK</b> kullanılarak çapraz platform mimarisiyle geliştirilmiştir.

Uygulamanın temel amacı, kullanıcılara klasik edebiyat eserlerinden popüler türlere kadar uzanan geniş bir arşivi dijital ortamda en yüksek konforla sunmaktır. Okuma alışkanlıklarını istatistiksel verilerle takip eden, metinden sese dönüşüm (TTS) teknolojisi ile kitapları seslendirebilen ve her okurun görsel tercihlerine göre tamamen kişiselleştirilebilen modüler bir yapıya sahiptir.

<hr>

<h3><b>📊 VERİ YÖNETİMİ VE TEKNİK ALTYAPI</b></h3>

| <small>**BİLEŞEN**</small>         | <small>**KULLANILAN YÖNTEM**</small> | <small>**AÇIKLAMA**</small> |
|:-----------------------------------| :--- | :--- |
| <small> **Veri Tabanı**</small>    | <small>**In-Memory Caching**</small> | <small>Veriler uygulama çalışma süresince bellekte (`LectiaRepository`) tutulur.</small> |
| <small> **API / Servis**</small>   | <small>**Mock Data / Statik Veri**</small> | <small>Kitap ve bölüm içerikleri uygulama içerisindeki optimize edilmiş statik listelerden sağlanır.</small> |
| <small> **Senkronizasyon**</small> | <small>**ChangeNotifier**</small> | <small>Uygulama içi (Favorilere ekleme, profil güncelleme vb.) tüm değişiklikler anlık olarak UI katmanına yansıtılır.</small> |
| <small> **Güvenlik**</small>     | <small>**Sandbox Isolation**</small> | <small>Kullanıcı verileri işletim sistemi seviyesinde (iOS Sandbox / Android UID) izole edilerek güvenli bir alanda saklanır.</small> |


<hr>

<h3><b>🚀 TEMEL ÖZELLİKLER</b></h3>

| **MODÜL** | **FONKSİYONEL DETAYLAR** |
| :--- | :--- |
| 📚 **Kütüphane Yönetimi** | Kişisel raf yönetimi, kitap ekleme/çıkarma ve dinamik liste güncellemeleri. |
| 🧭 **İçerik Keşfi** | Türk ve Dünya Klasikleri kategorilerinde filtreleme ve akıllı içerik arama. |
| 📊 **Okuma İstatistikleri** | Günlük okuma süresi, sayfa sayısı ve haftalık aktivite grafik paneli. |
| 🎧 **Sesli Kitap (TTS)** | Entegre ses motoru ile kitap içeriklerini sesli olarak dinleyebilme. |
| 📖 **Kitap Profili** | Eser özetleri, yazar bilgileri ve anlık "Şimdi Oku" entegrasyonu. |
| 🖥️ **Okuyucu Motoru** | Dinamik yazı boyutu kontrolü ve Material 3 tabanlı karanlık mod desteği. |
| ⚙️ **Ayarlar & Profil** | Çoklu dil desteği, kullanıcı profil yönetimi ve tema tercihleri. |

<hr>

<h3><b>🛠️ TEKNOLOJİK BİLEŞENLER</b></h3>

### <b>1. Yazılım Dilleri ve Framework</b>
*   <small>**Framework:** **Flutter SDK (v3.0.0+)** - iOS ve Android için tek kod tabanlı geliştirme altyapısı.</small>
*   <small>**Dil:** **Dart** - Tip güvenli asenkron uygulama mimarisi.</small>
*   <small>**Native Katman:** **Kotlin** - Android platform yapılandırmaları.</small>

### <b>2. Kullanılan Kütüphaneler (Dependencies)</b>
*   <small>**flutter_tts:** Kitapların seslendirilmesi için metinden sese dönüşüm motoru.</small>
*   <small>**cached_network_image:** Uzak sunucudaki görsellerin akıllı önbellekleme ile yüklenmesi.</small>
*   <small>**fl_chart:** Okuma istatistiklerinin görselleştirilmesi için kullanılan dinamik grafik motoru.</small>
*   <small>**google_fonts:** Modern ve temiz tipografi desteği sağlayan yazı tipi kütüphanesi.</small>
*   <small>**intl:** Çoklu dil desteği, tarih ve sayı biçimlendirme standartları.</small>


<hr>

<h3><b>📂 PROJE YAPISI</b></h3>

```text
lib/
├── 📦 models/         # Veri yapıları (Book, Chapter, User)
├── 📂 repository/     # Merkezi veri erişim ve iş mantığı (LectiaRepository)
├── 🎨 screens/        # UI Ekranları (Library, Browse, Stats, Settings, Login)
├── 🧩 components/     # Tekrar kullanılabilir UI bileşenleri (Kartlar, Grafikler)
└── 🎭 theme/          # Material 3 Renk, Tipografi ve Tema tanımları
```

<hr>

<h3><b>🏁 KURULUM VE ÇALIŞTIRMA</b></h3>

### <b> Gereksinimler: </b>
*   Sisteminizde **Flutter SDK** yüklü olmalıdır.
*   **Android Studio** veya **Visual Studio Code** (Flutter eklentisi ile).
*   Bağlı bir mobil cihaz veya aktif bir emülatör.

### <b>️ Adımlar: </b>
1.  **Depoyu Klonlayın:**
    ```bash
    git clone https://github.com/Eceoncode/Lectia.git
    ```
2.  **Bağımlılıkları Yükleyin:**
    ```bash
    flutter pub get
    ```
3.  **Uygulamayı Çalıştırın:**
    ```bash
    flutter run
    ```
    
<h3><b>📄 LİSANS </b></h3>

Bu proje açık kaynaklıdır ve MIT Lisansı kapsamında sunulmaktadır.

<hr>

<div align="center">
<small>© 2026 Lectia - Dijital Kitaplık </small>

</div>