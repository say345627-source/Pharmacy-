package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class ClinicalVisualInfo(
    val bodySystemName: String,
    val bodySystemIcon: ImageVector,
    val mnemonicTag: String
)

object ClinicalVisualHelper {
    fun getVisualInfo(category: String): ClinicalVisualInfo {
        return when {
            category.contains("مسكنات") || category.contains("حرارة") -> ClinicalVisualInfo(
                bodySystemName = "الجهاز العصبي والعضلي",
                bodySystemIcon = Icons.Default.Psychology,
                mnemonicTag = "مفتاح الربط: تخفيف الألم، إيقاف إشارات الألم العصبية وخفض حرارة الجسم"
            )
            category.contains("المضادات") || category.contains("العدوى") -> ClinicalVisualInfo(
                bodySystemName = "محاربة الجراثيم والميكروبات",
                bodySystemIcon = Icons.Default.BugReport,
                mnemonicTag = "مفتاح الربط: تدمير جدار الخلية البكتيرية أو تثبيط تكاثرها"
            )
            category.contains("الهضمي") -> ClinicalVisualInfo(
                bodySystemName = "الجهاز الهضمي والمعوي",
                bodySystemIcon = Icons.Default.Kitchen,
                mnemonicTag = "مفتاح الربط: تعديل حموضة المعدة، حماية الجدار المخاطي وتنظيم الحركة"
            )
            category.contains("التنفسي") || category.contains("التحسس") -> ClinicalVisualInfo(
                bodySystemName = "الجهاز التنفسي والقصبات",
                bodySystemIcon = Icons.Default.Air,
                mnemonicTag = "مفتاح الربط: استرخاء عضلات القصبات، فتح المجاري الهوائية وإيقاف الهيستامين"
            )
            category.contains("القلب") || category.contains("الضغط") || category.contains("الدهون") -> ClinicalVisualInfo(
                bodySystemName = "القلب والأوعية الدموية",
                bodySystemIcon = Icons.Default.Favorite,
                mnemonicTag = "مفتاح الربط: توسيع الأوعية، تقليل العبء على عضلة القلب وخفض الشحوم"
            )
            category.contains("السكري") || category.contains("الغدد") -> ClinicalVisualInfo(
                bodySystemName = "الغدد الصم وتوازن الأيض",
                bodySystemIcon = Icons.Default.WaterDrop,
                mnemonicTag = "مفتاح الربط: تحفيز الإنسولين، طرح الجلوكوز الزائد وتنظيم هرمونات الجسم"
            )
            category.contains("الجلدية") -> ClinicalVisualInfo(
                bodySystemName = "الجلد والأنسجة الخارجية",
                bodySystemIcon = Icons.Default.Spa,
                mnemonicTag = "مفتاح الربط: تثبيط الاستجابة المناعية الموضعية والقضاء على الفطريات"
            )
            else -> ClinicalVisualInfo(
                bodySystemName = "الفيتامينات والمغذيات الحيوية",
                bodySystemIcon = Icons.Default.EnergySavingsLeaf,
                mnemonicTag = "مفتاح الربط: دعم الإنزيمات الحيوية، تعزيز المناعة وبناء الخلايا"
            )
        }
    }
}
