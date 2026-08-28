package com.example.data

enum class PlantCategory(val titleArabic: String, val iconName: String) {
    VEGETABLES("خضروات", "Spa"),
    HERBS_GREENS("ورقيات وأعشاب", "Grass"),
    FRUITS_TREES("فواكه وأشجار", "Park"),
    GRAINS_LEGUMES("حبوب وبقوليات", "Grain"),
    SPECIAL_PLANTS("نباتات عطرية وخاصة", "LocalFlorist")
}

enum class WateringRule(val labelArabic: String, val intervalDays: Int, val description: String) {
    DAILY("يومي", 1, "الري كل يوم مرة بواسطة جالون ووعاء صغير للأخذ من الجالون"),
    EVERY_3_DAYS("كل 3 أيام", 3, "الري كل ثلاث أيام مرة بواسطة جالون ووعاء صغير للأخذ من الجالون"),
    WEEKLY("أسبوعي", 7, "الري كل أسبوع مرة بواسطة جالون ووعاء صغير للأخذ من الجالون"),
    RAIN_SEASON("موسم الأمطار", 0, "مواسم هطول الأمطار وفيه تكثر الزراعة والاعتماد على المياه الطبيعية"),
    DRIP("ري بالتنقيط", 2, "الري بالتنقيط بواسطة أنابيب موصلة بخزان ماء صغير للري وقت الاحتياج")
}

data class PlantItem(
    val id: String,
    val name: String,
    val bookPage: Int,
    val category: PlantCategory,
    val description: String,
    val plantingDepth: String, // "قريبة من السطح" أو "منغمسة في التربة"
    val spaceNeeded: String, // "أحواض صغيرة", "أحواض مائية كبيرة", "أوعية وبلكونات", "شبوكات متسلقة"
    val wateringRule: WateringRule,
    val supportNeeded: Boolean, // دعائم وحبال للأغصان
    val climbing: Boolean, // متسلقة على الشبوكات
    val harvestType: String, // "تجنى مرة واحدة مع الشجرة", "تجنى مع بقاء شجرتها", "شجرة دائمة", "استصلاح الأغصان"
    val seedPreservationTip: String
)

data class BookChapter(
    val pageNumber: Int,
    val title: String,
    val subtitle: String? = null,
    val rawContent: String,
    val bulletPoints: List<String> = emptyList(),
    val importantNotice: String? = null,
    val isDedication: Boolean = false,
    val isCover: Boolean = false,
    val isIndex: Boolean = false,
    val isConclusion: Boolean = false
)

data class UserGardenPlant(
    val plantId: String,
    val plantName: String,
    val category: PlantCategory,
    val plantedDate: Long = System.currentTimeMillis(),
    val lastWateredDate: Long = System.currentTimeMillis(),
    val wateringRule: WateringRule,
    val notes: String = "",
    val isHarvested: Boolean = false
)
