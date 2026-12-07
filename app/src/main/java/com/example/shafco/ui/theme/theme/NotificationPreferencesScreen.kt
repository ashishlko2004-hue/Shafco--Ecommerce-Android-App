package com.example.shafco.ui.theme.theme

import androidx.compose.runtime.Composable

@Composable
fun NotificationPreferencesScreen(
    onBackClick: () -> Unit = {}
) {
    NotificationPreferances(onBackClick = onBackClick)
}
