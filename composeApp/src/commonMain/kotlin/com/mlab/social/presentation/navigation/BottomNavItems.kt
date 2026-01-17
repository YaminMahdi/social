package com.mlab.social.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavItems(val icon: ImageVector) {
    Dashboard(Icons.Rounded.Home),
    Social(Icons.Rounded.Person)
}