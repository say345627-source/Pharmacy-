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
                bodySystemName = "مضادات الالتهاب ومسكنات الألم (NSAIDs & Analgesics)",
                bodySystemIcon = Icons.Default.Psychology,
                mnemonicTag = "آلية العمل: تثبيط إنزيمات أكسدة السيكلووكسيجيناز (COX) وتقليل تصنيع البروستاغلاندينات المسؤولة عن الألم والالتهاب."
            )
            category.contains("المضادات") || category.contains("العدوى") -> ClinicalVisualInfo(
                bodySystemName = "مضادات العدوى ومضادات الميكروبات (Anti-infectives)",
                bodySystemIcon = Icons.Default.BugReport,
                mnemonicTag = "آلية العمل: تعطيل تخليق جدار الخلية البكتيرية أو تثبيط تخليق البروتينات الحيوية الخاصة بالجراثيم والفطريات."
            )
            category.contains("الهضمي") -> ClinicalVisualInfo(
                bodySystemName = "أدوية الجهاز الهضمي (Gastrointestinal Agents)",
                bodySystemIcon = Icons.Default.Kitchen,
                mnemonicTag = "آلية العمل: تثبيط مضخة البروتون الهيدروجينية، تعديل حموضة المعدة، وتعديل حركية الأمعاء."
            )
            category.contains("التنفسي") || category.contains("التحسس") -> ClinicalVisualInfo(
                bodySystemName = "أدوية الجهاز التنفسي ومضادات الهيستامين (Respiratory & Antihistamines)",
                bodySystemIcon = Icons.Default.Air,
                mnemonicTag = "آلية العمل: تحفيز مستقبلات بيتا-2 لتوسيع القصبات، أو غلق مستقبلات الهيستامين H1 لمنع الاستجابة التحسسية."
            )
            category.contains("القلب") || category.contains("الضغط") || category.contains("الدهون") -> ClinicalVisualInfo(
                bodySystemName = "أدوية القلب والأوعية والدهون (Cardiovascular & Statins)",
                bodySystemIcon = Icons.Default.Favorite,
                mnemonicTag = "آلية العمل: حجب قنوات الكالسيوم، تثبيط إنزيم HMG-CoA reductase لخفض الكولسترول، أو منع تأثير الأنجيوتنسين."
            )
            category.contains("السكري") || category.contains("الغدد") -> ClinicalVisualInfo(
                bodySystemName = "أدوية الغدد الصم والسكري (Endocrine & Antidiabetics)",
                bodySystemIcon = Icons.Default.WaterDrop,
                mnemonicTag = "آلية العمل: تحفيز إفراز الإنسولين، زيادة حساسية الخلايا للإنسولين، أو تثبيط إعادة امتصاص الجلوكوز كلوياً."
            )
            category.contains("الجلدية") -> ClinicalVisualInfo(
                bodySystemName = "العوامل الجلدية والموضعية (Topical & Dermatological)",
                bodySystemIcon = Icons.Default.Spa,
                mnemonicTag = "آلية العمل: تقليل الالتهاب الموضعي عبر الكورتيزون الموضعي، أو القضاء على الأغشية الخلوية للفطريات."
            )
            else -> ClinicalVisualInfo(
                bodySystemName = "المكملات الغذائية والفيتامينات (Vitamins & Supplements)",
                bodySystemIcon = Icons.Default.EnergySavingsLeaf,
                mnemonicTag = "آلية العمل: تعويض النقص الحيوي، دعم التفاعلات الإنزيمية الخلوية، وتقوية المناعة."
            )
        }
    }
}
