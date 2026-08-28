package com.example.viewmodel

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.BookChapter
import com.example.data.BookData
import com.example.data.PlantCategory
import com.example.data.PlantItem
import com.example.data.UserGardenPlant
import com.example.data.WateringRule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class BookUiState(
    val currentTab: Int = 0, // 0: Home, 1: Reader, 2: Plants Catalog, 3: My Garden, 4: Author
    val selectedPage: Int = 1,
    val bookmarkedPages: Set<Int> = setOf(1),
    val fontSizeSp: Float = 18f,
    val searchQuery: String = "",
    val selectedCategory: PlantCategory? = null,
    val selectedPlantDetail: PlantItem? = null,
    val userGarden: List<UserGardenPlant> = emptyList(),
    val isTtsSpeaking: Boolean = false,
    val ttsEnabled: Boolean = false
)

class BookViewModel(application: Application) : AndroidViewModel(application), TextToSpeech.OnInitListener {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    private var tts: TextToSpeech? = null
    private val prefs = application.getSharedPreferences("estakfee_prefs", Context.MODE_PRIVATE)

    init {
        tts = TextToSpeech(application, this)
        loadInitialState()
    }

    private fun loadInitialState() {
        val bookmarks = prefs.getStringSet("bookmarks", setOf("1"))?.mapNotNull { it.toIntOrNull() }?.toSet() ?: setOf(1)
        val savedPage = prefs.getInt("last_page", 1)
        val savedFontSize = prefs.getFloat("font_size", 18f)

        // Seed some sample garden items for initial delight if empty
        val initialGarden = listOf(
            UserGardenPlant(
                plantId = "tomato",
                plantName = "طماطم الحديقة",
                category = PlantCategory.VEGETABLES,
                wateringRule = WateringRule.EVERY_3_DAYS,
                notes = "تمت زراعتها في حوض الشرفة المشمس مع دعامة خشبية"
            ),
            UserGardenPlant(
                plantId = "mint",
                plantName = "نعناع البلكونة",
                category = PlantCategory.HERBS_GREENS,
                wateringRule = WateringRule.DAILY,
                notes = "وعاء فخاري بالبلكونة للري اليومي"
            )
        )

        _uiState.update {
            it.copy(
                selectedPage = savedPage,
                bookmarkedPages = bookmarks,
                fontSizeSp = savedFontSize,
                userGarden = initialGarden
            )
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("ar"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.getDefault())
            }
            _uiState.update { it.copy(ttsEnabled = true) }
        }
    }

    fun setTab(index: Int) {
        _uiState.update { it.copy(currentTab = index) }
    }

    fun selectPage(page: Int) {
        val clampedPage = page.coerceIn(1, BookData.chapters.size)
        _uiState.update { it.copy(selectedPage = clampedPage) }
        prefs.edit().putInt("last_page", clampedPage).apply()
        stopSpeech()
    }

    fun toggleBookmark(page: Int) {
        _uiState.update { state ->
            val updated = if (state.bookmarkedPages.contains(page)) {
                state.bookmarkedPages - page
            } else {
                state.bookmarkedPages + page
            }
            prefs.edit().putStringSet("bookmarks", updated.map { it.toString() }.toSet()).apply()
            state.copy(bookmarkedPages = updated)
        }
    }

    fun changeFontSize(delta: Float) {
        _uiState.update { state ->
            val newSize = (state.fontSizeSp + delta).coerceIn(14f, 28f)
            prefs.edit().putFloat("font_size", newSize).apply()
            state.copy(fontSizeSp = newSize)
        }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setCategoryFilter(category: PlantCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun selectPlantDetail(plant: PlantItem?) {
        _uiState.update { it.copy(selectedPlantDetail = plant) }
    }

    fun addToGarden(plant: PlantItem, customNotes: String = "") {
        val newPlant = UserGardenPlant(
            plantId = plant.id,
            plantName = plant.name,
            category = plant.category,
            wateringRule = plant.wateringRule,
            notes = if (customNotes.isNotBlank()) customNotes else "${plant.spaceNeeded} - ${plant.plantingDepth}"
        )
        _uiState.update { state ->
            state.copy(userGarden = state.userGarden + newPlant)
        }
        Toast.makeText(getApplication(), "تمت إضافة ${plant.name} إلى حديقتك!", Toast.LENGTH_SHORT).show()
    }

    fun waterPlant(index: Int) {
        _uiState.update { state ->
            val updatedList = state.userGarden.toMutableList()
            if (index in updatedList.indices) {
                updatedList[index] = updatedList[index].copy(lastWateredDate = System.currentTimeMillis())
            }
            state.copy(userGarden = updatedList)
        }
        Toast.makeText(getApplication(), "تم تسجيل الري بنجاح!", Toast.LENGTH_SHORT).show()
    }

    fun removePlantFromGarden(index: Int) {
        _uiState.update { state ->
            val updatedList = state.userGarden.toMutableList()
            if (index in updatedList.indices) {
                updatedList.removeAt(index)
            }
            state.copy(userGarden = updatedList)
        }
    }

    fun toggleReadAloud(chapter: BookChapter) {
        if (_uiState.value.isTtsSpeaking) {
            stopSpeech()
        } else {
            val textToRead = buildString {
                append(chapter.title)
                append(". ")
                if (chapter.subtitle != null) {
                    append(chapter.subtitle)
                    append(". ")
                }
                append(chapter.rawContent)
                append(". ")
                if (chapter.bulletPoints.isNotEmpty()) {
                    chapter.bulletPoints.forEach { point ->
                        append(point)
                        append(". ")
                    }
                }
                if (chapter.importantNotice != null) {
                    append("تنبيه هام: ")
                    append(chapter.importantNotice)
                }
            }
            tts?.speak(textToRead, TextToSpeech.QUEUE_FLUSH, null, "CHAPTER_${chapter.pageNumber}")
            _uiState.update { it.copy(isTtsSpeaking = true) }
        }
    }

    private fun stopSpeech() {
        tts?.stop()
        _uiState.update { it.copy(isTtsSpeaking = false) }
    }

    fun callAuthor() {
        val context = getApplication<Application>()
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:${BookData.AUTHOR_PHONE}")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "رقم المؤلف: ${BookData.AUTHOR_PHONE}", Toast.LENGTH_LONG).show()
        }
    }

    fun openWhatsAppAuthor() {
        val context = getApplication<Application>()
        // Format Yemeni number for WhatsApp +967 771134103
        val url = "https://wa.me/967771134103?text=السلام%20عليكم%20دكتور%20مالك%20بخصوص%20كتاب%20إستكفي%20مما%20تزرع"
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "واتساب المؤلف: 771134103", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareBook() {
        val context = getApplication<Application>()
        val shareText = """
            🌱 تطبيق كتاب: ${BookData.BOOK_TITLE}
            تأليف: ${BookData.AUTHOR_NAME}
            
            دليل عملي لزراعة الخضروات والفواكه المنزلية وطرق الري الحديثة وحفظ البذور لتحقيق الاكتفاء الذاتي الأسري.
            
            "أمة لا تزرع كيف لها أن تحصد"
        """.trimIndent()

        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val chooser = Intent.createChooser(intent, "مشاركة تطبيق إستكفي مما تزرع").apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        context.startActivity(chooser)
    }

    override fun onCleared() {
        super.onCleared()
        tts?.stop()
        tts?.shutdown()
    }
}
