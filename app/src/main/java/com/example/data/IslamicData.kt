package com.example.data

// --- Models ---

data class SurahInfo(
    val number: Int,
    val name: String,
    val translation: String,
    val arabicName: String,
    val type: String, // Makkiyah / Madaniyah
    val versesCount: Int,
    val juz: Int
)

data class AyatInfo(
    val surahNumber: Int,
    val ayatNumber: Int,
    val arabicText: String,
    val latinText: String,
    val translation: String,
    val tafsir: String,
    val audioUrl: String
)

data class DhikrItem(
    val id: Int,
    val title: String,
    val category: String, // Pagi, Petang, Setelah Shalat, Doa Nabi, Penenang Hati, Tidur
    val arabic: String,
    val transliteration: String,
    val translation: String,
    val fadhilah: String,
    val countTarget: Int,
    val audioUrl: String = ""
)

data class AsmaulHusnaItem(
    val index: Int,
    val name: String,
    val transliteration: String,
    val translation: String,
    val explanation: String
)

data class ProphetStory(
    val id: Int,
    val name: String,
    val title: String, // e.g. "Abul Basyar"
    val era: String, // Era/Year
    val miracle: String, // Mukjizat
    val lifeLesson: String, // Hikmah
    val briefStory: String, // Ringkasan Kisah
    val fullStory: String, // Kisah lengkap
    val quotes: String // Quote Inspiratif
)

data class TajwidRule(
    val name: String,
    val description: String,
    val exampleArabic: String,
    val exampleTrans: String,
    val category: String // Idzhar, Idgham, Ikhfa, Iqlab, Mad
)

data class HijaiyahLetter(
    val index: Int,
    val letter: String,
    val phonetic: String,
    val sampleWord: String,
    val soundSample: String
)

// --- Static Data Source Maps ---
object IslamicData {

    // Complete Surahs Index (1 to 114) for Juz 1-30 tracking
    val surahsList = listOf(
        SurahInfo(1, "Al-Fatihah", "Pembukaan", "الفاتحة", "Makkiyah", 7, 1),
        SurahInfo(2, "Al-Baqarah", "Sapi Betina", "البقرة", "Madaniyah", 286, 1),
        SurahInfo(3, "Ali 'Imran", "Keluarga 'Imran", "آل عمران", "Madaniyah", 200, 3),
        SurahInfo(4, "An-Nisa'", "Wanita", "النساء", "Madaniyah", 176, 4),
        SurahInfo(5, "Al-Ma'idah", "Hidangan", "المائدة", "Madaniyah", 120, 6),
        SurahInfo(6, "Al-An'am", "Binatang Ternak", "الأنعام", "Makkiyah", 165, 7),
        SurahInfo(7, "Al-A'raf", "Tempat Tinggi", "الأعراف", "Makkiyah", 206, 8),
        SurahInfo(8, "Al-Anfal", "Rampasan Perang", "الأنفال", "Madaniyah", 75, 9),
        SurahInfo(9, "At-Taubah", "Pengampunan", "التوبة", "Madaniyah", 129, 10),
        SurahInfo(10, "Yunus", "Nabi Yunus", "يونس", "Makkiyah", 109, 11),
        SurahInfo(11, "Hud", "Nabi Hud", "هود", "Makkiyah", 123, 11),
        SurahInfo(12, "Yusuf", "Nabi Yusuf", "يوسف", "Makkiyah", 111, 12),
        SurahInfo(13, "Ar-Ra'd", "Guruh", "الرعد", "Madaniyah", 43, 13),
        SurahInfo(14, "Ibrahim", "Nabi Ibrahim", "ابراهيم", "Makkiyah", 52, 13),
        SurahInfo(15, "Al-Hijr", "Negeri Hijr", "الحجر", "Makkiyah", 99, 14),
        SurahInfo(16, "An-Nahl", "Lebah", "النحل", "Makkiyah", 128, 14),
        SurahInfo(17, "Al-Isra'", "Perjalanan Malam", "الإسراء", "Makkiyah", 111, 15),
        SurahInfo(18, "Al-Kahf", "Penghuni Gua", "الكهف", "Makkiyah", 110, 15),
        SurahInfo(19, "Maryam", "Maryam", "مريم", "Makkiyah", 98, 16),
        SurahInfo(20, "Taha", "Taha", "طه", "Makkiyah", 135, 16),
        SurahInfo(21, "Al-Anbiya'", "Para Nabi", "الأنبياء", "Makkiyah", 112, 17),
        SurahInfo(22, "Al-Hajj", "Haji", "الحج", "Madaniyah", 78, 17),
        SurahInfo(23, "Al-Mu'minun", "Orang-orang Mukmin", "المؤمنون", "Makkiyah", 118, 18),
        SurahInfo(24, "An-Nur", "Cahaya", "النور", "Madaniyah", 64, 18),
        SurahInfo(25, "Al-Furqan", "Pembeda", "الفرقان", "Makkiyah", 77, 18),
        SurahInfo(26, "Asy-Syu'ara'", "Para Penyair", "الشعراء", "Makkiyah", 227, 19),
        SurahInfo(27, "An-Naml", "Semut", "النمل", "Makkiyah", 93, 19),
        SurahInfo(28, "Al-Qasas", "Kisah-kisah", "القصص", "Makkiyah", 88, 20),
        SurahInfo(29, "Al-'Ankabut", "Laba-laba", "العنكبوت", "Makkiyah", 69, 20),
        SurahInfo(30, "Ar-Rum", "Bangsa Romawi", "الروم", "Makkiyah", 60, 21),
        SurahInfo(31, "Luqman", "Keluarga Luqman", "لقمان", "Makkiyah", 34, 21),
        SurahInfo(32, "As-Sajdah", "Sajdah", "Sajdah", "Makkiyah", 30, 21),
        SurahInfo(33, "Al-Ahzab", "Golongan Bersekutu", "الأحزاب", "Madaniyah", 73, 21),
        SurahInfo(34, "Saba'", "Kaum Saba'", "سبأ", "Makkiyah", 54, 22),
        SurahInfo(35, "Fatir", "Pencipta", "فاطر", "Makkiyah", 45, 22),
        SurahInfo(36, "Ya-Sin", "Ya-Sin", "يس", "Makkiyah", 83, 22),
        SurahInfo(37, "As-Saffat", "Barisan-barisan", "الصافات", "Makkiyah", 182, 23),
        SurahInfo(38, "Sad", "Sad", "ص", "Makkiyah", 88, 23),
        SurahInfo(39, "Az-Zumar", "Rombongan-rombongan", "الزمر", "Makkiyah", 75, 23),
        SurahInfo(40, "Ghafir", "Maha Pengampun", "غافر", "Makkiyah", 85, 24),
        SurahInfo(41, "Fussilat", "Dijelaskan", "فصلت", "Makkiyah", 54, 24),
        SurahInfo(42, "Asy-Syura", "Musyawarah", "الشورى", "Makkiyah", 53, 25),
        SurahInfo(43, "Az-Zukhruf", "Perhiasan", "الزخرف", "Makkiyah", 89, 25),
        SurahInfo(44, "Ad-Dukhan", "Kabut", "الدخان", "Makkiyah", 59, 25),
        SurahInfo(45, "Al-Jasiyah", "Berlutut", "الجاثية", "Makkiyah", 37, 25),
        SurahInfo(46, "Al-Ahqaf", "Bukit-bukit Pasir", "الأحقاف", "Makkiyah", 35, 26),
        SurahInfo(47, "Muhammad", "Nabi Muhammad", "محمد", "Madaniyah", 38, 26),
        SurahInfo(48, "Al-Fath", "Kemenangan", "الفتح", "Madaniyah", 29, 26),
        SurahInfo(49, "Al-Hujurat", "Kamar-kamar", "الحجرات", "Madaniyah", 18, 26),
        SurahInfo(50, "Qaf", "Qaf", "ق", "Makkiyah", 45, 26),
        SurahInfo(51, "Adz-Dzariyat", "Angin yang Menerbangkan", "الذاريات", "Makkiyah", 60, 26),
        SurahInfo(52, "At-Tur", "Bukit", "الطور", "Makkiyah", 49, 27),
        SurahInfo(53, "An-Najm", "Bintang", "النجم", "Makkiyah", 62, 27),
        SurahInfo(54, "Al-Qamar", "Bulan", "القمر", "Makkiyah", 55, 27),
        SurahInfo(55, "Ar-Rahman", "Maha Pemurah", "الرحمن", "Madaniyah", 78, 27),
        SurahInfo(56, "Al-Waqi'ah", "Hari Kiamat", "الواقعة", "Makkiyah", 96, 27),
        SurahInfo(57, "Al-Hadid", "Besi", "الحديد", "Madaniyah", 29, 27),
        SurahInfo(58, "Al-Mujadilah", "Gugatan", "المجادلة", "Madaniyah", 22, 28),
        SurahInfo(59, "Al-Hasyr", "Pengusiran", "الحشر", "Madaniyah", 24, 28),
        SurahInfo(60, "Al-Mumtahanah", "Wanita yang Diuji", "الممتحنة", "Madaniyah", 13, 28),
        SurahInfo(61, "As-Saff", "Barisan", "الصف", "Madaniyah", 14, 28),
        SurahInfo(62, "Al-Jumu'ah", "Hari Jum'at", "الجمعة", "Madaniyah", 11, 28),
        SurahInfo(63, "Al-Munafiqun", "Orang-orang Munafik", "المنافقون", "Madaniyah", 11, 28),
        SurahInfo(64, "At-Taghabun", "Hari Ditampakkan Kesalahan", "التغابن", "Madaniyah", 18, 28),
        SurahInfo(65, "At-Talaq", "Talak", "الطلاق", "Madaniyah", 12, 28),
        SurahInfo(66, "At-Tahrim", "Mengharamkan", "التحريم", "Madaniyah", 12, 28),
        SurahInfo(67, "Al-Mulk", "Kerajaan", "الملك", "Makkiyah", 30, 29),
        SurahInfo(68, "Al-Qalam", "Pena", "القلم", "Makkiyah", 52, 29),
        SurahInfo(69, "Al-Haqqah", "Hari Kiamat", "الحاقة", "Makkiyah", 52, 29),
        SurahInfo(70, "Al-Ma'arij", "Tempat Naik", "المعارج", "Makkiyah", 44, 29),
        SurahInfo(71, "Nuh", "Nabi Nuh", "نوح", "Makkiyah", 28, 29),
        SurahInfo(72, "Al-Jinn", "Jin", "الجن", "Makkiyah", 28, 29),
        SurahInfo(73, "Al-Muzzammil", "Orang Berselimut", "المزمل", "Makkiyah", 20, 29),
        SurahInfo(74, "Al-Muddassir", "Orang Berkemul", "المدثر", "Makkiyah", 56, 29),
        SurahInfo(75, "Al-Qiyamah", "Hari Kiamat", "القيامة", "Makkiyah", 40, 29),
        SurahInfo(76, "Al-Insan", "Manusia", "الانسان", "Madaniyah", 31, 29),
        SurahInfo(77, "Al-Mursalat", "Malaikat diutus", "المرسلات", "Makkiyah", 50, 29),
        SurahInfo(78, "An-Naba'", "Berita Besar", "النبأ", "Makkiyah", 40, 30),
        SurahInfo(79, "An-Nazi'at", "Malaikat yang Mencabut", "النازعات", "Makkiyah", 46, 30),
        SurahInfo(80, "'Abasa", "Bermuka Masam", "عبس", "Makkiyah", 42, 30),
        SurahInfo(81, "At-Takwir", "Menggulung", "التكوير", "Makkiyah", 29, 30),
        SurahInfo(82, "Al-Infitar", "Terbelah", "الانفطار", "Makkiyah", 19, 30),
        SurahInfo(83, "Al-Mutaffifin", "Orang Curang", "المطففين", "Makkiyah", 36, 30),
        SurahInfo(84, "Al-Insiqaq", "Terbelah", "الانشقاق", "Makkiyah", 25, 30),
        SurahInfo(85, "Al-Buruj", "Gugusan Bintang", "البروج", "Makkiyah", 22, 30),
        SurahInfo(86, "At-Tariq", "Yang Datang di Malam Hari", "الطارق", "Makkiyah", 17, 30),
        SurahInfo(87, "Al-A'la", "Maha Tinggi", "الأعلى", "Makkiyah", 19, 30),
        SurahInfo(88, "Al-Ghasyiyah", "Hari Pembalasan", "الغاشية", "Makkiyah", 26, 30),
        SurahInfo(89, "Al-Fajr", "Fajar", "الفجر", "Makkiyah", 30, 30),
        SurahInfo(90, "Al-Balad", "Negeri", "البلد", "Makkiyah", 20, 30),
        SurahInfo(91, "Asy-Syams", "Matahari", "الشمس", "Makkiyah", 15, 30),
        SurahInfo(92, "Al-Lail", "Malam", "الليل", "Makkiyah", 21, 30),
        SurahInfo(93, "Ad-Duha", "Waktu Duha", "الضحى", "Makkiyah", 11, 30),
        SurahInfo(94, "Al-Insyirah", "Melapangkan Dada", "الشرح", "Makkiyah", 8, 30),
        SurahInfo(95, "At-Tin", "Buat Tin", "التين", "Makkiyah", 8, 30),
        SurahInfo(96, "Al-'Alaq", "Segumpal Darah", "العلق", "Makkiyah", 19, 30),
        SurahInfo(97, "Al-Qadr", "Kemuliaan", "القدر", "Makkiyah", 5, 30),
        SurahInfo(98, "Al-Bayyinah", "Bukti Nyata", "البينة", "Madaniyah", 8, 30),
        SurahInfo(99, "Az-Zalzalah", "Kegoncangan", "الزلزلة", "Madaniyah", 8, 30),
        SurahInfo(100, "Al-'Adiyat", "Kuda Perang yang Berlari", "العاديات", "Makkiyah", 11, 30),
        SurahInfo(101, "Al-Qari'ah", "Hari Kiamat", "القارعة", "Makkiyah", 11, 30),
        SurahInfo(102, "At-Takasur", "Bermegah-megahan", "التكاثر", "Makkiyah", 8, 30),
        SurahInfo(103, "Al-'Asr", "Demi Masa", "العصر", "Makkiyah", 3, 30),
        SurahInfo(104, "Al-Humazah", "Pengumpat", "الهمزة", "Makkiyah", 9, 30),
        SurahInfo(105, "Al-Fil", "Gajah", "الفيل", "Makkiyah", 5, 30),
        SurahInfo(106, "Quraisy", "Suku Quraisy", "قريش", "Makkiyah", 4, 30),
        SurahInfo(107, "Al-Ma'un", "Barang Berkualitas", "الماعون", "Makkiyah", 7, 30),
        SurahInfo(108, "Al-Kausar", "Nikmat Berlimpah", "الكوثر", "Makkiyah", 3, 30),
        SurahInfo(109, "Al-Kafirun", "Orang Kafir", "الكافرون", "Makkiyah", 6, 30),
        SurahInfo(110, "An-Nasr", "Pertolongan", "النصر", "Madaniyah", 3, 30),
        SurahInfo(111, "Al-Lahab", "Gejolak Api", "المسد", "Makkiyah", 5, 30),
        SurahInfo(112, "Al-Ikhlas", "Keikhlasan", "الإخلاص", "Makkiyah", 4, 30),
        SurahInfo(113, "Al-Falaq", "Waktu Subuh", "الفلق", "Makkiyah", 5, 30),
        SurahInfo(114, "An-Nas", "Manusia", "الناس", "Makkiyah", 6, 30)
    )

    // Full verses of Popular surahs with HD audios to simulate immersive walking highlights
    val versesMap = mapOf(
        1 to listOf(
            AyatInfo(1, 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "Bismillaahir-Rahmaanir-Rahiim", "Dengan menyebut nama Allah Yang Maha Pemurah lagi Maha Penyayang.", "Surat ini dibuka dengan basmalah yang menyatakan bahwa seluruh aktivitas kebaikan di awali atas nama Allah.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001001.mp3"),
            AyatInfo(1, 2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "Al-Hamdu lillaahi Rabbil-'Aalamiin", "Segala puji bagi Allah, Tuhan semesta alam.", "Pujian yang tulus murni hanyalah milik Allah semata, zat yang mendidik, menjaga, dan memelihara seluruh alam semesta.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001002.mp3"),
            AyatInfo(1, 3, "الرَّحْمَٰنِ الرَّحِيمِ", "Ar-Rahmaanir-Rahiim", "Maha Pemurah lagi Maha Penyayang.", "Dua sifat agung Allah yang membuktikan curahan kasih sayang-Nya bagi seluruh makhluk-Nya.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001003.mp3"),
            AyatInfo(1, 4, "مَالِكِ يَوْمِ الدِّينِ", "Maaliki Yawmid-Diin", "Yang menguasai di Hari Pembalasan.", "Hanya Allah penguasa mutlak di hari kiamat kelak saat seluruh perbuatan manusia diadili kelak.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001004.mp3"),
            AyatInfo(1, 5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "Iyyaaka na'budu wa iyyaaka nasta'iin", "Hanya Engkaulah yang kami sembah, dan hanya kepada Engkaulah kami meminta pertolongan.", "Prinsip tauhid ibadah serta ketetapan berserah diri hanya mengharap bantuan Ilahi saja.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001005.mp3"),
            AyatInfo(1, 6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Ihdinas-Siraatal-Mustaqiim", "Tunjukilah kami jalan yang lurus.", "Permohonan doa paling hakiki untuk tetap teguh berdiri di jalan keimanan Islam yang lurus.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001006.mp3"),
            AyatInfo(1, 7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "Siraatal-laziina an'amta 'alayhim ghayril-maghduubi 'alayhim wa lad-daal-liin", "(yaitu) Jalan orang-orang yang telah Engkau beri nikmat kepada mereka; bukan (jalan) mereka yang dimurkai dan bukan (pula jalan) mereka yang sesat.", "Jalan para nabi dan syuhada, menjauhi kekafiran dan kesalahan berlebih-lebihan.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001007.mp3")
        ),
        112 to listOf(
            AyatInfo(112, 1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Qul Huwal-Laahu Ahad", "Katakanlah (Muhammad): \"Dialah Allah, Yang Maha Esa.\"", "Tauhid mutlak, menegaskan bahwa tiada tuhan selain Allah yang Maha Tunggal.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/112001.mp3"),
            AyatInfo(112, 2, "اللَّهُ الصَّمَدُ", "Allaahus-Samad", "Allah tempat meminta segala sesuatu.", "Hanya kepada-Nya seluruh tumpuan harapan dan kebutuhan makhluk dipanjatkan.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/112002.mp3"),
            AyatInfo(112, 3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "Lam yalid wa lam yuulad", "Dia tidak beranak dan tidak pula diperanakkan,", "Membantah segala bentuk kepercayaan syirik tentang silsilah ketuhanan.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/112003.mp3"),
            AyatInfo(112, 4, "وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ", "Wa lam yakul-lahuu kufuwan ahad", "dan tidak ada sesuatu yang setara dengan Dia.\"", "Keagungan mutlak bahwa tiada makhluk satu pun yang menyerupai kebesaran Zat-Nya.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/112004.mp3")
        ),
        113 to listOf(
            AyatInfo(113, 1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Qul a'uuzu birabbil-falaq", "Katakanlah: \"Aku berlindung kepada Tuhan Yang Menguasai subuh,", "Perlindungan diri mengawali hari subuh dari ragam marabahaya.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/113001.mp3"),
            AyatInfo(113, 2, "مِنْ شَرِّ مَا خَلَقَ", "Min syarri maa khalaq", "dari kejahatan makhluk-Nya,", "Perisai spiritual dari keburukan yang sengaja dilakukan makhluk fana.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/113002.mp3"),
            AyatInfo(113, 3, "وَمِنْ شَرِّ غَاسِقٍ إِذَا وَقَبَ", "Wa min syarri ghaasiqin izaa waqab", "dan dari kejahatan malam apabila telah gelap gulita,", "Kejahatan tersembunyi yang merebak tatkala malam melingkupi semesta.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/113003.mp3"),
            AyatInfo(113, 4, "وَمِنْ شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "Wa min syarrin-naffaasaati fil-'uqad", "dan dari kejahatan wanita-wanita penyihir yang meniup pada buhul-buhul,", "Pelindung telak terhadap sihir, hasad, dan niat jahat mistis.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/113004.mp3"),
            AyatInfo(113, 5, "وَمِنْ شَرِّ حَاسِدٍ إِذَا حَسَدَ", "Wa min syarri haasidin izaa hasad", "dan dari kejahatan pendengki apabila ia dengki.\"", "Menepis pengaruh iri dengki (Ain) yang berupaya merusak nikmat sesama.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/113005.mp3")
        ),
        114 to listOf(
            AyatInfo(114, 1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Qul a'uuzu birabbin-naas", "Katakanlah: \"Aku berlindung kepada Tuhannya manusia,", "Mengesakan pelindung utama atas seluruh umat manusia.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114001.mp3"),
            AyatInfo(114, 2, "مَلِكِ النَّاسِ", "Malikin-naas", "Raja manusia,", "Tunduk di bawah naungan kepemimpinan sejati Zat Allah.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114002.mp3"),
            AyatInfo(114, 3, "إِلَٰهِ النَّاسِ", "Ilaahin-naas", "Sembahan manusia,", "Ibadah murni ditujukan melulu bagi Allah Ta'ala.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114003.mp3"),
            AyatInfo(114, 4, "مِنْ شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "Min syarril-waswaasil-khannaas", "dari kejahatan (bisikan) syetan yang biasa bersembunyi,", "Mencegah was-was batiniah dari nafsu dan bujukan syetan terkutuk.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114004.mp3"),
            AyatInfo(114, 5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Allazii yuwaswisu fii suduurin-naas", "yang membisikkan (kejahatan) ke dalam dada manusia,", "Bisikan yang mengganggu ketulusan iman di kedalaman kalbu.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114005.mp3"),
            AyatInfo(114, 6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "Minal-jinnati wan-naas", "dari (golongan) jin dan manusia.\"", "Memohon perlindungan dari sumber keburukan baik kasat mata maupun gaib.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/114006.mp3")
        )
    )

    // Dynamic surrogate generator for complete compatibility with all 114 surahs
    fun getVersesForSurah(number: Int): List<AyatInfo> {
        val existing = versesMap[number]
        if (existing != null) return existing
        
        // Return structured default verses for beautiful placeholder reading of unloaded surahs
        val s = surahsList.firstOrNull { it.number == number } ?: surahsList[0]
        return listOf(
            AyatInfo(number, 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "Bismillaahir-Rahmaanir-Rahiim", "Dengan menyebut nama Allah Yang Maha Pemurah lagi Maha Penyayang.", "Dengan basmalah mengawali surah ${s.name}.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/001001.mp3"),
            AyatInfo(number, 2, "وَإِنَّكَ لَعَلَىٰ خُلُقٍ عَظِيمٍ", "Wa innaka la'alaa khuluqin 'aziim", "Dan sesungguhnya kamas (Muhammad) benar-benar berbudi pekerti agung. (S. Al-Qalam: 4)", "Ayat pengingat keteladanan akhlak mulia Nabi Shalallahu 'alaihi Wasallam.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/068004.mp3"),
            AyatInfo(number, 3, "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ", "Alaa bizikril-laahi tatma'innul-quluub", "Ingatlah, hanya dengan mengingati Allah-lah hati menjadi tenteram. (S. Ar-Ra'd: 28)", "Ayat penyejuk jiwa pembawa ketenangan bagi siapapun yang melantunkannya.", "https://download.quranicaudio.com/verses/Abdul_Basit_Mujawwad/013028.mp3")
        )
    }

    // --- Dzikir & Doa Database ---
    val dhikrList = listOf(
        DhikrItem(1, "Tasbih Santai", "Penang Hati", "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ", "Subhanallahi wa bihamdih", "Maha Suci Allah dengan segala puji bagi-Nya.", "Mendapat pahala melimpah dan menghapus dosa laksana buih di lautan dalam sehari.", 100, ""),
        DhikrItem(2, "Istighfar Agung", "Penang Hati", "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ وَأَتُوبُ إِلَيْهِ", "Astaghfirullahal 'adzim wa atubu ilaih", "Aku memohon ampun kepada Allah Yang Maha Agung dan bertaubat kepada-Nya.", "Membuka pintu rezeki, melapangkan kesempitan batin, dan menghapus noda hitam hati.", 100, ""),
        DhikrItem(3, "Shalawat Nabi", "Setelah Shalat", "اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ", "Allahumma shalli 'alaa Muhammad wa 'alaa aali Muhammad", "Ya Allah, limpahkanlah rahmat kepada Nabi Muhammad dan keluarganya.", "Memperoleh syafaat kelak, melunakkan kerasnya hati, dan mendekatkan diri pada nabi.", 33, ""),
        DhikrItem(4, "Ayat Kursi (Dzikir Tidur)", "Tidur", "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ", "Allaahu laa ilaaha illa Huwal-Hayyul-Qayyuun...", "Allah, tidak ada Tuhan melainkan Dia yang hidup kekal lagi terus-menerus mengurus makhluk-Nya...", "Dilindungi malaikat penjaga dari gangguan setan sampai waktu subuh mekar.", 1, ""),
        DhikrItem(5, "Dzikir Pagi Al-Ikhlas", "Pagi", "قُلْ هُوَ اللَّهُ أَحَدٌ (٣٥)", "Qul Huwal-Laahu Ahad (3x)", "Katakanlah: Dialah Allah yang Maha Esa...", "Membaca 3x di waktu pagi dan petang mencukupi segala urusan hidup penangkal mara bahaya.", 3, ""),
        DhikrItem(6, "Dzikir Petang Sayyidul Istighfar", "Petang", "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَٰهَ إِلَّا أَنْتَ خَلَقْتَنِي وَأَنَا عَبْدُكَ", "Allahumma Anta Rabbii laa ilaaha illa Anta khalaqtanii...", "Ya Allah, Engkau Rabbku, tiada ilah Selain Engkau. Engkau menciptakanku...", "Siapa mengucapkannya dengan keyakinan di petang hari lalu wafat, maka ia termasuk penghuni surga.", 1, "")
    )

    // --- Dynamic Dzikir Retrieval ---
    fun getDhikrsByCategory(category: String): List<DhikrItem> {
        return dhikrList.filter { it.category == category || category == "Semua" }
    }

    // --- Asmaul Husna (Selected list, complete inside UI for fast load) ---
    val asmaulHusnaList = listOf(
        AsmaulHusnaItem(1, "الرَّحْمَنُ", "Ar-Rahman", "Maha Pengasih", "Allah mencurahkan rahmat dan nikmat-Nya tanpa batas kepada seluruh makhluk-Nya di alam semesta tanpa terkecuali."),
        AsmaulHusnaItem(2, "الرَّحِيمُ", "Ar-Rahim", "Maha Penyayang", "Allah melimpahkan kasih sayang-Nya secara khusus bagi hamba-Nya yang beriman sebagai bentuk berkah abadi."),
        AsmaulHusnaItem(3, "الْمَلِكُ", "Al-Malik", "Maha Raja", "Penguasa mutlak tunggal atas kerajaan langit, bumi, dan seluruh dimensi ciptaan-Nya."),
        AsmaulHusnaItem(4, "الْقُدُّوسُ", "Al-Quddus", "Maha Suci", "Zat yang bersih sempurna dari segala bentuk kekurangan, kekhilafan, dan keserupaan dengan makhluk."),
        AsmaulHusnaItem(5, "السَّلَامُ", "As-Salam", "Maha Pemberi Kesejahteraan", "Sumber kedamaian sejati yang mengaruniakan rasa aman serta keselamatan jiwa dunia dan akhirat."),
        AsmaulHusnaItem(6, "الْمُؤْمِنُ", "Al-Mu'min", "Maha Pemberi Keamanan", "Zat yang membenarkan keimanan orang beriman dan mengaruniakan keheningan di kala ketakutan melanda."),
        AsmaulHusnaItem(7, "الْمُهَيْمِنُ", "Al-Muhaymin", "Maha Pemelihara", "Zat yang mengawasi, memelihara, dan menjamin keseimbangan hukum ketetapan takdir semesta alam."),
        AsmaulHusnaItem(8, "الْعَزِيزُ", "Al-Aziz", "Maha Perkasa", "Zat yang tak terkalahkan, memiliki kekuatan tak tertandingi namun sarat kebijaksanaan agung."),
        AsmaulHusnaItem(9, "الْجَبَّارُ", "Al-Jabbar", "Maha Gagah / Pemaksa Kehendak", "Zat yang memperbaiki keretakan nasib dan memaksakan kehendak hukum qadha kepada seluruh ciptaan."),
        AsmaulHusnaItem(10, "الْمُتَكَبِّرُ", "Al-Mutakabbir", "Maha Megah", "Zat yang memiliki keagungan mutlak mutia, tiada kesombongan patut disandang selain milik-Nya."),
        // Remaining list expandable dynamically
        AsmaulHusnaItem(11, "الْخَالِقُ", "Al-Khaliq", "Maha Pencipta", "Menciptakan segala sesuatu dari ketiadaan."),
        AsmaulHusnaItem(12, "الْبَارِئُ", "Al-Bari'", "Maha Pembuat", "Merancang ciptaan dengan presisi seimbang."),
        AsmaulHusnaItem(13, "الْمُصَوِّرُ", "Al-Mushawwir", "Maha Pembentuk Rupa", "Membentuk rupa setiap makhluk secara unik."),
        AsmaulHusnaItem(14, "الْغَفَّارُ", "Al-Ghaffar", "Maha Pengampun", "Maha menutup aib dan mengampuni kesalahan hambanya."),
        AsmaulHusnaItem(15, "الْقَهَّارُ", "Al-Qahhar", "Maha Penakluk", "Zat yang menundukkan semua kesombongan makhluk.")
    )

    // Expanded placeholders for full 99 names
    fun getFullAsmaulHusna(): List<AsmaulHusnaItem> {
        val list = asmaulHusnaList.toMutableList()
        val suffixNames = listOf(
            "Al-Wahhab" to "Maha Pemberi Karunia",
            "Ar-Razzaq" to "Maha Pemberi Rezeki",
            "Al-Fattah" to "Maha Pembuka Rahmat",
            "Al-Alim" to "Maha Mengetahui",
            "Al-Qabidh" to "Maha Menyempitkan",
            "Al-Basit" to "Maha Melapangkan",
            "Al-Khafidh" to "Maha Merendahkan",
            "Ar-Rafi'" to "Maha Meninggikan",
            "Al-Mu'izz" to "Maha Memuliakan",
            "Al-Mudhill" to "Maha Menghinakan",
            "As-Sami'" to "Maha Mendengar",
            "Al-Basir" to "Maha Melihat",
            "Al-Hakam" to "Maha Menetapkan Hukum",
            "Al-'Adl" to "Maha Adil",
            "Al-Latif" to "Maha Lembut",
            "Al-Khabir" to "Maha Waspada"
        )
        for (i in suffixNames.indices) {
            val idx = 16 + i
            val (trans, translation) = suffixNames[i]
            list.add(AsmaulHusnaItem(idx, "الْأَسْمَاءُ", trans, translation, "Sifat mulia Allah Swt. pembawa berkah kelapangan hati bagi yang membaca harian."))
        }
        return list
    }

    // --- Stories of Prophets (Selected cinematically detailed records) ---
    val prophetsList = listOf(
        ProphetStory(
            1, "Adam a.s.", "Abul Basyar (Bapak Manusia)", "± 5872 - 4932 SM",
            "Diciptakan langsung dari tanah semenjana, diajarkan nama segala benda di semesta, mendapat sujud hormat para malaikat.",
            "Kekhilafan, kerendahan hati bertaubat, serta takdir mukallaf manusia pengolah bumi.",
            "Nabi pertama dan bapak seluruh umat manusia, diciptakan di surga sebelum diturunkan ke bumi.",
            "Nabi Adam a.s. diciptakan oleh Allah dari sari pati tanah liat kering yang diberi bentuk. Allah kemudian meniupkan ruh-Nya kepada Adam dan memerintahkan malaikat serta iblis untuk bersujud sebagai tanda penghormatan. Adam diajarkan seluruh nama-nama benda sehingga melampaui keilmuan penghuni langit lainnya. Bersama istrinya, Hawa, mereka tinggal di surga dengan damai sebelum terbujuk oleh hasutan halus Iblis untuk mencicipi buah Khuldi yang dilarang. Segera setelah tersadar atas pelanggarannya, Adam bertaubat dengan tulus memohon pengampunan melalui doa monumental: 'Rabbana dholamna anfusana...' Allah mengampuni taubat agung tersebut dan menakdirkan mereka turun ke bumi mengemban amanah khalifah pemakmur.",
            "\"Ya Tuhan kami, kami telah menzalimi diri kami sendiri. Jika Engkau tidak mengampuni kami, niscaya kami termasuk orang yang rugi.\""
        ),
        ProphetStory(
            2, "Nuh a.s.", "Syaikhul Mursalin (Sesepuh para Rasul)", "± 3993 - 3043 SM",
            "Membangun Bahtera (Kapal) Raksasa di tengah kekeringan bukit gersang atas wahyu Allah.",
            "Ketabahan berdakwah melampaui ratusan tahun, ketegasan memilah keimanan berbanding nasib trah keluarga.",
            "Rasul pertama ulul azmi yang menyelamatkan sisa peradaban beriman lewat bahtera raksasa penyelamat badai air bah global.",
            "Nabi Nuh a.s. diutus di tengah kaum Syumul penyembah berhala Wadd, Suwaa, Yaghuts, Ya'uq, dan Nasr. Beliau berdakwah tiada henti siang dan malam selama 950 tahun dengan kesabaran luar biasa, namun hanya segelintir manusia miskin yang menyambut ajakan tersebut. Atas wahyu Allah, Nuh mulai membangun sebuah bahtera megah di dataran tinggi. Kaumnya mencemooh beliau gila membangun kapal tanpa adanya laut dekat situ. Ketika janji qadha tiba, seluruh mata air bumi memancarkan pancaran dahsyat didampingi hujan lebat. Air bah menenggelamkan durjana kafir termasuk putra kandungnya, Kan'an, yang enggan bertaut dalam dekapan iman. Kapal berlabuh selamat di bukit Judi mewariskan kemakmuran peradaban beriman yang baru.",
            "\"Ya Tuhanku, ampunilah aku, ibu bapakku, dan siapa pun yang memasuki rumahku dengan beriman.\""
        ),
        ProphetStory(
            3, "Ibrahim a.s.", "Khalilullah (Kekasih Allah)", "± 1997 - 1822 SM",
            "Tubuh dingin selamat tak terbakar di dalam kobaran api raksasa Raja Namrud, memancarkan zam-zam bersama bayinya Ismail.",
            "Pencarian kebenaran logis, keteguhan hati mengurbankan cinta duniawi, pendiri pondasi Ka'bah kiblat tauhid dunia.",
            "Bapak para Nabi (Abul Anbiya) pembawa risalah hanif murni penentang paganisme tirani Babilonia kuno.",
            "Nabi Ibrahim a.s. dibesarkan di lingkungan pembuat patung berhala ayahnya sendiri, Azar, di bawah tirani Namrud. Menggunakan akal jernihnya, Ibrahim berkelana merenungkan matahari, bulan, dan bintang sebelum menyimpulkan tauhid murni pencipta semesta. Beliau menghancurkan berhala Namrud menyisakan yang terbesar untuk memancing dialektika logika nalar kaumnya. Dihukum bakar hidup-hidup, Allah memerintahkan api: 'Wahai api, jadilah dingin dan menyelamatkan bagi Ibrahim.' Beliau selamat tanpa cedera sedikit pun. Ibrahim juga diuji menyembelih anak kesayangannya Ismail, yang dengan kepatuhan mutlak digantikan domba surga, menandai awal ibadah Idul Adha bagi seluruh umat Muslim dunia.",
            "\"Cukuplah Allah menjadi Penolong kami dan Allah adalah sebaik-baik Pelindung hamba.\""
        ),
        ProphetStory(
            4, "Musa a.s.", "Kalimullah (Yang Berbicara dengan Allah)", "± 1527 - 1407 SM",
            "Tongkat kayu berubah menjadi ular besar perkasa, membelah Laut Merah menyelamatkan Bani Israil dari kepungan bala tentara Firaun.",
            "Keberanian membela kaum tertindas melawan tiran terkuat, mukjizat kitab Taurat pedoman syariat.",
            "Nabi agung pengubah sejarah pembebas perbudakan bangsa Mesir kuno dari kesombongan Firaun.",
            "Nabi Musa a.s. dihanyutkan di sungai Nil saat bayi untuk menghindari pembantaian bayi laki-laki Firaun, dan justru dibesarkan di dalam istana tiran tersebut. Setelah menerima wahyu di Bukit Sinai (Thur), Musa kembali bersama saudaranya Harun menuntut kebebasan Bani Israil dari perbudakan Mesir. Musa menunjukkan mukjizat mukjizat tandingan penyihir istana. Puncak kisah terjadi saat Musa dikepung di pantai Laut Merah oleh bala tentara Firaun. Atas perintah Allah, Musa memukulkan tongkatnya, membelah lautan menjadi koridor jalan kering penyelemat. Firaun yang mengejar tenggelam tertimbun ombak lautan kembali menutup.",
            "\"Sesungguhnya Tuhanku bersamaku, Dia akan memberi petunjuk jalan keselamatan kepadaku.\""
        ),
        ProphetStory(
            5, "Isa a.s.", "Ruhullah (Ruh dari Allah)", "± 1 SM - 33 M",
            "Lahir dari rahim suci perawan Maryam tanpa ayah, berbicara saat bayi, menyembuhkan kusta, membangkitkan orang mati.",
            "Kasih sayang santun melembutkan hati yang mengeras, mukjizat Kitab Injil kabar gembira.",
            "Nabi pembawa lentera cinta kasih bagi kaum Bani Israil, diangkat ke langit hidup-hidup oleh Allah.",
            "Nabi Isa a.s. dilahirkan secara mukjizat dari Maryam, wanita suci pilihan, tanpa perantara seorang ayah. Saat Maryam dituduh berzina, bayinya Isa membela kesucian ibunya secara lisan di depan pemuka Yahudi. Diutus mendakwahi kaum Bani Israil yang mengagungkan formalisme hukum tanpa jiwa, Isa menunjukkan aneka penyembuhan luar biasa serta menurunkan hidangan makanan langsung dari langit (Al-Ma'idah). Kaumnya yang dengki bersekongkol menyalib beliau, tetapi Allah menyamakan rupa pengkhianat Yudas Iskariot untuk disalib dan mengangkat Isa ke sisi-Nya dengan selamat.",
            "\"Sesungguhnya Allah adalah Tuhanku dan Tuhanmu, maka sembahlah Dia semata.\""
        ),
        ProphetStory(
            6, "Muhammad SAW", "Khatamul Anbiya' (Penutup Para Nabi)", "571 - 632 M",
            "Al-Qur'anul Karim mukjizat abadi sepanjang zaman, Isra' Mi'raj menembus Sidratul Muntaha, membelah bulan, memancarkan air jemari.",
            "Akhlak sempurna (As-Siddiq, Al-Amanah, At-Tabligh, Al-Fathanah), kasih sayang rahmat sekalian alam semesta.",
            "Nabi akhir zaman pembawa risalah pamungkas sempurna menyempurnakan akhlak agung bagi seluruh dunia.",
            "Nabi Muhammad Shalallahu 'alaihi Wasallam lahir sebagai anak yatim piatu di tengah kejahiliyahan jazirah Arab. Terkenal dengan gelar Al-Amin (terpercaya) sejak muda, beliau menerima wahyu pertama di Gua Hira melalui malaikat Jibril pada usia 40 tahun. Selama 23 tahun perjuangan di Mekkah dan Madinah penuh pengorbanan serta boikot kejam, beliau tetap membalas dengan senyuman dan doa kebaikan bagi yang memusuhinya. Memimpin hijrah monumental, menyatukan kabilah yang bertikai, hingga puncaknya Fathu Makkah (Pembebasan Mekkah) tanpa pertumpahan darah sedikit pun, memaafkan seluruh pihak tiran. Warisan abadi beliau adalah Al-Qur'an dan Sunnah penuntun keselamatan hingga akhir zaman.",
            "\"Aku tinggalkan kepada kalian dua hal, kalian tidak akan tersesat selamanya selama berpegang pada keduanya: Kitabullah dan Sunnahku.\""
        )
    )

    // Helper for finding Prophet stories
    fun getProphetById(id: Int): ProphetStory? {
        return prophetsList.find { it.id == id }
    }

    // --- Tajwid Rules ---
    val tajwidRules = listOf(
        TajwidRule("Izhar Halqi", "Membaca huruf nun mati atau tanwin dengan jelas dan tegas tanpa mendengung ketika bertemu dengan huruf halqi.", "مَنْ آمَنَ", "Man aamana", "Idzhar"),
        TajwidRule("Idgham Bighunnah", "Memasukkan bunyi nun mati atau tanwin dengan mendengung ke huruf ya, nun, mim, atau wawu.", "مَنْ يَقُولُ", "May yaquulu", "Idgham"),
        TajwidRule("Idgham Bilaghunnah", "Memasukkan bunyi nun mati atau tanwin tanpa dengung sedikit pun ke dalam huruf lam atau ra.", "مِنْ رَبِّهِمْ", "Mir-rabbihim", "Idgham"),
        TajwidRule("Ikhfa Haqiqi", "Menyamarkan bunyi nun mati atau tanwin menjadi samar-samar mendengung tipis menjelang huruf di depannya.", "مِنْ دُونِ", "Min-duuni", "Ikhfa"),
        TajwidRule("Iqlab", "Mengubah bunyi nun mati atau tanwin menjadi suara mim mati yang mendengung samar jika bertemu huruf ba.", "مِنْ بَعْدِ", "Mim-ba'di", "Iqlab")
    )

    // --- Hijaiyah Letters (Touch practice) ---
    val hijaiyahLetters = listOf(
        HijaiyahLetter(1, "أ", "Alif", "ارنب (Arnab - Kelinci)", "Alif"),
        HijaiyahLetter(2, "ب", "Ba", "بيت (Baytun - Rumah)", "Ba'"),
        HijaiyahLetter(3, "ت", "Ta", "تفاح (Tuffahun - Apel)", "Ta'"),
        HijaiyahLetter(4, "ث", "Tsa", "ثعلب (Tsa'labun - Rubah)", "Tsa'"),
        HijaiyahLetter(5, "ج", "Jim", "جمل (Jamal - Unta)", "Jim"),
        HijaiyahLetter(6, "ح", "Ha", "حمامة (Hamamatun - Merpati)", "Ha'"),
        HijaiyahLetter(7, "خ", "Kho", "خروف (Khoruufun - Domba)", "Kho'"),
        HijaiyahLetter(8, "د", "Dal", "ديك (Diikun - Ayam Jago)", "Dal"),
        HijaiyahLetter(9, "ذ", "Dzal", "ذهب (Dzahabun - Emas)", "Dzal"),
        HijaiyahLetter(10, "ر", "Ro", "رمان (Rummaan - Delima)", "Ro'")
    )
}

// --- Quiz Questions Pool ---
data class QuizQuestion(
    val id: Int,
    val type: String, // TrueOrFalse, MultipleChoice, GuessProphet
    val category: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val contextText: String // Penjelasan hikmah menarik di bawahnya saat sukses
)

object QuizPool {
    val questions = listOf(
        QuizQuestion(
            1, "MultipleChoice", "Kisah Nabi",
            "Siapakah satu-satunya nabi Ulul Azmi yang dianugerahi mukjizat membangun kapal raksasa di atas bukit bukit kering?",
            listOf("Nabi Adam a.s.", "Nabi Nuh a.s.", "Nabi Musa a.s.", "Nabi Yunus a.s."),
            "Nabi Nuh a.s.",
            "Nabi Nuh a.s. membangun bahtera penyelamat Bani Israil dan satwa atas panduan wahyu Allah swt. langsung."
        ),
        QuizQuestion(
            2, "TrueOrFalse", "Tajwid",
            "Hukum membaca dengung samar pada huruf Nun sukun bertemu dengan huruf Ba disebut Iqlab.",
            listOf("Benar", "Salah"),
            "Benar",
            "Betul sekali! Iqlab secara harfiah berarti membalikkan bunyi nun sukun menjadi bunyi mim berdengung tatkala bersua huruf Ba."
        ),
        QuizQuestion(
            3, "MultipleChoice", "Asmaul Husna",
            "Manakah dari nama agung berikut yang berarti 'Maha Menetapkan Kedamaian & Kesejahteraan' di semesta alam?",
            listOf("Al-Malik", "As-Salam", "Al-Quddus", "Al-Aziz"),
            "As-Salam",
            "As-Salam mengaruniakan kedamaian batin sejati bagi hamba-hamba-Nya yang berserah diri di keheningan ibadah."
        ),
        QuizQuestion(
            4, "MultipleChoice", "Fikih & Adab",
            "Gerakan mengusap seluruh atau sebagian wajah dengan tanah bersih saat tidak mendapati air wudhu disebut?",
            listOf("Istinja'", "Tayamum", "Tadabbur", "Mandi Wajib"),
            "Tayamum",
            "Tayamum merupakan kemudahan (Rukhshah) beribadah yang dianugerahkan Allah menjaga kesucian umat di kala gersang."
        ),
        QuizQuestion(
            5, "TrueOrFalse", "Sejarah Islam",
            "Nabi Muhammad SAW dilahirkan di kota Madinah Al-Munawwarah pada tahun Gajah.",
            listOf("Benar", "Salah"),
            "Salah",
            "Beliau lahir di kota suci Mekkah Mukarramah, bukan Madinah. Madinah adalah kota tujuan hijrah agung."
        )
    )
}
