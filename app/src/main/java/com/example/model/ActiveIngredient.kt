package com.example.model

data class ActiveIngredient(
    val id: Int,
    val activeIngredientEn: String,
    val activeIngredientAr: String,
    val category: String,
    val dosageForms: List<String>,
    val iconType: String, // "tablet", "capsule", "syrup", "cream", "injection", "inhaler", "drops"
    val primaryUse: String,
    val practicalNote: String
)
