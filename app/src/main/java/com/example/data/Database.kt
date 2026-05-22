package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

// 1. Bookmarks Entity
@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val surahNumber: Int,
    val surahName: String,
    val ayatNumber: Int,
    val arabicText: String,
    val translation: String,
    val timestamp: Long = System.currentTimeMillis()
)

// 2. Tadabbur (Reflection Notes) Entity
@Entity(tableName = "tadabbur_notes")
data class TadabburNote(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val surahName: String,
    val ayatNumber: Int,
    val title: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)

// 3. User Progress / Key-Value Store Entity
@Entity(tableName = "user_preferences")
data class UserPreference(
    @PrimaryKey val key: String,
    val value: String
)

// 4. DAOs merged into one file for ease of compilation and safety
@Dao
interface AppDao {
    // Bookmarks
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: Bookmark)

    @Delete
    suspend fun deleteBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE surahNumber = :surahNum AND ayatNumber = :ayatNum")
    suspend fun deleteBookmarkBySurahAndAyat(surahNum: Int, ayatNum: Int)

    @Query("SELECT EXISTS(SELECT * FROM bookmarks WHERE surahNumber = :surahNum AND ayatNumber = :ayatNum)")
    fun isBookmarked(surahNum: Int, ayatNum: Int): Flow<Boolean>

    // Tadabbur Notes
    @Query("SELECT * FROM tadabbur_notes ORDER BY timestamp DESC")
    fun getAllTadabburNotes(): Flow<List<TadabburNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTadabburNote(note: TadabburNote)

    @Delete
    suspend fun deleteTadabburNote(note: TadabburNote)

    // User Preferences
    @Query("SELECT * FROM user_preferences WHERE `key` = :prefKey")
    suspend fun getPreference(prefKey: String): UserPreference?

    @Query("SELECT * FROM user_preferences WHERE `key` = :prefKey")
    fun getPreferenceFlow(prefKey: String): Flow<UserPreference?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setPreference(preference: UserPreference)
}

// 5. Room Database
@Database(
    entities = [Bookmark::class, TadabburNote::class, UserPreference::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "belajar_islam_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

// 6. Repository Pattern implementation
class AppRepository(private val appDao: AppDao) {
    val allBookmarks: Flow<List<Bookmark>> = appDao.getAllBookmarks()
    val allTadabburNotes: Flow<List<TadabburNote>> = appDao.getAllTadabburNotes()

    fun isBookmarkedFlow(surahNum: Int, ayatNum: Int): Flow<Boolean> {
        return appDao.isBookmarked(surahNum, ayatNum)
    }

    suspend fun addBookmark(bookmark: Bookmark) {
        appDao.insertBookmark(bookmark)
    }

    suspend fun removeBookmark(bookmark: Bookmark) {
        appDao.deleteBookmark(bookmark)
    }

    suspend fun removeBookmarkBySurahAndAyat(surahNum: Int, ayatNum: Int) {
        appDao.deleteBookmarkBySurahAndAyat(surahNum, ayatNum)
    }

    suspend fun addTadabburNote(note: TadabburNote) {
        appDao.insertTadabburNote(note)
    }

    suspend fun deleteNote(note: TadabburNote) {
        appDao.deleteTadabburNote(note)
    }

    // Set Preferences helper
    suspend fun savePreference(key: String, value: String) {
        appDao.setPreference(UserPreference(key, value))
    }

    suspend fun getPreference(key: String): String? {
        return appDao.getPreference(key)?.value
    }

    fun getPreferenceFlow(key: String): Flow<UserPreference?> {
        return appDao.getPreferenceFlow(key)
    }
}
