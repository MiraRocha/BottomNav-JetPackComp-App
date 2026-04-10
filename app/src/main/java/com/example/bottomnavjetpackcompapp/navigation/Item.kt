package com.example.bottomnavjetpackcompapp.navigation

import androidx.compose.ui.graphics.vector.ImageVector

// 'open' allows this class to be inherited
// and its members overridden (Kotlin classes are final by default)
open class Item (
    val path: String,
    val title: String,
    val icon: ImageVector

    )