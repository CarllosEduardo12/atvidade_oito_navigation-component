package com.example.bookstore.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val description: String,
    val price: Double,
    val category: String,
    val pages: Int,
    val rating: Float,
    var isFavorite: Boolean = false
) : Parcelable
