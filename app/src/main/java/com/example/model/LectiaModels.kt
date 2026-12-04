package com.example.model

import android.net.Uri
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import java.util.Calendar
import kotlin.random.Random

data class Book(
    val id: String,
    val title: String,
    val author: String,
    val coverUrl: String = "",
    val rating: Float = 0f,
    val reviewsCount: String = "0",
    val views: String = "0",
    val tags: List<String> = emptyList(),
    val synopsis: String = "",
    val genre: String = "",
    val colorStart: Color = Color(0xFF6C63FF),
    val colorEnd: Color = Color(0xFF4B43D6),
    val iconEmoji: String = "📖",
    val chapterCount: Int = 5
)

data class Chapter(
    val id: String,
    val number: Int,
    val title: String,
    val content: String,
    val paragraphs: List<String> = emptyList(),
    val coinPrice: Int = 0,
    val isLocked: Boolean = false,
    val createDate: String = "24 May 2024"
)

data class Wallet(
    val coins: Int,
    val coupons: Int,
    val points: Int
)

data class Review(
    val bookId: String,
    val bookTitle: String,
    val rating: Int,
    val comment: String
)

data class AppTheme(
    val primary: Color,
    val secondary: Color,
    val background: Color,
    val surface: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color
)

object LectiaRepository {
    var currentLanguage by mutableStateOf("Türkçe")

    fun getStrings(): AppStrings = when(currentLanguage) {
        "Türkçe" -> TurkishStrings
        "English" -> EnglishStrings
        "Deutsch" -> DeutschStrings
        "Français" -> FrenchStrings
        else -> EnglishStrings
    }

    var isDarkMode by mutableStateOf(true)
    var isReaderDarkMode by mutableStateOf(true)

    val darkTheme = AppTheme(
        primary = Color(0xFF6C63FF),
        secondary = Color(0xFFFF80AB),
        background = Color.Black,
        surface = Color(0xFF1A1A1C),
        textPrimary = Color.White,
        textSecondary = Color(0xFF9E9E9E),
        divider = Color(0xFF2C2C2E)
    )
    
    val currentTheme: AppTheme get() = darkTheme

    var userName by mutableStateOf("Ece")
    var userEmail by mutableStateOf("ece@example.com")
    var userWallet by mutableStateOf(Wallet(1000, 5, 20))
    var profileImageUri by mutableStateOf<Uri?>(null)
    var isNotificationsEnabled by mutableStateOf(true)

    var globalFontSize by mutableIntStateOf(18)
    var readingLineHeight by mutableStateOf(1.5f)

    var ttsRate by mutableStateOf(1.0f)
    var ttsPitch by mutableStateOf(1.0f)

    private const val RES_PATH = "res/drawable/"

    val allAvailableBooks = listOf(
        // Türk Klasikleri
        Book("tk_1", "Eylül", "Mehmet Rauf", coverUrl = "${RES_PATH}eylul", tags = listOf("Psikolojik", "Aşk"), synopsis = "Türk edebiyatının ilk psikolojik romanı. Suat, Süreyya ve Necip arasındaki hüzünlü ve yasak bir aşkın ruhsal tahlillerle dolu hikayesi."),
        Book("tk_4", "Çalıkuşu", "Reşat Nuri Güntekin", coverUrl = "${RES_PATH}calikusu", tags = listOf("Aşk", "Anadolu"), synopsis = "İstanbullu köklü bir ailenin kızı olan Feride'nin, nişanlısı tarafından ihanete uğramasıyla Anadolu'nun mahrumiyet bölgelerine kaçışını ve bir kadın öğretmen olarak varoluş mücadelesini anlatır."),
        Book("tk_9", "Kuyucaklı Yusuf", "Sabahattin Ali", coverUrl = "${RES_PATH}kuyucakl_yusuf", tags = listOf("Toplumsal", "Aşk"), synopsis = "Kasaba hayatının riyakarlığına ve adaletsizliğine karşı duran, doğanın kucağından gelen Yusuf'un Muazzez'e olan saf sevdası ve trajik sonu."),
        Book("tk_5", "Mai ve Siyah", "Halid Ziya Uşaklıgil", coverUrl = "${RES_PATH}mai_ve_siyah", tags = listOf("Servet-i Fünun", "Hayal"), synopsis = "Ahmet Cemil'in mavi hayallerle başladığı edebiyat yolculuğunun, hayatın siyah gerçekleri karşısında nasıl hüsrana dönüştüğünü anlatan bir kuşak romanı."),
        Book("tk_12", "Tutunamayanlar", "Oğuz Atay", coverUrl = "${RES_PATH}tutunamayanlar", tags = listOf("Modernizm", "Birey"), synopsis = "Modern şehir hayatı içinde kendine yer bulamayan, toplumun kurallarına 'tutunamayan' aydınların içsel dünyasına ironik ve sarsıcı bir bakış."),
        Book("tk_2", "Yaban", "Yakup Kadri Karaosmanoğlu", coverUrl = "${RES_PATH}yaban", tags = listOf("Milli Mücadele", "Köy"), synopsis = "Kurtuluş Savaşı döneminde kolunu kaybeden bir subayın, Anadolu köylüsüyle yaşadığı derin kopukluğu ve aydın-köylü çatışmasını ele alan çarpıcı bir eser."),
        Book("tk_14", "Dokuzuncu Hariciye Koğuşu", "Peyami Safa", coverUrl = "${RES_PATH}dokuzuncu_hariciye_kogusu", tags = listOf("Psikolojik", "Sağlık"), synopsis = "Bacağındaki kemik hastalığıyla boğuşan bir gencin, hastane koridorlarında duyduğu sızıyla kalbindeki aşk sızısı arasında geçen duygu yüklü yaşamı."),
        Book("tk_15", "Saatleri Ayarlama Enstitüsü", "Ahmet Hamdi Tanpınar", coverUrl = "${RES_PATH}saatleri_ayarlama_enstitusu", tags = listOf("Modernleşme", "İroni"), synopsis = "İki uygarlık arasında bocalayan toplumumuzun hatalı tutumlarını, sembolik bir kurum üzerinden ironik bir dille anlatan zamansız bir başyapıt."),
        Book("tk_3", "Ankara", "Yakup Kadri Karaosmanoğlu", coverUrl = "${RES_PATH}ankara", tags = listOf("Cumhuriyet", "Modernleşme"), synopsis = "Milli Mücadele'den Cumhuriyet'in kuruluşuna uzanan süreçte Ankara'nın değişimini ve toplumsal dönüşümü üç farklı dönem üzerinden inceler."),
        Book("tk_13", "Taaşşuk-ı Talat ve Fitnat", "Şemsettin Sami", coverUrl = "${RES_PATH}taassuki_talat_ve_fitnat", tags = listOf("İlk Roman", "Aşk"), synopsis = "Türk edebiyatının ilk romanı kabul edilen eser, baskıcı aile ve toplum düzeni içinde birbirini seven iki gencin hazin sonla biten hikayesini anlatır."),

        // Dünya Klasikleri
        Book("dk_4", "Suç ve Ceza", "Fyodor Dostoyevski", coverUrl = "${RES_PATH}suc_ve_ceza", tags = listOf("Psikolojik", "Klasik"), synopsis = "Raskolnikov'un 'üstün insan' olma teorisiyle işlediği cinayetin ardından yaşadığı derin vicdan azabı ve ruhsal arınma sürecini konu alan dev bir eser."),
        Book("dk_2", "Dönüşüm", "Franz Kafka", coverUrl = "${RES_PATH}donusum", tags = listOf("Absürt", "Varoluşçuluk"), synopsis = "Bir sabah uyandığında dev bir böceğe dönüşen Gregor Samsa'nın üzerinden, modern insanın yabancılaşmasını ve aile içi ilişkilerin acımasızlığını anlatan kült bir hikaye."),
        Book("dk_1", "1984", "George Orwell", coverUrl = "${RES_PATH}i1984", tags = listOf("Distopya", "Politik"), synopsis = "Bireyselliğin yok edildiği, zihinlerin kontrol altına alındığı ve 'Büyük Birader'in herkesi izlediği karanlık bir gelecek tasviri."),
        Book("dk_5", "Sefiller", "Victor Hugo", coverUrl = "${RES_PATH}sefiller", tags = listOf("Klasik", "Toplumsal"), synopsis = "Jean Valjean'ın bir somun ekmekle başlayan mahkumiyetinin ardından gelen adalet, merhamet ve yeniden doğuş mücadelesi."),
        Book("dk_6", "Vadideki Zambak", "Honoré de Balzac", coverUrl = "${RES_PATH}vadideki_zambak", tags = listOf("Klasik", "Romantik"), synopsis = "Henriette'e duyulan imkansız ve kutsal bir aşkın, fedakarlık ve hüzünle dolu duygusal derinliğini anlatan romantik bir klasik."),
        Book("dk_7", "Küçük Prens", "Antoine de Saint-Exupéry", coverUrl = "${RES_PATH}kucuk_prens", tags = listOf("Klasik", "Felsefi"), synopsis = "Bir çocuğun gözünden yetişkinlerin anlamsız dünyasına, dostluğa ve aşka getirilen naif ve derinlikli bir eleştiri."),
        Book("dk_8", "Hayvan Çiftliği", "George Orwell", coverUrl = "${RES_PATH}hayvan_ciftligi", tags = listOf("Distopya", "Politik"), synopsis = "Bir çiftlikteki hayvanların devrimi üzerinden diktatörlüğün, yozlaşmanın ve iktidar hırsının eleştirisini yapan fabl tarzında bir başyapıt."),
        Book("dk_9", "Madame Bovary", "Gustave Flaubert", coverUrl = "${RES_PATH}madame_bovary", tags = listOf("Klasik", "Realizm"), synopsis = "Romanlardaki ışıltılı hayatlara özenen Emma Bovary'nin, gerçek hayatın monotonluğundan kaçış çabalarının getirdiği trajik yıkım."),

        // Popüler
        Book("p_1", "Simyacı", "Paulo Coelho", coverUrl = "${RES_PATH}simyaci", tags = listOf("Felsefi", "Yolculuk"), synopsis = "Kendi 'Kişisel Menkıbesi'nin peşinden giden Endülüslü çoban Santiago'nun, Mısır Piramitlerine uzanan felsefi ve ruhsal arayış yolculuğu."),
        Book("p_2", "Yüzüklerin Efendisi", "J.R.R. Tolkien", coverUrl = "${RES_PATH}yuzuklerin_efendisi", tags = listOf("Fantastik", "Macera"), synopsis = "Orta Dünya'nın kaderini belirleyecek Tek Yüzük'ün yok edilmesi için yola çıkan bir grup kahramanın epik mücadelesi."),
        Book("p_3", "Sherlock Holmes", "Arthur Conan Doyle", coverUrl = "${RES_PATH}sherlock_holmes", tags = listOf("Polisiye", "Gizem"), synopsis = "Üstün gözlem yeteneği ve soğuk mantığıyla imkansız görülen vakaları çözen dahi dedektif Sherlock Holmes'un sürükleyici maceraları."),
        Book("p_4", "Harry Potter ve Felsefe Taşı", "J.K. Rowling", coverUrl = "${RES_PATH}harry_potter_ve_felsefe_tasi", tags = listOf("Fantastik", "Gençlik"), synopsis = "Sıradan bir hayatı olduğunu sanan Harry Potter'ın büyücü olduğunu öğrenmesiyle Hogwarts'taki ilk yılında yaşadığı sihir dolu başlangıç.")
    )

    val chaptersMap = allAvailableBooks.associate { book ->
        book.id to List(book.chapterCount) { chapterIdx ->
            val num = chapterIdx + 1
            val content = generateNovelStyleContent(book, num)
            Chapter(
                id = "${book.id}_$num",
                number = num,
                title = "Bölüm $num: ${getUniqueChapterTitle(book, num)}",
                content = content,
                paragraphs = content.split("\n\n"),
                isLocked = false,
                coinPrice = 0
            )
        }
    }

    private fun getUniqueChapterTitle(book: Book, num: Int): String = when(book.id) {
        "tk_1" -> when(num) {
            1 -> "Boğaziçi'nde Bir Sonbahar"
            2 -> "Yasak Duyguların Gölgesinde"
            3 -> "Sessiz İtiraflar"
            4 -> "Yangın ve Hakikat"
            5 -> "Kışın Soğuk Vedası"
            else -> "Bölüm $num"
        }
        "tk_4" -> when(num) {
            1 -> "İstanbullu Feride'nin Kaçışı"
            2 -> "Zeyniler Köyü'nün Işığı"
            3 -> "Mektuplar ve Geçmişin Külleri"
            4 -> "Bozkırda Direniş"
            5 -> "Kanatlarını Çırpan Kuşun Dönüşü"
            else -> "Bölüm $num"
        }
        "tk_9" -> when(num) {
            1 -> "Kuyucak'tan Gelen Yabancı"
            2 -> "Kasabanın Karanlık Yüzü"
            3 -> "Dağlara Sığınış"
            4 -> "İntikamın Soğuk Gecesi"
            5 -> "Sonsuz Ovalara Yolculuk"
            else -> "Bölüm $num"
        }
        "tk_5" -> when(num) {
            1 -> "Mavi Hayallerin Şairi"
            2 -> "Babıali'nin Siyah Gerçekleri"
            3 -> "Kırılan Ümitler, Sönen Yıldızlar"
            4 -> "Küller ve Elveda"
            5 -> "Karanlık Sulara Açılan Yelken"
            else -> "Bölüm $num"
        }
        "tk_12" -> when(num) {
            1 -> "Selim'in Ardından"
            2 -> "Tutunamayanlar Dünyası"
            3 -> "Olric ile Baş Başa"
            4 -> "Gerçeklikten Kopuş"
            5 -> "Rayların Üzerinde Kayboluş"
            else -> "Bölüm $num"
        }
        "tk_2" -> when(num) {
            1 -> "Porsuk Kıyısında Bir Yabancı"
            2 -> "Cehaletin Duvarları"
            3 -> "Karşılıksız Bir Bekleyiş"
            4 -> "İşgal ve Kaçış"
            5 -> "Bozkırın Hazin Sonu"
            else -> "Bölüm $num"
        }
        "tk_14" -> when(num) {
            1 -> "Beyaz Koridorların Sızısı"
            2 -> "Köşkteki Kıskançlık Ateşi"
            3 -> "Merhametin Ağır Yükü"
            4 -> "Ameliyat Masasında Hesaplaşma"
            5 -> "Acıyla Gelen Olgunluk"
            else -> "Bölüm $num"
        }
        "tk_15" -> when(num) {
            1 -> "Zamanın Tıkırtısında Geçmiş"
            2 -> "Enstitü ve Modern Hayaller"
            3 -> "Ahmet Zamanî Efendi'nin Mirası"
            4 -> "Çöken Bir Serap"
            5 -> "Durmuş Saatlerin Huzuru"
            else -> "Bölüm $num"
        }
        "tk_3" -> when(num) {
            1 -> "Milli Mücadele'nin Tozlu Ankara'sı"
            2 -> "Cumhuriyet'in İnşa Heyecanı"
            3 -> "Modernliğin Boşluğu"
            4 -> "Vitrinlerin Ardındaki Şehir"
            5 -> "Bozkır Rüzgarına Elveda"
            else -> "Bölüm $num"
        }
        "tk_13" -> when(num) {
            1 -> "Kafesteki Mahzun Kuş"
            2 -> "Tehlikeli Bir Oyun"
            3 -> "Kaderin Acımasız Çarkı"
            4 -> "Madalyondaki Sır"
            5 -> "İki Canın Hazin Vedası"
            else -> "Bölüm $num"
        }
        "dk_4" -> when(num) {
            1 -> "Raskolnikov'un Karanlık Odası"
            2 -> "Balta ve Vicdanın İlk Sesi"
            3 -> "Saint Petersburg Sokaklarında Kovalamaca"
            4 -> "Sonia ile Gelen Işık"
            5 -> "Sibirya'da Arınma"
            else -> "Bölüm $num"
        }
        "dk_2" -> when(num) {
            1 -> "Bir Sabah Uyandığında"
            2 -> "Kapalı Kapıların Ardında"
            3 -> "Ailenin Yeni Yükü"
            4 -> "Sırtındaki Elma Yarası"
            5 -> "Gregor Samsa'nın Sessiz Vedası"
            else -> "Bölüm $num"
        }
        "dk_1" -> when(num) {
            1 -> "Büyük Birader Sizi İzliyor"
            2 -> "Yasak Defter ve İlk İsyan"
            3 -> "Julia ile Tehlikeli Umut"
            4 -> "101 Numaralı Oda"
            5 -> "Winston'ın Teslimiyeti"
            else -> "Bölüm $num"
        }
        "dk_5" -> when(num) {
            1 -> "Gümüş Şamdanlar ve Yeni Bir İsim"
            2 -> "Müfettiş Javert'in Takibi"
            3 -> "Cosette için Bir Umut"
            4 -> "Barikatlardaki Gençler"
            5 -> "Jean Valjean'ın Son Huzuru"
            else -> "Bölüm $num"
        }
        "dk_6" -> when(num) {
            1 -> "Clochegourde Şatosu'nda İlk Görüş"
            2 -> "Henriette'e Duyulan Kutsal Aşk"
            3 -> "Paris'in Işıltılı Tuzakları"
            4 -> "Mektuplar ve Ayrılık Sancısı"
            5 -> "Vadide Solan Zambak"
            else -> "Bölüm $num"
        }
        "dk_7" -> when(num) {
            1 -> "B-612 Gezegeni ve Ressamın Hatırası"
            2 -> "Çölde Karşılaşma ve Koyun Çizimi"
            3 -> "Küçük Prens'in Evi ve Baobablar"
            4 -> "Kibirli Çiçek ve Uzaklaşma"
            5 -> "Tilkiyle Dostluk ve Büyük Sır"
            else -> "Bölüm $num"
        }
        "dk_8" -> when(num) {
            1 -> "Koca Reis'in Rüyası"
            2 -> "Çiftlikte Büyük İsyan"
            3 -> "Yedi Emir ve Yeni Düzen"
            4 -> "Napolyon'un İktidar Hırsı"
            5 -> "İnsanlaşan Domuzlar"
            else -> "Bölüm $num"
        }
        "dk_9" -> when(num) {
            1 -> "Charles ile Evlilik ve Monotonluk"
            2 -> "Vaubyessard Balosu'nun Işıltısı"
            3 -> "Yonville'e Taşınma ve Leon"
            4 -> "Rodolphe ile Yasak Aşk ve Borçlar"
            5 -> "Arsenik ve Hazin Son"
            else -> "Bölüm $num"
        }
        "p_1" -> when(num) {
            1 -> "Endülüs Ovaları ve Gizemli Rüya"
            2 -> "Afrika Kıyılarında Yeni Bir Başlangıç"
            3 -> "Çölün Sessizliği ve Fatima"
            4 -> "Simyacı ile Büyük Dönüşüm"
            5 -> "Piramitlerin Gölgesinde Hakikat"
            else -> "Bölüm $num"
        }
        "p_2" -> when(num) {
            1 -> "Beklenmedik Bir Davet"
            2 -> "Gölge Yükseliyor"
            3 -> "Ayrıkvadi Yolu"
            4 -> "Yüzük Kardeşliği"
            5 -> "Moria'nın Karanlığı"
            else -> "Bölüm $num"
        }
        "p_3" -> when(num) {
            1 -> "Bohemya'da Skandal"
            2 -> "Kızıl Saçlılar Kulübü"
            3 -> "Bir Kimlik Vakası"
            4 -> "Boscombe Vadisi'nin Esrarı"
            5 -> "Beş Portakal Çekirdeği"
            else -> "Bölüm $num"
        }
        "p_4" -> when(num) {
            1 -> "Sağ Kalan Çocuk"
            2 -> "Yok Olan Cam"
            3 -> "Hiç Kimseden Gelen Mektuplar"
            4 -> "Anahtarların Bekçisi"
            5 -> "Diagon Yolu"
            else -> "Bölüm $num"
        }
        else -> when(num) {
            1 -> "Yolun Başındaki Sis"
            2 -> "İçsel Sessizliğin Bozulması"
            3 -> "Beklenmedik Misafirler"
            4 -> "Fırtınanın Ayak Sesleri"
            5 -> "Ufukta Beliren Aydınlık"
            else -> "Bölüm $num"
        }
    }

    private fun generateNovelStyleContent(book: Book, num: Int): String {
        val random = Random(book.id.hashCode() + num)
        
        // Her kitap için ardışık kurgu (Roman diliyle)
        val narrative = when(book.id) {
            "tk_1" -> getEylulArc(num)
            "tk_4" -> getCalikusuArc(num)
            "tk_9" -> getYusufArc(num)
            "tk_5" -> getMaiVeSiyahArc(num)
            "tk_12" -> getTutunamayanlarArc(num)
            "tk_3" -> getAnkaraArc(num)
            "tk_13" -> getTaassukiTalatArc(num)
            "tk_2" -> getYabanArc(num)
            "tk_14" -> getHariciyeArc(num)
            "tk_15" -> getSaatleriAyarlamaArc(num)
            "dk_4" -> getRaskolnikovArc(num)
            "dk_2" -> getDonusumArc(num)
            "dk_1" -> get1984Arc(num)
            "dk_7" -> getKucukPrensArc(num)
            "dk_9" -> getMadameBovaryArc(num)
            "p_1" -> getSantiagoArc(num)
            "p_2" -> getFrodoArc(num)
            "p_3" -> getSherlockArc(num)
            "p_4" -> getHarryArc(num)
            else -> getGenericArc(book, num)
        }

        // Tasvir Havuzu (Sayfayı doldurmak için, roman diliyle, tekrarsız)
        val descriptives = getNovelDescriptiveParagraphs(num, random)
        
        return narrative + "\n\n" + descriptives.joinToString("\n\n")
    }

    private fun getEylulArc(num: Int) = when(num) {
        1 -> "Boğaz'ın kurşuni suları kıyıyı döverken Suat, yalının penceresinde öylece oturdu. Necip'in dün akşamki o buğulu bakışları zihninde bir düğüm gibi dolanıp durdu. Süreyya ise elinde bir kitapla odaya girdiğinde, aralarındaki sessizlik her zamankinden daha ağırdı. Sonbaharın ilk rüzgarı pencereleri titretirken Suat, içinde büyüyen o tarifsiz huzuru bir türlü atamadı."
        2 -> "Ertesi gün Necip, akşam çayına geldiğinde odada alışılmadık bir gerginlik vardı. Suat, piyanonun başına geçti ama parmakları tuşlarda titrediği için notaları karıştırbildi. Süreyya ise olan bitenden habersiz, yeni aldıkları atlar hakkında neşeyle konuşuyordu. Necip'in gözleri bir an Suat'ınkilerle birleşti; o an zaman durdu ve koca dünyada sadece ikisi kalmış gibi hissetti. Söylenmemiş kelimeler, kandil ışığının altında titreyen gölgelere dönüştü."
        3 -> "Günler birbirini kovalarken Suat ve Necip arasındaki o gizli çekim dayanılmaz bir hal aldı. Bahçede yaptıkları kısa yürüyüşlerde, dökülen yaprakların hışırtısı dışında hiçbir ses duyulmuyordu. Necip, birden durup Suat'ın eline dokunmak istedi ama aralarındaki o aşılmaz ahlak duvarı hala oradaydı. Aşk, hem en büyük mutluluk hem de en büyük azap gibi Suat'ın ruhunu her geçen gün biraz daha eritti. Süreyya'nın güven dolu yüzü ise ona en ağır cezayı verdi."
        4 -> "Fırtınalı bir gece yarısı yalıyı saran duman kokusuyla herkes yerinden fırladı. Mutfak tarafında başlayan yangın hızla yayıldı. Suat, alevlerin arasından geçerken sadece Necip'in adını sayıkladı. Süreyya onu dışarı çıkarmaya çalışırken, Necip'in yatak odasının önünde çaresizce beklediğini gördü. O an her şeyin bittiğini, hatıraların küle dönüştüğünü anladı. Alevler, yasak bir aşkın sessiz tanığı oldu ve geceyi kana boyadı."
        5 -> "Yangın sonrası yalıdan geriye sadece isli duvarlar ve yarım kalmış hayaller kaldı. Suat ve Necip, o büyük felaketin ortasında birbirlerine son kez baktılar; artık hiçbir şey eskisi gibi olamazdı her ikisi de bunu kalbinde hissetti. Süreyya'nın sarsılan dünyası ve kaybedilen o eski masumiyet, eylül ayının son demleri gibi hüzünle kaplandı. Her biri kendi içindeki o bitmek bilmeyen kışa gömüldü. Bu hikaye, rüzgarın fısıltısında kaybolup giderken geriye sadece derin bir pişmanlık kaldı."
        else -> ""
    }

    private fun getCalikusuArc(num: Int) = when(num) {
        1 -> "Feride, İstanbul'un o gösterişli salonlarını ve Kamuran'ın ihanetini geride bırakıp Anadolu'nun bağrına doğru yola çıktı. Tren camından dışarıyı izlerken, gözyaşlarını saklamaya çalıştı. Artık o şımarık genç kız değil, idealist bir öğretmendi. Bozkırın ortasında yeni bir hayat onu bekliyordu. Hayallerinin yerini sert gerçekler almıştı."
        2 -> "Zeyniler köyüne vardığında karşılaştığı manzara Feride'yi derinden sarstı; tozlu yollar, kerpiç evler ve yoksul insanlar... Ancak okulun o harabe kapısından içeri girdiğinde, çocukların gözlerindeki o saf merakı görünce tüm yorgunluğu uçup gitti. Hemen masasına oturdu ve eline tebeşiri aldı. Köylülerin ona olan şüphe dolu bakışlarına inat, burada bir gelecek kurmaya karar verdi. Çalıkuşu artık kanat çırpıyordu ve pes etmeye hiç niyeti yoktu."
        3 -> "Günler ayları kovaladı ve Feride, köyün vazgeçilmez bir parçası haline geldi. Çocuklara dünyayı tanıtırken kendisi de hayatın acı gerçeklerini öğrendi. Bir gün Kamuran'dan gelen o beklenmedik mektup, kalbindeki küllenmiş ateşi bir anına harladı. Mektubu açıp açmamak arasında saatlerce tereddüt etti. Sonunda geçmişin tozlu sayfalarını kapatmaya karar verdi ve o mektubu hiç okumadan ocağın ateşine bıraktı. Kendi efsanesini kendi elleriyle yazıyordu."
        4 -> "Anadolu'nun o dondurucu kışı bastırdığında, Feride bir öğrencisinin hastalığıyla amansız bir mücadeleye girişti. İlaçsızlık ve çaresizlik karşısında bazen gözyaşlarına hakim olamadı ama bir an bile geri adım atmadı. Kendi sağlığını hiçe sayarak sabahlara kadar çocukların başında bekledi. Bu süreçte, insanın aslında ne kadar dayanıklı olduğunu ve asıl hazinenin merhamet olduğunu bir kez daha anladı. Kar altındaki bozkır ona sabretmeyi öğretti."
        5 -> "Yıllar sonra İstanbul'a geri döndüğünde, Feride artık o eski yerinde duramayan neşeli genç kız değildi. Gözlerinde Anadolu'nun hüznü ve kazandığı büyük tecrübenin olgunluğu vardı. Kamuran'la karşılaştığında, aralarındaki o çocukça aşkın yerini derin bir saygı almıştı. Kendi hikayesini tamamlamış, kanatlarını açıp özgürlüğüne kavuşmuştu. Çalıkuşu, en sonunda kendi ruhunun yuvasına dönmeyi başardı ve sonsuz bir huzura erdi."
        else -> ""
    }

    private fun getYusufArc(num: Int) = when(num) {
        1 -> "Yusuf, Kuyucak'taki o korkunç geceden sonra kasabaya getirildiğinde, omuzlarında ailesinin yasını ve kimsesizliğin ağır yükünü taşıyordu. Kaymakam'ın onu evine almasıyla başlayan yeni hayatı, kasabanın tozlu ve entrika dolu sokaklarında şekillenmeye başladı. Muazzez ile birlikte büyürken, ona olan sevgisi kelimelerden çok daha derin bir yere, ruhunun en saf köşesine sessizce yerleşti. O artık kasabanın yabancısıydı ama onurluydu."
        2 -> "Kasaba hayatı, Yusuf'un o vahşi ve gururlu doğasına her geçen gün biraz daha yabancı geldi. Zenginlerin kibri ve adaletsizliği karşısında içinde sessiz bir öfke besledi. Muazzez'in büyümesiyle birlikte, etraftaki sinsi bakışlar Yusuf'u daha da huzursuz etti. Adalet arayışı, onu her an patlamaya hazır bir volkan gibi gergin kılıyordu. O, bu kokuşmuş düzene asla boyun eğmeyecekti ve kendi yolunu çizmek için fırsat kolluyordu."
        3 -> "Şakir ve çetesinin Muazzez'e olan çirkin niyetleri, Yusuf'un içindeki o büyük fırtınayı kopardı. Bir akşam vakti Muazzez'i elinden tutup kasabadan uzaklaştığında, sadece sevdiği kızı değil, kendi onurunu da kurtarıyordu. Dağlardaki o küçük evlerinde kısa süreliğine de olsa huzuru buldular. Ancak biliyordu ki, kasabanın o karanlık eli peşlerini bırakmayacaktı. Doğanın kucağında silahı hep elinin altındaydı, bekledi."
        4 -> "Huzurlu günler ne yazık ki kısa sürdü. Kasabanın eşrafı, Yusuf'un yokluğunu fırsat bilerek sinsi planlarını devreye soktu. Yusuf, geri dönmek zorunda kaldığında her şeyin acı bir şekilde değiştiğini gördü. Muazzez'in o saf bakışlarına bulaşan hüzün, Yusuf'u çileden çıkardı. Yapılan haksızlıklar karşısında artık geri çekilmek mümkün değildi, silahına sarıldı ve karanlığın içine doğru yürüdü. Gece sessiz ama kan kokuluydu."
        5 -> "Son hesaplaşma vakti geldiğinde, Yusuf kasabanın o kokuşmuş düzenine en sert darbeyi vurdu. Ancak bu zaferin bedeli tahmin ettiğinden çok daha ağır oldu. Muazzez'in cansız bedeni kollarında soğurken, Yusuf'un içindeki dünya tamamen karardı. Sevdiklerini birer birer toprağa veren Yusuf, atını uçsuz bucaksız Anadolu ovalarına doğru sürdü ve bir daha arkasına dönüp bakmadı. O, adaletsizliğe başkaldıran sessiz bir efsane olarak hatırlandı."
        else -> ""
    }

    private fun getMaiVeSiyahArc(num: Int) = when(num) {
        1 -> "Ahmet Cemil, elindeki kalemle kağıdın üzerinde pırıltılı bir dünyayı inşa ederken dışarıdaki yağmurlu İstanbul gecesini hiç duymuyordu. Şiirleri ve hayalleri, bir gün tüm edebiyat dünyasını sarsacak, o meşhur 'mai' gökyüzünü herkesin tepesine serecekti. Lamia'ya duyduğu o masum aşkla besleniyordu; her mısrası onun bir gülüşüyle hayat buluyordu."
        2 -> "Babıali'nin karanlık, rutubetli ve haset dolu odalarında çalışırken, hayatın o kadar da mai olmadığını yavaş yavaş fark etti. Gazete bürolarındaki bitmek bilmeyen çekişmeler, kıskançlıklar ve maddi imkansızlıklar Ahmet Cemil'in omuzlarına birer kurşun gibi bindi. Şöhret hayalleri hala vardı ama sanki her geçen gün biraz daha uzağına düşüyordu. Gerçekler ağırdı."
        3 -> "Kız kardeşi İkbal'in yaşadığı talihsizlikler ve nihayetinde gelen o büyük kaybı, Ahmet Cemil'in dünyasındaki o son mai rengi de griye çevirmeye yetti. Hayatın acımasız gerçekleri, yazdığı her umut dolu mısrayı birer feryada dönüştürdü. Lamia'nın bir başkasıyla evleneceği haberiyle ruhu kökünden sarsıldı; artık ne kaleminde güç kalmıştı ne de yüreğinde inanç."
        4 -> "Artık ne şiir kalmıştı ne de o parlak gelecek umudu. Ahmet Cemil, bir gece yarısı masasının başına geçti ve yazdığı tüm o eserleri, binbir emekle hazırladığı o sayfaları birer birer ateşe verdi. Alevlerin arasında küle dönen sadece kağıtlar değil, onun tüm gençliği ve idealleriydi. Siyah bir gece, İstanbul'un üzerine olduğu gibi onun ruhuna da çöktü. Her şey bitti."
        5 -> "İstanbul'u terk eden vapurdan dışarıya baktığında, geride bıraktığı koca bir hüsrandı. Mai umutlarla başladığı yolculuk, siyahın en derin tonuyla son bulmuştu. Denizin dalgaları arasında kaybolan hayallerine son bir kez el salladı ve vapurun karanlık suları yarmasını izledi. Gidiyordu; belki yeni bir hayat bulmak için değil, ama en azından bu siyah rüyadan uyanmak için."
        else -> ""
    }

    private fun getTutunamayanlarArc(num: Int) = when(num) {
        1 -> "Turgut Özben, Selim Işık'ın intihar haberini aldığında, kendi hayatının o monoton ve güvenli yapısının bir anda parçalandığını hissetti. Eski dostunun neden böyle bir yol seçtiğini anlamak için onun bıraktığı izlerin, yarım kalmış mektupların ve ansiklopedi maddelerinin peşine düştü. Her adımda Selim'i daha çok anlıyor, kendisini ise daha yabancı buluyordu. Gizemli bir yolculuk başladı."
        2 -> "Selim'in 'Tutunamayanlar' dediği o insanların dünyasına girdikçe, Turgut kendi içindeki o büyük yabancılaşmayı keşfetti. Kurallar, alışkanlıklar ve toplumun sahte nezaketleri artık ona anlamsız birer gürültü gibi geliyordu. Selim'in yazdığı o hüzünlü ve ironik satırlar, Turgut'un ruhunda saklı kalan o asıl Turgut'u uyandırmaya başladı. Gerçeklik yer değiştiriyordu."
        3 -> "Günler geçtikçe Turgut, artık ne eski Turgut'tu ne de Selim kadar cesur olabiliyordu. Toplumun ona dayattığı o 'başarılı mühendis' maskesi yavaş yavaş yüzünden düştü. Olric adını verdiği o iç sesle konuşmaya başladı; yalnızlık artık bir tercih değil, bir zorunluluk haline geldi. Kelimelerle örülen bu duvarların ardında, Selim'in neden sustuğunu anladı."
        4 -> "Gerçeklik ve hayal arasındaki o ince çizgi tamamen silindiğinde, Turgut Selim'in yaşadığı her acıyı kendi ruhunda hissetti. Artık bu düzene, bu 'tutunanlar' dünyasına ayak uydurmanın imkansız olduğunu anladı. Gitmek, sadece şehirden uzaklaşmak değil, kendinden ve geçmişinden de kurtulmaktı. Selim'in yarım bıraktığı o büyük şarkıyı tamamlamaya karar verdi."
        5 -> "Bir tren kompartımanında, elinde Selim'den kalan hatıralarla yola çıktığında artık bir 'tutunamayan' olduğunu tüm benliğiyle kabul etmişti. Toplumun dışladığı, kelimelerin sonsuzluğunda kaybolan o mahzun insanların arasına katıldı. Hikaye, rayların üzerindeki o bitmeyen yolculukla sürdü; Turgut artık bir isim değil, bir arayışın ta kendisi olmuştu. Yolculuk devam etti."
        else -> ""
    }

    private fun getAnkaraArc(num: Int) = when(num) {
        1 -> "Milli Mücadele'nin o ateşten günlerinde Ankara, tozlu ve bakımsız bir bozkır kasabasıydı. Selma Hanım, İstanbul'un parıltısından gelip bu yokluğun ortasına düştüğünde, vatan sevgisinin ne demek olduğunu insanların gözlerindeki o sarsılmaz inançta gördü. Kerpiç evlerin arasından yükselen hürriyet feryatları, onun ruhunda yepyeni bir kadını doğurdu. Sabırla bekledi."
        2 -> "Cumhuriyet'in ilanıyla birlikte Ankara, hummalı bir inşaat alanına dönüştü. Yeni devletin, yeni binaların ve yepyeni bir yaşam tarzının temelleri büyük bir heyecanla atılıyordu. Selma Hanım, bu değişim rüzgarının tam ortasında kendi hayatını da yeniden kurmaya çalıştı. Şehir modernleşiyordu, bozkırın ortasında bir medeniyet çiçeği birer birer açılıyordu. Değişim kaçınılmazdı."
        3 -> "Bozkırın ortasında yükselen o modern binalar, maalesef bazı insanların ruhlarındaki o büyük boşluğu doldurmaya yetmedi. Siyasi çekişmeler, menfaat ilişkileri ve gösteriş merakı, o eski Milli Mücadele heyecanını yavaş yavaş gölgeledi. Selma Hanım, değişimin sadece şekilsel kalmasından ve ruhun kaybolmasından büyük bir hüzün duydu. Artık her şey eskisi gibi değildi."
        4 -> "Üçüncü dönem Ankara'sında, şehir artık devasa bir metropol olmuştu. Selma Hanım, asfalt yollarda yürürken o eski Milli Mücadele Ankara'sının tozunu özledi. İnsanlar daha şık, balolar daha görkemliydi ama o eski samimiyet ve dava arkadaşlığı kaybolup gitmişti. Her şey birer vitrinden, anlamsız birer törenden ibaret kalmıştı. Gözleri uzaklara daldı."
        5 -> "Hayatının son demlerinde Selma Hanım, Ankara'nın geçirdiği bu üç farklı evreyi derin derin düşündü. Şehir büyümüş, devlet kök salmıştı ama asıl mücadele, insanın içindeki o devrimci ruhu koruyabilmekti. Ankara'nın sert bozkır rüzgarı, hatıraları önüne katıp götürürken Selma Hanım, sadece bir şehre değil, koca bir tarihe veda ettiğini anladı. Sessizlik çöktü."
        else -> ""
    }

    private fun getTaassukiTalatArc(num: Int) = when(num) {
        1 -> "Talat Bey, kafese hapsedilmiş mahzun bir kuş gibi pencerenin arkasında oturan Fitnat'ı gördüğünde, kalbinin ilk kez bu kadar hızlı çarptığını hissetti. Görücü usulü evliliklerin ve katı aile geleneklerinin hüküm sürüldüğü o eski İstanbul'da, aşk yasak ve tehlikeli bir meyveydi. Sadece bakışlarla konuşabiliyorlardı; her bakış bir yemin, her iç çekiş bir duaydı. İlk kıvılcım çaktı."
        2 -> "Fitnat'a ulaşabilmek için kadın kılığına giren Talat, bu büyük riskin altında ezilmek bir yana, sevdiği kadının sesini duymanın verdiği o eşsiz güçle doldu. Gizli buluşmalarında geleceğe dair hayaller kurdular, sitemler ettiler. Ancak kader, onların bu masum aşkına karşı ağlarını sessizce ve acımasızca örmeye devam ediyordu. Fitnat'ın babası çoktan bir karar vermişti. Zaman daraldı."
        3 -> "Fitnat'ın zorla yaşlı ve zengin bir adamla evlendirilmesi haberi, Talat'ın dünyasını başına yıktı. İki genç aşık, toplumsal kuralların ve aile baskısının o aşılmaz duvarları arasında sıkışıp kaldı. Fitnat'ın gözyaşları, o soğuk odanın duvarlarında yankılandı ama babasının taş kalbine ulaşamadı. Talat ise dışarıda çaresizlik içinde kıvranıyordu. Bir çıkış yolu aradı."
        4 -> "Düğün gecesi yaşanan o büyük trajedi, gerçeklerin ne kadar acı olabileceğini herkese dehşetle gösterdi. Fitnat'ın boynundaki o eski madalyon, aslında hiç söylenmemesi gereken, yıllardır saklanan korkunç bir sırrı açığa çıkardı. Talat, kaybettiği sevgilisinin başında çaresizce beklerken, bu sırrın getirdiği yıkım tüm aileyi birer birer yuttu. Her şey mahvoldu."
        5 -> "Her iki gencin de hazin sonuyla biten bu hikaye, toplumdaki yanlış geleneklerin ve insanı ezen baskıların birer unutulmaz anıtı olarak kaldı. İstanbul'un o eski ve dar sokaklarında Talat ve Fitnat'ın aşkı birer efsane gibi anlatıldı ama bedeli iki taze hayat oldu. Sessizlik ve hüzün, bu aşktan geriye kalan tek miras olarak tarihe geçti. Bir devir böylece kapandı."
        else -> ""
    }

    private fun getYabanArc(num: Int) = when(num) {
        1 -> "Ahmet Celal, savaşın tüm izlerini ve bir kolunu cephede bırakarak Anadolu'nun ıssız bir köyüne yerleştiğinde, buranın kendisi için bir huzur limanı olacağını sanıyordu. Ancak köylülerin ona bakışındaki o derin yabancılık ve gizli düşmanlık, hayallerini ilk günden yıktı. O bir 'yaban'dı; hem bu topraklara hem de bu insanların dar zihniyetine yabancıydı. Yalnızlık başladı."
        2 -> "Günler geçtikçe Ahmet Celal, köydeki yaşamın ne kadar bakımsız ve zihinlerin ne kadar karanlık olduğunu dehşetle fark etti. Onlara dünyadan bahsetmek, yeni fikirler aşılamak istedi ama her seferinde bir duvarla karşılaştı. Köylüler için o sadece bir uğursuzluktu. Milli Mücadele ateşi ise her geçen gün köye biraz daha yaklaşıyor, tehlike her yeri sarıyordu. Mücadele büyüktü."
        3 -> "Emine'ye duyduğu o sessiz ve hüzünlü aşk, Ahmet Celal'in bu düşman köydeki tek tesellisi oldu. Ancak Emine bile ona bir yabancı, bir 'yaban' gibi bakmaktan kendini alamıyordu. Köylülerin her geçen gün artan baskısı ve düşman askerlerinin yaklaşan ayak sesleri köydeki o sahte huzuru tamamen kaçırdı. Çember yavaş yavaş daralıyordu ve kaçış yoktu. Umut azaldı."
        4 -> "Düşman askerleri köye girip her yeri ateşe verdiğinde Ahmet Celal, gerçeğin ne kadar acı olduğunu bir kez daha anladı. Köylülerin bir kısmı teslimiyeti seçerken, o elindeki son güçle direnmeye çalıştı. Emine ile birlikte köyden kaçtıklarında arkalarında yanan evler ve yıkılan hayaller bıraktılar. Gece boyunca süren o amansız kaçışta sadece ölüm fısıltıları vardı."
        5 -> "Sabahın ilk ışıklarıyla birlikte sığındıkları o mağarada Ahmet Celal, kollarında can veren Emine'nin yüzüne baktı. Artık ne köy kalmıştı ne de gidecek bir yer. O sadece bir yabandı ve bu topraklar onu asla kabul etmemişti. Anadolu'nun tozlu yollarında hikayesi biterken, geriye sadece bir aydının yarım kalmış davası ve sonsuz bir sessizlik kaldı. Son nefesini verdi."
        else -> ""
    }

    private fun getHariciyeArc(num: Int) = when(num) {
        1 -> "Genç yaşta bacağındaki o amansız hastalıkla mücadele eden kahramanımız, hastane koridorlarının o soğuk ve keskin kokusuna çoktan alışmıştı. Nüzhet'in varlığı ise dünyasındaki tek güneşti. Erenköy'deki köşke doğru her yürüyüşünde, bacağındaki sızıdan çok kalbindeki o ince aşk sızısını düşündü. Gelecek, bir hastane odası kadar belirsizdi onun için. Adımları ağırlaştı."
        2 -> "Köşkte geçirdiği o yaz günleri hem tarifsiz bir mutluluk hem de büyük bir kıskançlık içinde geçti. Nüzhet'in Doktor Ragıp'a olan ilgisini fark ettikçe, içindeki o aşağılık duygusu ve sakatlık ezikliği daha da büyüdü. Kendi yoksulluğunu bu pırıltılı dünyaya yakıştıramıyordu. Geceleri odasında yalnız kaldığında, hastalığının ruhunu da ele geçirdiğini hissetti. Çıkmazdaydı."
        3 -> "Nüzhet ile yaptığı o son, can yakıcı konuşma aralarındaki tüm köprüleri birer birer yıktı. Genç kızın merhamet dolu bakışları ona en büyük hakaret gibi geldi; aşk değil sadece acıma görüyordu. Köşkten kaçarcasına ayrıldığında bacağındaki ağrı artık dayanılmaz bir seviyeye ulaşmıştı. Tekrar hastaneye döndü; orada sadece kendisi, beyaz duvarlar ve hastalığı vardı. Yalnızlık çöktü."
        4 -> "Ameliyat masasına yatmadan önceki o son saatler tam bir hesaplaşma gibi geçti. Ölüm korkusu değil, hayattaki yarım kalmışlık hissi onu eziyordu. Cerrahların soğuk aletleri altında ruhunu teslim etmeye hazırdı. Ameliyat sonrası uyandığında, bacağından çok ruhundaki o fazlalığın, o imkansız aşkın kesilip atıldığını büyük bir sükunetle hissetti. Arınma başlamıştı."
        5 -> "Hastaneden taburcu olduğu o güneşli gün, hayata bambaşka ve daha güçlü gözlerle bakıyordu. Koltuk değneklerine dayanarak yürüdüğü her adım, hayata karşı kazanılmış bir zaferdi. Nüzhet'in evlendiği haberini aldığında sadece hafifçe tebessüm etti. O artık dokuzuncu hariciye koğuşundaki o çaresiz çocuk değil, acının ateşinde pişmiş olgun bir adamdı. Yoluna devam etti."
        else -> ""
    }

    private fun getSaatleriAyarlamaArc(num: Int) = when(num) {
        1 -> "Hayri İrdal, çocukluğundan beri saatlerin o gizemli ve tıkırtılı dünyasına büyük bir hayranlık duyuyordu. Nuri Efendi'nin yanındaki çıraklık yılları ona saatlerin sadece birer eşya değil, birer ruh taşıdığını öğretti. Ancak fakirlik ve anlamsızlık içinde kıvranırken karşısına Halit Ayarcı çıktı ve tüm hayatı bir saatin yelkovanı gibi hızla değişti. Yeni bir kapı açıldı."
        2 -> "Halit Ayarcı'nın kurduğu 'Saatleri Ayarlama Enstitüsü', Hayri İrdal için hayatının en büyük dönüm noktası oldu. Hiçbir işlevi olmayan bu koca kurumda anlamsızlığın nasıl bir düzene dönüştüğünü hayretle izledi. İnsanlar ayarı bozuk saatler yüzünden ağır cezalar ödüyor, resmiyetin ağırlığı altında eziliyordu. Hayri Bey, bu koca tiyatronun farkında olmadan başrolü oldu. İronik bir durumdu."
        3 -> "Enstitü devasa bir yapıya dönüştükçe, toplumun modernleşme çabalarındaki o trajikomik ve acınası haller daha da belirginleşti. Herkes bir şeyleri ayarlamaya çalışıyor ama kimse aslında neyin peşinde olduğunu bilmiordu. Ahmet Zamanî Efendi figürünü yaratarak yalanlara resmiyet kazandırdılar. Sahtelik, gerçeklerden daha çok itibar görüyordu artık. Zaman kayboldu."
        4 -> "Bir sabah enstitünün kapatılma kararı geldiğinde Halit Ayarcı'nın o yıkılmaz sanılan dünyası sarsıldı ama o bunu bile bir kazanca dönüştürmeyi bildi. Hayri İrdal ise artık bu anlamsızlıklar silsilesinden çok yorulmuştu. Kurulan tüm o ihtişamlı yapının aslında koca bir seraptan ibaret olduğunu anladı. Hayat hep aynı noktaya dönen bir çark gibiydi. Boşluğa düştü."
        5 -> "Sonunda her şey bittiğinde Hayri İrdal kendi küçük ve sessiz dünyasına geri döndü. Halit Ayarcı'nın ardından bakarken, bu koca toplumsal ironinin içinde kendine düşen payı düşündü. Saatler yine işliyor, zaman yine geçiyordu ama kimse onu gerçekten yakalayamıyordu. Elindeki eski saati usulca kurdu ve artık hiçbir şeyi ayarlamaya çalışmadı; hayatı olduğu gibi yaşadı. Huzuru buldu."
        else -> ""
    }

    private fun getRaskolnikovArc(num: Int) = when(num) {
        1 -> "Raskolnikov, sıcak ve boğucu bir temmuz akşamı Saint Petersburg'un o dar ve pis kokulu sokaklarına daldı. Zihnindeki o 'olağanüstü insan' teorisi, onu bir cinayetin eşiğine kadar sürüklemişti. Yaşlı tefeci kadının kapısını çaldığında, cebindeki baltanın soğukluğunu tüm vücudunda hissetti. Bu, sadece bir para meselesi değil, kendi varoluşunun kanıtı olacaktı. Kapı açıldı."
        2 -> "Cinayetten sonraki ilk saatler tam bir kabus gibi geçti. Kan lekelerini temizlemeye çalışırken zihnini kemiren o korku, onu deliliğin sınırlarına taşıdı. Her ayak sesi bir polis baskını gibi yankılandı ruhunda. Ateşler içinde yatağına uzandığında, teorisinin aslında ne kadar kırılgan olduğunu ve kendisinin sadece çaresiz bir katil olduğunu anladı. Vicdanı susmuyordu. Delirdi."
        3 -> "Sonia ile tanışması, Raskolnikov'un o karanlık dünyasına düşen ilk ışık huzmesi oldu. Onun sefalet içindeki hayatına rağmen taşıdığı o sarsılmaz inanç, Raskolnikov'un gururunu yerle bir etti. Sonia'ya suçunu itiraf ettiğinde, omuzlarındaki o devasa yükün hafiflediğini hissetti. Sonia, ona acı çekerek arınmanın tek yol olduğunu hatırlattı. Gözyaşları aktı."
        4 -> "Müfettiş Porfiry Petroviç, Raskolnikov ile yaptığı o psikolojik zeka oyunlarında onu iyice köşeye sıkıştırdı. Raskolnikov, teslim olmakla kaçmak arasında gidip geldi; şehrin her köşesi ona işlediği suçu haykırıyordu. Sonunda, Sonia'nın dizlerinin dibine çöküp toprağı öptüğünde, artık saklanacak hiçbir yerinin kalmadığını ve vicdanının tek yargıç olduğunu anladı. Karakolun yolunu sessizce tuttu. Teslim oldu."
        5 -> "Sibirya'nın o uçsuz bucaksız ve dondurucu karlarında cezasını çekerken, Raskolnikov nihayet ruhsal huzura kavuştu. Sonia'nın oraya kadar gelmesi, aralarındaki bağı sarsılmaz bir hale getirdi. Eski teorileri çoktan çöpe atılmış, yerine sevginin gücü gelmişti. Suçun karanlığından sıyrılıp, yeni bir hayatın dirilişine doğru ilk adımlarını attı. Ceza bitmişti."
        else -> ""
    }

    private fun getDonusumArc(num: Int) = when(num) {
        1 -> "Gregor Samsa, bir sabah huzursuz rüyalarından uyandığında, kendini yatağında devasa bir böceğe dönüşmüş olarak buldu. Zırh gibi sertleşmiş sırtının üzerinde yatıyor, başını biraz kaldırdığında yay biçimli katı bölmelere ayrılmış kahverengi karnını görüyordu. Sayısız bacağı çaresizce havada sallanıyordu. 'Bana ne oldu böyle?' diye düşündü ama rüya değildi."
        2 -> "Kapının dışından ailesinin sesini duyduğunda, yeni sesinin aslında anlamsız bir cızırtıdan ibaret olduğunu fark etti. Odasında hapsolmuştu ve vücudunun bu yeni haline alışmaya çalışıyordu. Babasının öfkesi ve annesinin dehşeti, kapının altından sızan birer karanlık gölge gibiydi. Artık o ailenin geçimini sağlayan saygın oğul değil, gizlenmesi gereken bir utanç kaynağıydı."
        3 -> "Günler geçtikçe odasının tavanında ve duvarlarında gezinmekten başka bir tesellisi kalmadı. Kardeşi Grete, ona yemek getirirken duyduğu iğrenmeyi saklamaya çalışıyordu ama nafileydi. Bir akşam babasının attığı elma sırtına saplandığında, fiziksel acısından çok kalbindeki o derin yabancılaşmayı hissetti. Kendi evinde bir yabancı, bir 'şey' olmuştu. Yalnızlık arttı."
        4 -> "Ailenin maddi sıkıntıları ve evdeki pansiyonerlerin varlığı, Gregor'u iyice köşeye sıkıştırdı. Odasının kapısı artık hep kapalıydı ve o tozlu köşesinde yavaş yavaş eriyordu. Kardeşinin keman çalışını dinlerken, insanlıktan geriye kalan son parçasının müziğe duyduğu bu özlem olduğunu anladı. Ancak artık istenmediği gerçeği, sırtındaki elmadan daha ağır bir yüktü."
        5 -> "Sabahın ilk ışıklarıyla birlikte Gregor, cansız vücudunun üzerinde dolaşan serinliği hissetti. Artık kimse için bir yük değildi. Ailesi onun gidişiyle derin bir nefes alırken, o tozlu odada bir devir sessizce kapandı. Yaşam dışarıda tüm hızıyla devam ediyordu ama Gregor Samsa, varoluşun o en absürt ve acı hatırası olarak tarihin tozlu sayfalarına gömüldü. Bitti."
        else -> ""
    }

    private fun get1984Arc(num: Int) = when(num) {
        1 -> "Winston Smith, tele-ekranın her şeyi gören gözünden sakınarak dairesine girdi. Zafer cininin o keskin tadı boğazını yakarken, zihninde yasak bir düşünce filizlendi. Büyük Birader'in posterleri her duvardaydı; gözleri sizi her an izliyordu. Winston, gizlice aldığı o eski defteri açtı ve ilk cümlesini titreyen ellerle yazdı. Bu, onun sisteme ilk başkaldırısıydı."
        2 -> "Julia ile tanışması, Winston'ın o gri dünyasına bir renk kattı. Antika dükkanının üzerindeki o küçük odada, partinin ulaşamayacağı bir özgürlük alanı kurduklarını sandılar. Birbirlerine dokunmak ve hissetmek, düşünce suçunun en tatlı haliydi. Geçmişe dair anıları hatırlamaya çalışırken, gerçeğin partinin elinde nasıl büküldüğünü dehşetle izledi. İki kere iki dört ederdi."
        3 -> "O'Brien'ın onları partiye karşı olan o gizli örgüte davet etmesi, Winston için büyük bir umuttu. Ancak bu umut, kısa sürede kanlı bir tuzağa dönüştü. Julia ile yakalandıklarında, aralarındaki sevginin her şeyi yeneceğine olan o saf inançları parçalandı. Düşünce Polisi onları alıp götürürken, gökyüzünün rengi artık sadece partinin istediği gri tonundaydı. Karanlık çöktü."
        4 -> "Sevgi Bakanlığı'nın soğuk hücrelerinde zaman kavramı yok oldu. O'Brien, Winston'ın zihnini parça parça edip partinin doktrinlerine göre yeniden inşa etti. 101 numaralı oda, insanın en derin korkularıyla yüzleştiği o korkunç yerdi. Winston, Julia'ya ihanet etmemek için direndi ama farelerin çığlığı ruhundaki son barajı da yıktı geçti. İhanet kaçınılmazdı."
        5 -> "Sonunda serbest bırakıldığında, Winston artık sadece yürüyen bir boşluktu. Julia ile bir parkta karşılaştıklarında, birbirlerine yabancı iki gölge gibi baktılar. Artık Büyük Birader'i seviyordu ve bu onun için hiçbir sorun teşkil etmiyordu. Zihni tamamen temizlenmiş, partinin istediği o boş kabuğa dönüşmüştü. İki kere iki artık beş ediyordu ve zafer partinindi. Hikaye sustu."
        else -> ""
    }

    private fun getKucukPrensArc(num: Int) = when(num) {
        1 -> "Altı yaşındayken okuduğum bir kitapta, avını yutan bir boa yılanının resmini görmüştüm. Kendi boa yılanı resmimi büyüklere gösterdiğimde korkup korkmadıklarını sordum. 'Bir şapkadan neden korkalım ki?' dediler. Oysa o bir şapka değil, fil yutan bir boa yılanıydı. Büyükler hiçbir şeyi kendi başlarına anlayamıyorlar, onlara her şeyi açıklamak zorunda kalmak çocuklar için çok yorucu."
        2 -> "Sahra Çölü'ne uçağım düştüğünde, gün doğarken tuhaf, incecik bir sesle uyandım. Karşımda, beni ciddiyetle süzen küçük, olağanüstü bir adam duruyordu. 'Lütfen... bana bir koyun çiz!' dedi. Şaşkınlıktan donup kalmıştım. Cebimden kağıt ve kalem çıkarıp ona bir kutu çizdim ve koyunun içinde olduğunu söyledim. Yüzü aydınlandı. İşte Küçük Prens ile böyle tanıştım."
        3 -> "Küçük Prens'in geldiği gezegenin bir evden pek büyük olmadığını öğrendim. Burası Asteroit B-612'ydi. Bana gezegenindeki tehlikeli baobab tohumlarından bahsetti. Eğer onları zamanında sökmezseniz, kökleri tüm gezegeni kaplayıp onu parçalayabilirdi. 'Bu bir disiplin meselesi,' dedi Küçük Prens. Her sabah kendi temizliğini yaptıktan sonra gezegeninin temizliğini de yapmalısın."
        4 -> "Gezegeninde bir gün, daha önce gördüğü basit çiçeklere hiç benzemeyen, eşsiz bir gül filizlendi. Çok güzel ama bir o kadar da kibirli ve nazlıydı. Küçük Prens ona su verdi, rüzgardan korumak için cam fanus kullandı. Ama gülün bitmek bilmeyen istekleri onu yordu. 'O zamanlar onu nasıl seveceğimi bilmiyordum,' dedi hüzünle. Sonunda gezegeninden ayrılmaya ve evreni keşfetmeye karar verdi."
        5 -> "Dünya'ya geldiğinde bir tilkiyle karşılaştı. Tilki ona 'evcilleştirmenin' ne demek olduğunu öğretti; bağ kurmak, birbirin için eşsiz olmak... Küçük Prens, kendi gülünün neden diğer tüm güllerden farklı olduğunu o an anladı. Tilki ona büyük sırrını verdi: 'İnsan ancak yüreğiyle baktığı zaman gerçeği görebilir. En temel olanı gözler göremez.' Küçük Prens artık yuvasına dönmeye hazırdı."
        else -> ""
    }

    private fun getMadameBovaryArc(num: Int) = when(num) {
        1 -> "Emma, Charles Bovary ile evlendiğinde, okuduğu romantik romanlardaki o büyük tutkuları bulacağını sanıyordu. Tostes'in o rutubetli ve sessiz evinde, kocasının basitliği ve hayatın monotonluğu ruhunu bir kafes gibi sarmaya başladı. Mutfak penceresinden dışarı bakarken, uzaklardaki o pırıltılı dünyaların hayalini kurdu. Mutluluk, onun için her zaman bir sonraki ufkun ardındaydı. Bekleyiş başladı."
        2 -> "Vaubyessard şatosundaki o unutulmaz balo, Emma'nın hayatında kısa ama parlak bir ışık patlaması gibiydi. İpek elbiseler, şampanya kadehleri ve aristokrasinin o zarif kokusu, ona hayalini kurduğu yaşamın gerçek olabileceğini gösterdi. Eve döndüğünde, her şey her zamankinden daha gri ve sıradan geldi. Charles'ın varlığı bile ona bir yük olmaya başladı. O gecenin hatırası, kalbinde dinmeyen bir sızı olarak kaldı."
        3 -> "Yonville'e taşındıklarında, Emma yeni bir başlangıç yapabileceğini umdu. Leon ile tanışması, ruhundaki o uyuyan ateşi yeniden harladı. Edebiyat ve duygular üzerine yaptıkları o uzun sohbetler, Emma'yı Charles'ın dünyasından tamamen kopardı. Ancak aralarındaki o çekingenlik ve Leon'un Paris'e gidişiyle Emma, tekrar o derin boşluğa düştü. Hayal kırıklığı, bir hastalık gibi ruhuna yayıldı. Çaresizlik büyüdü."
        4 -> "Rodolphe Boulanger ile tanışması, Emma'nın hayatındaki o yasak tutkuların kapısını sonuna kadar açtı. Rodolphe'un sinsi ve tecrübeli yaklaşımı, Emma'yı tam kalbinden vurdu. Gizli buluşmalar, pahalı hediyeler ve savrulan paralarla Emma, gerçeklikten tamamen koptu. Borçları arttıkça, sahte mutluluğu da o oranda kırılganlaştı. Rodolphe tarafından terk edildiğinde, dünyası başına yıkıldı ama o hala lüksün peşindeydi."
        5 -> "Lureux'nün bitmek bilmeyen senetleri ve kapıya dayanan haciz memurları, Emma'yı köşeye sıkıştırdı. Kimseden yardım bulamayınca, gururu ve çaresizliği onu o karanlık eczane odasına sürükledi. Arseniğin o metalik tadı boğazını yakarken, Emma tüm hatalarının ve hayal kırıklıklarının bedelini ödüyordu. Charles'ın kollarında son nefesini verirken, geride sadece yıkılmış bir aile ve ödenemeyecek kadar büyük borçlar bıraktı. Trajedi tamamlandı."
        else -> ""
    }

    private fun getSantiagoArc(num: Int) = when(num) {
        1 -> "Çoban Santiago, Endülüs ovalarında koyunlarıyla birlikte huzurlu bir yaşam sürerken, her gece gördüğü o gizemli rüya onu Mısır piramitlerine çağırıyordu. Yaşlı bir kralla tanışması, ona 'Kişisel Menkıbesi'nin ne olduğunu ve işaretleri takip etmenin önemini öğretti. Santiago, tüm hayatını geride bırakıp denizi aşarak bilinmezliğe doğru ilk adımını attı. Kalbi umutluydu."
        2 -> "Afrika kıyılarına vardığında tüm parasını bir hırsıza kaptıran Santiago, bir an için her şeyden vazgeçmeyi düşündü. Ancak bir billuriye dükkanında çalışmaya başlayınca sabrın ve çalışmanın erdemini kavradı. İşaretler ona hala yol gösteriyordu. Bir yıl sonra yeterli parayı topladığında, tekrar çöle, piramitlere doğru yola çıktı ve rüzgarın o kadim sesini dinledi. İlerledi."
        3 -> "Çöl yolculuğu sırasında bir vahada Fatima ile tanıştı ve aşkın, insanın yolunu nasıl aydınlatabileceğini gördü. Ancak Simyacı ona, gerçek aşkın kişisel menkıbeye asla engel olmayacağını söyledi. Santiago, çölde rüzgarın sesini dinlemeyi ve evrenin diliyle konuşmayı öğrendi. Tehlikelerle dolu bu yolda, içindeki korkuları yenmeyi ve sadece kalbinin sesine güvenmeyi başardı."
        4 -> "Simyacı ile birlikte piramitlere doğru ilerlerken, ölümle burun buruna geldiği anlar oldu. Santiago, kendini rüzgara dönüştürmek için doğayla bütünleşti. Bu, onun ruhsal yolculuğunun en büyük testiydi. Hazinenin aslında bir yerlerde saklı olan altınlar değil, yolculuğun ta kendisi olduğunu fark etti. Piramitler artık ufukta görünüyordu ve işaretler parlıyordu."
        5 -> "Piramitlerin dibinde kumu kazarken hazineyi bulamayan Santiago, oradaki bir hırsızdan en büyük ipucunu aldı. Hazine aslında en başından beri başladığı yerdeki o eski kilisenin altındaydı. Geri döndüğünde, hazinesine ulaşırken gülümsedi. Hayatın ona sunduğu bu büyük döngü, arayışın her zaman başladığı yere farklı bir ruhla dönmek olduğunu kanıtladı. Menkıbe tamamlandı."
        else -> ""
    }

    private fun getFrodoArc(num: Int) = when(num) {
        1 -> "Frodo Baggins, Bilbo'nun gidişinden sonra Shire'ın o sakin tepeleri arasında huzurlu bir yaşam sürerken, Gandalf'ın anlattığı Tek Yüzük hikayesiyle dünyası altüst oldu. Karanlık Lord Sauron'un gücü uyanıyordu ve yüzük bir şekilde onun eline geçmişti. Shire'ın dışındaki tehlikeleri hiç görmemiş olan Frodo, dostu Sam ile birlikte bilinmezliğe doğru ilk adımını attı. Yüreği korkuyla doluydu ama kararlıydı."
        2 -> "Nazgûlların peşlerine düşmesiyle birlikte yolculuk tam bir hayatta kalma mücadelesine dönüştü. Aradan geçen her milde, yüzüğün Frodo'nun üzerindeki ağırlığı daha da arttı. Fırtına Başı'ndaki o korkunç gecede yaralanan Frodo, karanlığın ne kadar derin olabileceğini ilk kez o kadar yakından hissetti. Aragorn'un yardımıyla çaresizce Ayrıkvadi'ye ulaşmaya çalıştı. Zaman daralıyordu."
        3 -> "Ayrıkvadi'de toplanan konseyde, Tek Yüzük'ün sadece Hüküm Dağı'nın alevlerinde yok edilebileceği kararlaştırıldı. Frodo, bu imkansız görevi üstlenerek herkesi şaşırtı. 'Yolu bilmememe rağmen ben gideceğim' dediğinde, sadece bir taşıyıcı değil, Orta Dünya'nın son umudu olduğunu kabul etmişti. Dokuz yol arkadaşı, Yüzük Kardeşliği'ni kurarak karanlığın kalbine doğru yola çıktılar."
        4 -> "Moria Madenleri'nin karanlık dehlizlerinde ilerlerken, kadim bir kötülükle yüz yüze geldiler. Gandalf'ın fedakarlığı tüm grubu yasa boğarken, Frodo üzerindeki sorumluluğun ne kadar ezici olduğunu bir kez daha anladı. Artık ne geriye dönebilirlerdi ne de durabilirlerdi. Kardeşlik, içsel çekişmeler ve dış baskılar altında sarsılırken, Frodo tek başına gitmesi gerektiğini hissetmeye başladı. Yüzük her şeyi zehirliyordu."
        5 -> "Rauros Çağlayanı'nın kıyısında Kardeşlik dağılırken Frodo, Sam ile birlikte nehrin karşı kıyısına geçti. Artık arkalarında dostları değil, Mordor'un o korkunç kapıları vardı. Yüzüğün fısıltıları zihnini kemirse de, dostluğun ve umudun ışığı hala yolunu aydınlatıyordu. Gollum'un sinsi gölgesi onları izlerken, Frodo kaderine doğru yürümeye devam etti. Bu, bir sonun başlangıcıydı."
        else -> ""
    }

    private fun getSherlockArc(num: Int) = when(num) {
        1 -> "Baker Sokağı 221B'de sıradan bir sabah, Sherlock Holmes'un eline uçan garip bir mektupla aniden değişti. Bohemya Kralı'ndan gelen bu gizemli çağrı, Holmes'un keskin zekasını bile zorlayacak bir davanın habercisiydi. Irene Adler adındaki o büyüleyici kadın, Holmes'un planlarını altüst etmek için çoktan hazırlıklarını yapmıştı. Dr. Watson ise heyecanla arkadaşının hamlelerini izliyordu. Oyun başlamıştı."
        2 -> "Bir sonraki vakada, 'Kızıl Saçlılar Kulübü'nün anlamsız gibi görünen ilanı, aslında büyük bir banka soygununun perdesiydi. Holmes, en ufak bir ipucundan yola çıkarak suçluların yer altındaki tünellerini birer birer deşifre etti. Olayların ardındaki mantığı bulmak, onun için bir sanat eseri yaratmak gibiydi. Watson, her seferinde Holmes'un nasıl olup da hiç kimsenin görmediğini görebildiğine hayret ediyordu."
        3 -> "Holmes, bazen bir dilenci bazen de bir aristokrat kılığında Londra'nın en karanlık köşelerinde iz sürüyordu. Bir kimlik vakasında, sadece bir ayakkabı bağcığından veya çamur lekesinden yola çıkarak koca bir yalanı ortaya çıkardı. Onun dünyasında tesadüfe yer yoktu; sadece nedenler ve sonuçlar vardı. Watson, bu dahi adamın yanındayken hayatın ne kadar tahmin edilemez ama bir o kadar da mantıklı olduğunu bir kez daha anladı."
        4 -> "Boscombe Vadisi'ndeki cinayet vakası, Holmes için adaletin sadece kanunlarla sınırlı olmadığını gösteren bir sınav oldu. Gerçek katili bulduğunda, suçun ardındaki trajik hikayeyi dinledi ve bazen gerçeğin sessiz kalmasının daha insancıl olacağına karar verdi. Holmes, soğuk bir mantık makinesi olarak bilinse de, kalbinde derin bir adalet duygusu taşıyordu. Watson bu yönünü nadiren görüyordu."
        5 -> "Moriarty'nin gölgesi yavaş yavaş Londra'nın üzerine çökerken Holmes, hayatının en büyük rakibiyle karşılaşmaya hazırlandı. Reichenbach Şelalesi'ndeki o son hesaplaşma, her iki dahi için de bir dönüm noktası olacaktı. Holmes, dostu Watson'a bıraktığı notta, görevinin bittiğini ama efsanesinin her zaman yaşayacağını fısıldıyordu. Baker Sokağı'ndaki odada artık sadece anılar ve çözülmüş vakaların tozlu dosyaları kalmıştı."
        else -> ""
    }

    private fun getHarryArc(num: Int) = when(num) {
        1 -> "Harry Potter, Privet Drive 4 numaradaki o karanlık merdiven altı dolabında yaşarken, hayatının sadece sıradan bir yetimin çilesinden ibaret olduğunu sanıyordu. Ancak on birinci yaş gününde gelen o devasa adam ve elindeki mühürlü mektup, her şeyi sonsuza dek değiştirdi. 'Sen bir büyücüsün Harry' dendiğinde, içindeki o tanımlanamayan güç nihayet bir isme kavuştu. Muggle dünyasının donukluğu, sihrin parıltısına yerini bıraktı."
        2 -> "Hagrid ile birlikte Diagon Yolu'na attığı ilk adım, Harry için bir rüyanın gerçekleşmesi gibiydi. Çatlak Kazan'ın arkasındaki o gizli geçit, uçan süpürgelerin, baykuşların ve asaların dünyasına açılıyordu. Kendi asasını seçtiğinde (veya asa onu seçtiğinde), kaderinin ne kadar büyük bir yük taşıyacağını henüz bilmiyordu. Gringotts'un derinliklerindeki altınlar ve o küçük gizemli paket, maceranın sadece başıydı."
        3 -> "Hogwarts Ekspresi'nde Ron ve Hermione ile tanışması, Harry'nin hayatındaki en büyük hazine olan dostluğun temelini attı. Seçmen Şapka, Gryffindor adını haykırdığında, Harry artık bir yere ait olduğunu tüm benliğiyle hissetti. Şatonun hareket eden merdivenleri, konuşan tabloları ve devasa salonu, ona daha önce hiç bilmediği bir huzur veriyordu. Ancak gölgelerin içinde gizlenen o karanlık isim, Voldemort, hala oradaydı."
        4 -> "Okul yılı boyunca Harry, sadece büyü yapmayı değil, cesareti ve dürüstlüğü de öğrendi. Quidditch sahasındaki zaferleri ve yasak ormandaki tehlikeli yürüyüşleri, onu bekleyen o büyük savaşa hazırlıyordu. Profesör Quirrell'ın tuhaf davranışları ve Snape'in delici bakışları altında Harry, okulda saklanan Felsefe Taşı'nın peşine düştü. Gizem her geçen gün biraz daha derinleşiyordu ve tehlike kapıdaydı."
        5 -> "Aynanın önündeki o son hesaplaşmada Harry, asıl gücünün kaba bir büyü değil, annesinin fedakarlığından gelen o saf sevgi olduğunu anladı. Felsefe Taşı'nı korumayı başarırken, karanlığın lorduna karşı ilk zaferini de kazandı. Hogwarts'taki ilk yılı biterken Harry, artık o merdiven altındaki çaresiz çocuk değildi; o artık bir kahramandı ve önünde keşfedilmeyi bekleyen koca bir sihirli dünya vardı. Tren istasyonunda veda ederken gülümsedi."
        else -> ""
    }

    private fun getGenericArc(book: Book, num: Int) = when(num) {
        1 -> "${book.title} eserinin bu ilk bölümünde, olayların başlangıç noktasına şahitlik ettik. Karakterimiz, hayatını tamamen değiştirecek o ilk kararı verdi ve geri dönülmez bir yola girdi. Her şey çok yeni ve belirsizdi, tıpkı sisli bir sabah gibi. Kalbi umut ve korkuyla doluydu, adımları ise titriyordu. Gökyüzü bembeyaz bir boşluk gibiydi."
        2 -> "Yolculuğun bu ikinci aşamasında, karakter karşılaştığı engellerle amansız bir mücadeleye girişti. İçindeki korkular yavaş yavaş yüzeye çıktı ama o, kararlılığından ödün vermedi. Dostluklar pekişti, sırlar birer birer aralandı. Devam etti, çünkü durmak demek her şeyi kaybetmek demekti. Yol uzundu ve yorucuydu ama adımları artık daha sertti."
        3 -> "Hikaye derinleşirken, beklenen o büyük yüzleşme nihayet gerçekleşti. Karakterimiz, geçmişin gölgeleriyle hesaplaştı ve kendi geleceği için büyük bir bedel ödemeyi göze aldı. Artık hiçbir şey eskisi kadar kolay değildi, her adım bir öncekinden daha ağırdı. Kırılma noktası yakındı ve o bunu tüm benliğinde hissediyordu. Söylenmemiş sözler döküldü."
        4 -> "Fırtına tüm şiddetiyle koptuğunda, sığınacak bir yer kalmadı. Karakterimiz, kendi sınırlarını sonuna kadar zorladı ve hayatta kalmak için her şeyini ortaya koydu. Bu bölüm, hikayenin en karanlık ve en zorlu anlarını barındırdı. Dayandı, çünkü içindeki o küçük ışık hala sönmemişti. Mücadele her şeyden büyüktü ve zaman artık onun aleyhine işliyordu."
        5 -> "Sonunda hedefe ulaşıldığında kazanılan şey sadece bir başarı değil, kazanılan yeni bir benlikti. Karakterimiz, yaşadığı her anın onu nasıl olgunlaştırdığını ve dönüştürdüğünü anladı. Yeni bir gün doğarken, hikaye huzurlu bir sonla taçlandı. Aydınlandı, çünkü karanlığın en koyu olduğu an, sabaha en yakın olan andı. Yol bitti ama yaşam sürdü."
        else -> ""
    }

    private fun getNovelDescriptiveParagraphs(num: Int, random: Random): List<String> {
        val pool = listOf(
            "Gecenin zifiri karanlığında, sadece uzaktan gelen baykuş sesi sessizliği bozuyordu. Ay ışığı, ağaçların arasından süzülerek yere garip gölgeler düşürdü. Zihnindeki karmaşa, dışarıdaki bu dinginlikle tezat oluşturuyordu. Her bir adımında yerdeki kuru dalların kırılma sesi yankılandı. Hiç kimse orada değildi, sadece hatıralar kaldı. Geçmişin hayaleti peşini bir an olsun bırakmadı.",
            "Soğuk bir rüzgar, paltosunun yakasından içeri sızdı ve ürpermesine neden oldu. Ellerini cebine sokup başını öne eğdi. Sokak lambalarının cılız ışığı altında, kimsesiz sokaklar daha da korkutucu görünüyordu. Kalbi, yaklaşan bilinmezliğin heyecanıyla hızla çarptı. Bir an durup arkasına baktı ama kimseyi göremedi. Sadece kendi nefesinin buharı vardı havada.",
            "Yıllar sonra o eve geri döndüğünde, her şeyin bıraktığı gibi kaldığını fark etti. Duvardaki saat çoktan durmuştu, mobilyaların üzerini kalın bir toz tabakası kaplamıştı. Hatıralar, birer birer zihninde canlandı; sanki o günler hiç geçmemiş gibiydi. Gözlerinden bir damla yaş süzülür ve tozlu zemine düştü. Geçmişin kokusu her yeri sarmıştı. Odadaki her nesne ona bir hikaye anlattı.",
            "Güneşin doğuşuyla birlikte, doğa yeniden uyanmaya başladı. Çiçeklerin üzerindeki çiy taneleri, ilk ışıklarla birlikte elmas gibi parladı. Kuşların cıvıltısı, ormanın derinliklerinde bir senfoniye dönüştü. İçinde, yeni bir güne başlamanın verdiği o tarifsiz huzuru hissetti. Her şey eskisi gibi değildi artık, ama umut vardı. Gökyüzü mavinin en açık tonuna büründü.",
            "Masanın üzerindeki eski mektubu tekrar okudu. Satır aralarındaki o gizli hüzün, her okuyuşunda kalbini biraz daha sızlattı. Yazılanlar, sadece kelimelerden ibaret değildi; bir ruhun son çığlığıydı sanki. Pencereyi açtı ve dışarıdaki taze havanın odaya dolmasına izin verdi. Rüzgar, kağıtları hafifçe uçuşturdu. Zamanın ne kadar acımasız olduğunu bir kez daha kavradı.",
            "Kasaba meydanındaki telaş, her zamanki gibiydi. İnsanlar birbirine çarparak geçiyor, kimse kimsenin yüzüne bakmıyordu. Bu yabancılık hissi, onu daha da yalnızlaştırdı. Kendi küçük dünyasına çekilip sadece izlemeyi tercih etti. Hayat, dışarıda bir nehir gibi akıp gidiyordu ama o sadece kıyıda duran bir seyirciydi. Kalabalığın içindeki o derin sessizlik canını yaktı.",
            "Denizin kokusu, rüzgarla birlikte yüzüne vurdu. Kıyıda durup uçsuz bucaksız maviliğe baktı. Dalgaların kıyıya vuruşu, ruhundaki fırtınayı dindirir gibiydi. Belki de aradığı cevap, bu sonsuzluğun içinde bir yerlerde saklıydı. Derin bir nefes alarak gözlerini kapattı. Suyun sesi, tüm dertlerini alıp götürdü. Engin deniz ona özgürlüğü fısıldadı.",
            "Fırtına dindiğinde, geriye sadece ağır bir sessizlik kaldı. Sokaklar su birikintileriyle dolmuş, ağaçların dalları yerlere serilmişti. Doğa, gücünü bir kez daha kanıtlamıştı. İnsan yapımı her şeyin ne kadar kırılgan olduğunu o an daha iyi anladı. Yavaşça yürümeye başladı, çamurlu yollar adımlarını zorlaştırıyordu. Gökyüzü yavaş yavaş griye döndü.",
            "Gölgelerin uzadığı o saatlerde, sessizlik daha da ağırlaştı. Kendi nefes alışverişini bile duyabiliyordu. Korku, yavaşça damarlarında dolaşmaya başladı. Ama geri dönmek için çok geçti artık. Önündeki o karanlık yolda ilerlemekten başka çaresi yoktu. Her gölge, sanki onu izleyen bir düşman gibiydi. Zihnindeki sesler dışarıdakilerden daha gürültülüydü.",
            "Eski bir kitabın sayfalarını çevirirken, arasına saklanmış kurumuş bir gül buldu. Bu gül, kim bilir hangi hatıranın, hangi sözün nişanesiydi? Geçmişin tozlu raflarında kaybolmak, bazen şimdiki zamanın acılarından kaçmak için en iyi yoldu. Kitabı kapattı ve göğsüne bastırdı. Kalbi, eski bir dostu görmüş gibi çarptı. Gülün kokusu gitmişti.",
            "Düşünceler, tıpkı denizin kıyıya vuran dalgaları gibi gelip gitti. Her bir dalga, beraberinde geçmişten bir anı ya da geleceğe dair bir kaygı getirdi. Zihnin bu bitmek bilmeyen mesaisi, insanın kendi varoluşunu sorgulamasına neden olan o kadim sessizliğin bir parçası oldu. Karanlıkta parlayan bir yıldız, ona yol gösterdi. Ruhundaki yük hafifledi.",
            "Zaman, bazen bir kum saati gibi yavaş ama kararlı aktı. Önemli olan, bu akış içinde insanın kendi duruşunu bozmadan ilerleyebilmesiydi. Zorluklar, sadece aşılmak için değil, aynı zamanda karakteri şekillendirmek için vardı. O, bu zorlukların içinden geçerek daha güçlü birine dönüştü. Artık hiçbir şey eskisi gibi değildi. Hayat ona yeni bir yüzünü gösterdi.",
            "Gözlerindeki kararlılık, karşısındaki engellerin ne kadar büyük olduğunun bir önemi olmadığını kanıtladı. Her adım, bilinmezliğe doğru atılan cesur bir hamleydi. Korku, cesaretin yokluğu değil, ona rağmen ilerleyebilme becerisiydi ve o, bu beceriyi ruhunun en derinlerinde taşıdı. Kapıyı açtı ve içeri girdi. Yeni bir dünya onu bekliyordu.",
            "Çevredeki sesler, hayatın o kendine has melodisini oluşturdu. Uzaktan gelen bir kuş sesi, rüzgarın yapraklar arasındaki fısıltısı ve toprağın kokusu... Hepsi birleşerek bu anın benzersizliğini perçinledi. Kelimelerin gücünü bir kez daha hissetti. Her şey bir bütünün parçasıydı ve o da bu bütünün içindeydi. Doğa ona en büyük sırlarını fısıldadı.",
            "Karakterin içsel diyaloğu, modern insanın yalnızlığını ve arayışını yansıtan bir ayna gibiydi. Kendi kendine sorduğu soruların cevapları, bazen en beklenmedik anlarda karşısına çıktı. Bu keşif süreci, yaşamın en kıymetli hazinesi oldu. Sonunda huzuru bulduğunu hissettiği o an, her şeye değdiğini anladı. Kendi sesini ilk kez duydu.",
            "Akşamın alacakaranlığı şehre çökerken, ışıklar birer birer yanmaya başladı. Pencerelerden sızan loş ışıklar, her evin içinde farklı bir hayatın, farklı bir dramın yaşandığını hatırlatıyordu. O ise sadece yürüdü; amacı yoktu, sadece gitmek istiyordu. Ayak sesleri ıssız kaldırımda yankılandı. Şehir ona hiç bu kadar yabancı gelmemişti.",
            "Elleri titriyordu ama vazgeçmedi. Kapının kolunu sıkıca kavradı ve ileri doğru itti. İçerideki loş ışıkta beliren o silüet, tüm korkularını bir anda dağıttı. Beklediği buydu, tüm bu yolculuk sadece bu an içindi. Yavaşça yaklaştı ve elini uzattı. Zaman, o saniyede donup kaldı. Göz göze geldiklerinde her şey anlamını buldu.",
            "Eski sokakların o kendine has kokusu burnuna doldu. Her köşede bir anı, her taşta bir hikaye vardı. Burada büyüdü, burada aşık oldu ve burada kaybetti. Şimdi ise geri döndü ama kendisi de o eski sokaklar gibi değişti. Yabancılaşma hissi, kalbini ince bir sızı gibi sızlattı ama bu sızı ona hala hayatta olduğunu hatırlattı.",
            "Gözlerini gökyüzüne çevirdi ve bulutların dansını izledi. Hayat da böyleydi; bazen kapalı, bazen güneşli. Önemli olan, o bulutların arkasındaki güneşin hala orada olduğunu bilmekti. Bir kuşun havalanışını izledi ve kendi içindeki kanatların da çırpınmaya başladığını hissetti. Ufka doğru yürüdü ve asla arkasına bakmadı.",
            "Şehrin gürültüsü, uzaklarda bir uğultu gibi kaldı. Burada, nehrin kenarında sadece suyun şırıltısı vardı. Toprağa uzandı ve gökyüzünü izledi. Modern hayatın tüm karmaşası, bu doğa harikası karşısında anlamını yitirdi. Kendini doğanın bir parçası gibi hissetti ve huzurla gözlerini yumdu. Her şey olması gerektiği gibiydi."
        )
        return pool.shuffled(random).take(15)
    }

    var books by mutableStateOf(allAvailableBooks.take(5))
    var favoriteBookIds by mutableStateOf(setOf<String>())
    var totalReadingMinutes by mutableStateOf(145L)
    var totalPagesRead by mutableStateOf(85)
    var finishedBookIds by mutableStateOf(setOf("tk_1", "tk_15", "dk_4", "p_1", "p_2"))
    var userReviews by mutableStateOf(listOf<Review>())
    var readingStreak by mutableIntStateOf(4)
    var weeklyActivity by mutableStateOf(listOf(40, 70, 30, 80, 50, 90, 20))

    fun addBook(book: Book) { if (!books.any { it.id == book.id }) { books = books + book } }
    fun removeBook(bookId: String) { books = books.filterNot { it.id == bookId } }
    fun toggleFavorite(bookId: String) {
        val newSet = favoriteBookIds.toMutableSet()
        if (newSet.contains(bookId)) newSet.remove(bookId) else newSet.add(bookId)
        favoriteBookIds = newSet
    }
    fun addReadingSession(minutes: Int, pages: Int) {
        totalReadingMinutes += minutes
        totalPagesRead += pages
        val calendar = Calendar.getInstance()
        val index = (calendar.get(Calendar.DAY_OF_WEEK) + 5) % 7
        val newList = weeklyActivity.toMutableList()
        newList[index] += minutes
        weeklyActivity = newList
    }
}

interface AppStrings {
    val library: String; val browse: String; val stats: String; val settings: String
    val account: String; val favorites: String; val reviews: String; val notifications: String
    val application: String; val readingSettings: String; val soundSettings: String; val language: String
    val support: String; val helpCenter: String; val privacyPolicy: String; val about: String
    val save: String; val cancel: String; val name: String; val email: String
    val searchBooks: String; val voiceMale: String; val voiceFemale: String
    val selectLanguage: String; val logout: String; val fontSize: String; val ttsRate: String
    val ttsPitch: String; val readerThemeLight: String; val readerThemeDark: String
    val ttsStopped: String; val insufficientCoins: String; val continueReading: String
    val unlockWithCoins: String; val bookUnlocked: String; val all: String
    val noBooksToAdd: String; val noBooksInLibrary: String; val noResults: String
    val voiceSelection: String; val lineHeight: String; val profileUpdated: String
    val chapter: String
}

object TurkishStrings : AppStrings {
    override val library = "Kütüphane"; override val browse = "Keşfet"; override val stats = "İstatistik"; override val settings = "Ayarlar"
    override val account = "Hesap"; override val favorites = "Favoriler"; override val reviews = "Değerlendirmeler"; override val notifications = "Bildirimler"
    override val application = "Uygulama"; override val readingSettings = "Okuma Ayarları"; override val soundSettings = "Ses Ayarları"; override val language = "Dil"
    override val support = "Destek"; override val helpCenter = "Yardım Merkezi"; override val privacyPolicy = "Gizlilik Politikası"; override val about = "Hakkında"
    override val save = "Kaydet"; override val cancel = "İptal"; override val name = "Ad"; override val email = "E-posta"
    override val searchBooks = "Kitap ara..."; override val voiceMale = "Erkek"; override val voiceFemale = "Kadın"
    override val selectLanguage = "Dil Seçin"; override val logout = "Oturumu Kapat"; override val fontSize = "Yazı Boyutu"
    override val ttsRate = "Konuşma Hızı"; override val ttsPitch = "Ses Tonu"; override val readerThemeLight = "Beyaz"
    override val readerThemeDark = "Koyu"; override val ttsStopped = "Sesli okuma durduruldu"; override val insufficientCoins = "Yetersiz Jeton"
    override val continueReading = "Okumaya Devam Et"; override val unlockWithCoins = "Jeton ile Aç"; override val bookUnlocked = "Bölüm açıldı"
    override val all = "Tümü"; override val noBooksToAdd = "Eklenecek yeni kitap yok."; override val noBooksInLibrary = "Henüz kitap eklenmemiş"
    override val noResults = "Sonuç bulunamadı"; override val voiceSelection = "Ses Seçimi"; override val lineHeight = "Satır Aralığı"
    override val profileUpdated = "Profil güncellendi"; override val chapter = "Bölüm"
}

object EnglishStrings : AppStrings {
    override val library = "Library"; override val browse = "Browse"; override val stats = "Stats"; override val settings = "Settings"
    override val account = "Account"; override val favorites = "Favorites"; override val reviews = "Reviews"; override val notifications = "Notifications"
    override val application = "Application"; override val readingSettings = "Reading Settings"; override val soundSettings = "Sound Settings"; override val language = "Language"
    override val support = "Support"; override val helpCenter = "Help Center"; override val privacyPolicy = "Privacy Policy"; override val about = "About"
    override val save = "Save"; override val cancel = "Cancel"; override val name = "Name"; override val email = "Email"
    override val searchBooks = "Search books..."; override val voiceMale = "Male"; override val voiceFemale = "Female"
    override val selectLanguage = "Select Language"; override val logout = "Log Out"; override val fontSize = "Font Size"
    override val ttsRate = "Speech Rate"; override val ttsPitch = "Pitch"
    override val readerThemeLight = "Light"; override val readerThemeDark = "Dark"
    override val ttsStopped = "Text-to-speech stopped"; override val insufficientCoins = "Insufficient Coins"
    override val continueReading = "Continue Reading"; override val unlockWithCoins = "Unlock with Coins"
    override val bookUnlocked = "Chapter unlocked"; override val all = "All"
    override val noBooksToAdd = "No new books to add."; override val noBooksInLibrary = "No books added yet"
    override val noResults = "No results found"; override val voiceSelection = "Voice Selection"
    override val lineHeight = "Line Height"; override val profileUpdated = "Profile updated"; override val chapter = "Chapter"
}

object DeutschStrings : AppStrings {
    override val library = "Bibliothek"; override val browse = "Entdecken"; override val stats = "Statistiken"; override val settings = "Einstellungen"
    override val account = "Konto"; override val favorites = "Favoriten"; override val reviews = "Bewertungen"; override val notifications = "Benachrichtigungen"
    override val application = "Anwendung"; override val readingSettings = "Lese-Einstellungen"; override val soundSettings = "Ton-Einstellungen"; override val language = "Sprache"
    override val support = "Unterstützung"; override val helpCenter = "Hilfezentrum"; override val privacyPolicy = "Datenschutz"; override val about = "Über uns"
    override val save = "Speichern"; override val cancel = "Abbrechen"; override val name = "Name"; override val email = "E-Mail"
    override val searchBooks = "Bücher suchen..."; override val voiceMale = "Männlich"; override val voiceFemale = "Weiblich"
    override val selectLanguage = "Sprache wählen"; override val logout = "Abmelden"; override val fontSize = "Schriftgröße"
    override val ttsRate = "Sprechgeschwindigkeit"; override val ttsPitch = "Tonhöhe"; override val readerThemeLight = "Hell"
    override val readerThemeDark = "Dunkel"; override val ttsStopped = "Sprachausgabe gestoppt"; override val insufficientCoins = "Ungenügende Münzen"
    override val continueReading = "Weiterlesen"; override val unlockWithCoins = "Mit Münzen freischalten"; override val bookUnlocked = "Kapitel freigeschaltet"
    override val all = "Alle"; override val noBooksToAdd = "Keine neuen Bücher hinzuzufügen."; override val noBooksInLibrary = "Noch keine Bücher hinzugefügt"
    override val noResults = "Keine Ergebnisse gefunden"; override val voiceSelection = "Sprachwahl"; override val lineHeight = "Zeilenabstand"
    override val profileUpdated = "Profil aktualisiert"; override val chapter = "Kapitel"
}

object FrenchStrings : AppStrings {
    override val library = "Bibliothèque"; override val browse = "Explorer"; override val stats = "Stats"; override val settings = "Paramètres"
    override val account = "Compte"; override val favorites = "Favoris"; override val reviews = "Avis"; override val notifications = "Notifications"
    override val application = "Application"; override val readingSettings = "Paramètres de lecture"; override val soundSettings = "Paramètres audio"; override val language = "Langue"
    override val support = "Assistance"; override val helpCenter = "Centre d'aide"; override val privacyPolicy = "Confidentialité"; override val about = "À propos"
    override val save = "Enregistrer"; override val cancel = "Annuler"; override val name = "Nom"; override val email = "E-mail"
    override val searchBooks = "Rechercher des livres..."; override val voiceMale = "Homme"; override val voiceFemale = "Femme"
    override val selectLanguage = "Choisir la langue"; override val logout = "Déconnexion"; override val fontSize = "Taille de police"
    override val ttsRate = "Vitesse de lecture"; override val ttsPitch = "Hauteur de ton"; override val readerThemeLight = "Clair"
    override val readerThemeDark = "Sombre"; override val ttsStopped = "Synthèse vocale arrêtée"; override val insufficientCoins = "Pièces insuffisantes"
    override val continueReading = "Continuer la lecture"; override val unlockWithCoins = "Débloquer avec des pièces"; override val bookUnlocked = "Chapitre débloqué"
    override val all = "Tout"; override val noBooksToAdd = "Aucun nouveau livre à ajouter."; override val noBooksInLibrary = "Aucun livre ajouté pour le moment"
    override val noResults = "Aucun résultat trouvé"; override val voiceSelection = "Sélection de la voix"; override val lineHeight = "Interligne"
    override val profileUpdated = "Profil mis à jour"; override val chapter = "Chapitre"
}
