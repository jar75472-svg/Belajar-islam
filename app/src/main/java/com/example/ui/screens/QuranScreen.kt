package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AyatInfo
import com.example.data.Bookmark
import com.example.data.IslamicData
import com.example.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreen(viewModel: MainViewModel) {
    val bookmarks by viewModel.bookmarks.collectAsState()
    val activeReadSurahId by viewModel.readScreenSurahId.collectAsState()

    var activeTab by remember { mutableStateOf(0) } // 0 = Surah Daftar, 1 = Penanda (Bookmarks)
    var searchQuery by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (activeReadSurahId != null) {
            // An active surah is opened. Render the detail viewer
            SurahReaderView(
                surahId = activeReadSurahId!!,
                viewModel = viewModel,
                onBack = { viewModel.readScreenSurahId.value = null }
            )
        } else {
            // Main Index view
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                // Screen Title
                Text(
                    text = "Al-Qur'anul Karim",
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ),
                    modifier = Modifier.padding(start = 20.dp, top = 20.dp, bottom = 12.dp)
                )

                // Navigation Tabs
                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = Color.Transparent,
                    contentColor = MaterialTheme.colorScheme.primary,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[activeTab]),
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    Tab(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        text = { Text("Daftar Surah", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        text = { Text("Penanda (${bookmarks.size})", fontWeight = FontWeight.Bold) }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (activeTab == 0) {
                    // Search Bar
                    TextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Cari surah (misal: Ya-Sin, Kahf)...") },
                        leadingIcon = { Icon(Icons.Default.Search, "Cari") },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Default.Close, "Clear")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .testTag("quran_search_field"),
                        shape = RoundedCornerShape(16.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    val filteredSuras = IslamicData.surahsList.filter {
                        it.name.contains(searchQuery, ignoreCase = true) ||
                        it.translation.contains(searchQuery, ignoreCase = true) ||
                        it.number.toString() == searchQuery
                    }

                    if (filteredSuras.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Surah tidak ditemukan", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(bottom = 100.dp)
                        ) {
                            items(filteredSuras) { surah ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("surah_card_${surah.number}")
                                        .clickable { viewModel.openReadScreen(surah.number) },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Arabic indices circles
                                        Box(
                                            modifier = Modifier
                                                .size(38.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.primaryContainer),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = surah.number.toString(),
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }

                                        Spacer(modifier = Modifier.width(16.dp))

                                        // Names text details
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = surah.name,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 15.sp,
                                                color = MaterialTheme.colorScheme.onBackground
                                            )
                                            Text(
                                                text = "${surah.translation} • Juz ${surah.juz}",
                                                fontSize = 12.sp,
                                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                                            )
                                        }

                                        // Arabic name right side aligned
                                        Column(horizontalAlignment = Alignment.End) {
                                            Text(
                                                text = surah.arabicName,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = "${surah.versesCount} Ayat",
                                                fontSize = 11.sp,
                                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Bookmarks View Tab
                    if (bookmarks.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.BookmarkBorder,
                                    contentDescription = "Bookmarks empty",
                                    tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                                    modifier = Modifier.size(54.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "Belum ada ayat ditandai",
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                )
                                Text(
                                    text = "Tekan ikon penanda saat membaca ayat Qur'an",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 20.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(bottom = 100.dp)
                        ) {
                            items(bookmarks) { bookmark ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("bookmark_card_${bookmark.surahNumber}_${bookmark.ayatNumber}")
                                        .clickable { viewModel.openReadScreen(bookmark.surahNumber) },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${bookmark.surahName} : Ayat ${bookmark.ayatNumber}",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            IconButton(
                                                onClick = {
                                                    viewModel.toggleBookmark(
                                                        bookmark.surahNumber,
                                                        bookmark.surahName,
                                                        bookmark.ayatNumber,
                                                        bookmark.arabicText,
                                                        bookmark.translation
                                                    )
                                                },
                                                modifier = Modifier.size(24.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Bookmark,
                                                    contentDescription = "Remove Bookmark",
                                                    tint = MaterialTheme.colorScheme.secondary,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = bookmark.arabicText,
                                            fontSize = 16.sp,
                                            textAlign = TextAlign.End,
                                            modifier = Modifier.fillMaxWidth(),
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = bookmark.translation,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                            lineHeight = 15.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SurahReaderView(
    surahId: Int,
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val surah = remember(surahId) { IslamicData.surahsList.find { it.number == surahId }!! }
    val verses = remember(surahId) { IslamicData.getVersesForSurah(surahId) }
    
    val activeAyatPlayingNum by viewModel.activeAyatPlayingNum.collectAsState()
    val isPlaying by viewModel.murottalIsPlaying.collectAsState()
    val isLoading by viewModel.murottalLoading.collectAsState()

    var focusMode by remember { mutableStateOf(false) }
    var colorTajwid by remember { mutableStateOf(true) }

    // Tadabbur Note dialog triggers
    var activeTadabburVerse by remember { mutableStateOf<AyatInfo?>(null) }
    var noteTitle by remember { mutableStateOf("") }
    var noteContent by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (!focusMode) {
            // Header reader panel
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = surah.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${surah.translation} • ${surah.type}",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    // Toggles focus mode visual sheets
                    IconButton(onClick = { focusMode = !focusMode }) {
                        Icon(
                            imageVector = if (focusMode) Icons.Default.FilterList else Icons.Default.Fullscreen,
                            contentDescription = "Focus Mode",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Tajwid colored toggle option
                    IconButton(onClick = { colorTajwid = !colorTajwid }) {
                        Icon(
                            imageVector = Icons.Default.ColorLens,
                            contentDescription = "Tajwid Pintas",
                            tint = if (colorTajwid) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                        )
                    }
                }
            }
        }

        // Reader Body
        Box(modifier = Modifier.weight(1f)) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = if (focusMode) 24.dp else 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(top = 20.dp, bottom = 120.dp)
            ) {
                // Surah Basmalah Card
                if (surahId != 1 && surahId != 9) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                        ) {
                            Text(
                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                items(verses) { ayat ->
                    val isCurrentPlaying = activeAyatPlayingNum == ayat.ayatNumber

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ayat_card_${ayat.ayatNumber}"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCurrentPlaying) {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isCurrentPlaying) 4.dp else 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            // Ayat Header: index tracker vs action bars
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${ayat.ayatNumber}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }

                                if (!focusMode) {
                                    // Utilities action bars
                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        // Play audio individual
                                        IconButton(
                                            onClick = { viewModel.playAyatAudio(ayat) },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            if (isCurrentPlaying && isLoading) {
                                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                            } else {
                                                Icon(
                                                    imageVector = if (isCurrentPlaying && isPlaying) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                                                    contentDescription = "Dengar Murottal",
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }

                                        // Bookmark icon
                                        var isBookmarked by remember { mutableStateOf(false) }
                                        // Simple reactive check
                                        val bkList by viewModel.bookmarks.collectAsState()
                                        val activeBk = bkList.find { it.surahNumber == surahId && it.ayatNumber == ayat.ayatNumber }

                                        IconButton(
                                            onClick = {
                                                viewModel.toggleBookmark(
                                                    surahId,
                                                    surah.name,
                                                    ayat.ayatNumber,
                                                    ayat.arabicText,
                                                    ayat.translation
                                                )
                                            },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (activeBk != null) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                                contentDescription = "Bookmark",
                                                tint = MaterialTheme.colorScheme.secondary,
                                                modifier = Modifier.size(18.dp)
                                              )
                                        }

                                        // Write Tadabbur note trigger
                                        IconButton(
                                            onClick = { activeTadabburVerse = ayat },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Outlined.Comment,
                                                contentDescription = "Refleksi Tadabbur",
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Arabic text (supports custom phonetic tajwid highlighted display annotations)
                            Text(
                                text = if (colorTajwid) {
                                    buildTajwidAnnotatedText(ayat.arabicText)
                                } else {
                                    buildAnnotatedString { append(ayat.arabicText) }
                                },
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth(),
                                lineHeight = 38.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // Transliteration Latin
                            Text(
                                text = ayat.latinText,
                                fontSize = 13.sp,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // Indonesian translation complete text content
                            Text(
                                text = ayat.translation,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                lineHeight = 17.sp
                            )

                            // Concise inline tafsir widget trigger
                            var tafsirExpanded by remember { mutableStateOf(false) }
                            if (!focusMode) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(
                                    modifier = Modifier
                                        .clickable { tafsirExpanded = !tafsirExpanded },
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (tafsirExpanded) "Tutup Tafsir Ringkas" else "Lihat Tafsir Ringkas",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Icon(
                                        imageVector = if (tafsirExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                        contentDescription = "Tafsir Toggle",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }

                                if (tafsirExpanded) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = ayat.tafsir,
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                            lineHeight = 15.sp,
                                            modifier = Modifier.padding(8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Floated Focus mode reset button
            if (focusMode) {
                Button(
                    onClick = { focusMode = false },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Icon(Icons.Default.Close, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Keluar Mode Fokus")
                }
            }
        }
    }

    // Dynamic Tadabbur Notes Entry Dialog
    if (activeTadabburVerse != null) {
        AlertDialog(
            onDismissRequest = { activeTadabburVerse = null },
            title = { Text("Tadabbur & Refleksi Ayat") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Merefleksikan Surah ${surah.name} : Ayat ${activeTadabburVerse!!.ayatNumber}",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("Judul Refleksi") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("Catatan Refleksimu...") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (noteTitle.isNotBlank() && noteContent.isNotBlank()) {
                            viewModel.addTadabburNote(
                                surahName = surah.name,
                                ayatNum = activeTadabburVerse!!.ayatNumber,
                                title = noteTitle,
                                content = noteContent
                            )
                            noteTitle = ""
                            noteContent = ""
                            activeTadabburVerse = null
                        }
                    }
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(onClick = { activeTadabburVerse = null }) {
                    Text("Batal")
                }
            }
        )
    }
}

// Emulates real-time Tajwid phonetic custom styling annotation markup parsing inside the Quranic script text!
fun buildTajwidAnnotatedText(text: String) = buildAnnotatedString {
    val characters = text.split(" ")
    characters.forEachIndexed { idx, word ->
        // Simulate a few traditional Tajwid coloration codes for typical letters matching specific patterns:
        when {
            // green for Ikhfa samar words containing Nun/Tanwin markings
            word.contains("مَنْ") || word.contains("مِنْ") || word.contains("أَ") -> {
                withStyle(style = SpanStyle(color = Color(0xFF388E3C), fontWeight = FontWeight.ExtraBold)) {
                    append(word)
                }
            }
            // red for Mad rules (long elongations) matching typical shaddah/fathah standing markings
            word.contains("لَّ") || word.contains("لا") || word.contains("لَ") -> {
                withStyle(style = SpanStyle(color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)) {
                    append(word)
                }
            }
            // blue for gunna indicators
            word.contains("رَّ") || word.contains("حِّ") -> {
                withStyle(style = SpanStyle(color = Color(0xFF1976D2), fontWeight = FontWeight.Medium)) {
                    append(word)
                }
            }
            else -> {
                append(word)
            }
        }
        if (idx < characters.size - 1) {
            append(" ")
        }
    }
}
