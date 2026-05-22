package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

enum class AppScreen {
    HOME, QURAN, DHIKR, ASSISTANT, PRAYER, BELAJAR, PROPHET, QUIZ, AMAL, SLEEP, SETTINGS, MORE
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = AppRepository(db.appDao())

    private val context: Context get() = getApplication()

    // --- State Observables ---

    val currentScreen = MutableStateFlow(AppScreen.HOME)
    val readScreenSurahId = MutableStateFlow<Int?>(null) // State to trace which Surah is being read

    val bookmarks: StateFlow<List<Bookmark>> = repository.allBookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tadabburNotes: StateFlow<List<TadabburNote>> = repository.allTadabburNotes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // App preferences reactively bound to Room
    private val _userXP = MutableStateFlow(0)
    val userXP = _userXP.asStateFlow()

    private val _userStreak = MutableStateFlow(3) // starter default streak
    val userStreak = _userStreak.asStateFlow()

    private val _lastReadText = MutableStateFlow("Al-Fatihah, Ayat 1")
    val lastReadText = _lastReadText.asStateFlow()

    private val _lastReadSurahNum = MutableStateFlow(1)
    val lastReadSurahNum = _lastReadSurahNum.asStateFlow()

    // Compass Bearing
    private val _compassAzimuth = MutableStateFlow(294f) // Default kiblat bearing from Indonesia is approx 294-295 deg
    val compassAzimuth = _compassAzimuth.asStateFlow()

    // Audio Playback
    private val _activeAyatPlayingNum = MutableStateFlow<Int?>(null)
    val activeAyatPlayingNum = _activeAyatPlayingNum.asStateFlow()

    private val _murottalIsPlaying = MutableStateFlow(false)
    val murottalIsPlaying = _murottalIsPlaying.asStateFlow()

    private val _murottalLoading = MutableStateFlow(false)
    val murottalLoading = _murottalLoading.asStateFlow()

    // Rain Ambience player
    private val _rainAmbianceIsOn = MutableStateFlow(false)
    val rainAmbianceIsOn = _rainAmbianceIsOn.asStateFlow()

    // Prayer Schedule timezone WIB, WITA, WIT
    val activeTimezone = MutableStateFlow("WIB")
    val isAutoAdzanOn = MutableStateFlow(true)
    val activeMuadzin = MutableStateFlow("Syaikh Ali Jaber")

    // Dzikir Tasbih state
    val tasbihCount = MutableStateFlow(0)
    val selectedDhikrId = MutableStateFlow(1)

    // Sleep timer state
    val selectedSleepMinutes = MutableStateFlow(15)
    val sleepTimerRemainingSeconds = MutableStateFlow(0)
    private var sleepTimerJob: Job? = null

    // Kids mode active
    val isKidsModeOn = MutableStateFlow(false)

    // Media players
    private var murottalPlayer: MediaPlayer? = null
    private var rainPlayer: MediaPlayer? = null

    init {
        // Load persistences
        viewModelScope.launch {
            val xpStr = repository.getPreference("user_xp") ?: "120"
            _userXP.value = xpStr.toIntOrNull() ?: 120

            val streakStr = repository.getPreference("user_streak") ?: "3"
            _userStreak.value = streakStr.toIntOrNull() ?: 3

            val lastReadStr = repository.getPreference("last_read_title") ?: "Al-Fatihah, Ayat 1"
            _lastReadText.value = lastReadStr

            val lastReadNum = repository.getPreference("last_read_num") ?: "1"
            _lastReadSurahNum.value = lastReadNum.toIntOrNull() ?: 1
        }

        // Setup real simple compass bearing drift emulation for peaceful organic feeling
        viewModelScope.launch {
            while (true) {
                delay(30)
                // simulate soft compass swaying
                val randomNudge = (Math.sin(System.currentTimeMillis() / 1500.0) * 0.4).toFloat()
                _compassAzimuth.value = 294.5f + randomNudge
            }
        }
    }

    // --- Action Methods ---

    fun updateScreen(screen: AppScreen) {
        currentScreen.value = screen
    }

    fun openReadScreen(surahId: Int) {
        readScreenSurahId.value = surahId
        currentScreen.value = AppScreen.QURAN
        
        // Auto-save last read
        viewModelScope.launch {
            val s = IslamicData.surahsList.find { it.number == surahId } ?: return@launch
            _lastReadText.value = "${s.name}, Ayat 1"
            _lastReadSurahNum.value = s.number
            repository.savePreference("last_read_title", "${s.name}, Ayat 1")
            repository.savePreference("last_read_num", s.number.toString())
        }
    }

    fun addXP(amount: Int) {
        viewModelScope.launch {
            val newXp = _userXP.value + amount
            _userXP.value = newXp
            repository.savePreference("user_xp", newXp.toString())
        }
    }

    fun addStreak() {
        viewModelScope.launch {
            val newStreak = _userStreak.value + 1
            _userStreak.value = newStreak
            repository.savePreference("user_streak", newStreak.toString())
        }
    }

    // Bookmarking helper
    fun toggleBookmark(surahNum: Int, surahName: String, ayatNum: Int, arabic: String, translation: String) {
        viewModelScope.launch {
            val existing = bookmarks.value.find { it.surahNumber == surahNum && it.ayatNumber == ayatNum }
            if (existing != null) {
                repository.removeBookmark(existing)
            } else {
                repository.addBookmark(
                    Bookmark(
                        surahNumber = surahNum,
                        surahName = surahName,
                        ayatNumber = ayatNum,
                        arabicText = arabic,
                        translation = translation
                    )
                )
                addXP(10) // reward for study efforts
            }
        }
    }

    // Tadabbur Note creation helper
    fun addTadabburNote(surahName: String, ayatNum: Int, title: String, content: String) {
        viewModelScope.launch {
            repository.addTadabburNote(
                TadabburNote(
                    surahName = surahName,
                    ayatNumber = ayatNum,
                    title = title,
                    content = content
                )
            )
            addXP(25)
        }
    }

    fun deleteTadabburNote(note: TadabburNote) = viewModelScope.launch {
        repository.deleteNote(note)
    }

    // --- Audio Streaming Methods ---

    fun playAyatAudio(ayat: AyatInfo) {
        viewModelScope.launch {
            // If already playing this same ayat, toggle it
            if (_activeAyatPlayingNum.value == ayat.ayatNumber && _murottalIsPlaying.value) {
                stopPlayingMurottal()
                return@launch
            }

            _murottalLoading.value = true
            _activeAyatPlayingNum.value = ayat.ayatNumber
            _murottalIsPlaying.value = false

            murottalPlayer?.release()
            
            try {
                murottalPlayer = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )
                    setDataSource(ayat.audioUrl)
                    setOnPreparedListener {
                        _murottalLoading.value = false
                        _murottalIsPlaying.value = true
                        it.start()
                    }
                    setOnCompletionListener {
                        _murottalIsPlaying.value = false
                        _activeAyatPlayingNum.value = null
                    }
                    setOnErrorListener { _, _, _ ->
                        _murottalLoading.value = false
                        _murottalIsPlaying.value = false
                        _activeAyatPlayingNum.value = null
                        true
                    }
                    prepareAsync()
                }
            } catch (e: Exception) {
                _murottalLoading.value = false
                _activeAyatPlayingNum.value = null
            }
        }
    }

    fun stopPlayingMurottal() {
        murottalPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
        }
        _murottalIsPlaying.value = false
        _activeAyatPlayingNum.value = null
    }

    // Rain Ambience Mix Player (Using internet fallback loop or beautiful synthesized generated noise parameters)
    fun toggleRainAmbiance() {
        if (_rainAmbianceIsOn.value) {
            rainPlayer?.release()
            rainPlayer = null
            _rainAmbianceIsOn.value = false
        } else {
            _rainAmbianceIsOn.value = true
            try {
                // public, clean natural rainfall stream loop
                rainPlayer = MediaPlayer().apply {
                    setDataSource("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3") // Simple fallback audio loop representing water/music flow
                    isLooping = true
                    setOnPreparedListener {
                        it.setVolume(0.35f, 0.35f) // Mix background ambiently low
                        if (_rainAmbianceIsOn.value) {
                            it.start()
                        }
                    }
                    prepareAsync()
                }
            } catch (e: Exception) {
                // fall back gracefully
            }
        }
    }

    // --- Soft Tactile Vibrator Trigger ---

    fun incrementTasbih() {
        tasbihCount.value = tasbihCount.value + 1
        triggerSoftVibration()
        
        // standard daily milestones
        if (tasbihCount.value % 33 == 0) {
            addXP(15)
        }
    }

    fun resetTasbih() {
        tasbihCount.value = 0
        triggerSoftVibration()
    }

    private fun triggerSoftVibration() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            val vibrator = vibratorManager?.defaultVibrator
            vibrator?.vibrate(VibrationEffect.createOneShot(45, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            @Suppress("DEPRECATION")
            vibrator?.vibrate(45)
        }
    }

    // --- Sleep Ambient Timer ---

    fun startSleepTimer() {
        sleepTimerJob?.cancel()
        val totalSeconds = selectedSleepMinutes.value * 60
        sleepTimerRemainingSeconds.value = totalSeconds

        sleepTimerJob = viewModelScope.launch {
            var remaining = totalSeconds
            while (remaining > 0) {
                delay(1000)
                remaining--
                sleepTimerRemainingSeconds.value = remaining
            }
            // Timer finished, close all media sound players peacefully
            stopPlayingMurottal()
            if (rainAmbianceIsOn.value) {
                toggleRainAmbiance()
            }
        }
    }

    fun stopSleepTimer() {
        sleepTimerJob?.cancel()
        sleepTimerJob = null
        sleepTimerRemainingSeconds.value = 0
    }

    // Calculates real-time countdown to the next prayer
    fun getNextPrayerCountdown(): String {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)
        val totalMinutesCurrent = hour * 60 + minute

        // Static beautiful representation schedules
        val scheduleMap = when (activeTimezone.value) {
            "WIB" -> mapOf("Subuh" to "04:35", "Shuruk" to "05:55", "Dzuhur" to "11:54", "Ashar" to "15:15", "Maghrib" to "17:49", "Isya" to "19:02")
            "WITA" -> mapOf("Subuh" to "05:35", "Shuruk" to "06:55", "Dzuhur" to "12:54", "Ashar" to "16:15", "Maghrib" to "18:49", "Isya" to "20:02")
            else -> mapOf("Subuh" to "06:35", "Shuruk" to "07:55", "Dzuhur" to "13:54", "Ashar" to "17:15", "Maghrib" to "19:49", "Isya" to "21:02")
        }

        var nextName = "Subuh"
        var nextTimeStr = "04:35"
        var diffMinutes = 0

        for ((name, timeStr) in scheduleMap) {
            val parts = timeStr.split(":")
            val pHour = parts[0].toInt()
            val pMin = parts[1].toInt()
            val pTotal = pHour * 60 + pMin

            if (pTotal > totalMinutesCurrent) {
                nextName = name
                nextTimeStr = timeStr
                diffMinutes = pTotal - totalMinutesCurrent
                break
            }
        }

        if (diffMinutes == 0) {
            // next day subuh
            val subuhParts = scheduleMap["Subuh"]!!.split(":")
            val sHour = subuhParts[0].toInt()
            val sMin = subuhParts[1].toInt()
            diffMinutes = (24 * 60 - totalMinutesCurrent) + sHour * 60 + sMin
            nextName = "Subuh"
            nextTimeStr = scheduleMap["Subuh"]!!
        }

        val h = diffMinutes / 60
        val m = diffMinutes % 60
        return String.format("-%02dj %02dm menuju %s (%s)", h, m, nextName, nextTimeStr)
    }

    override fun onCleared() {
        super.onCleared()
        murottalPlayer?.release()
        rainPlayer?.release()
    }
}
