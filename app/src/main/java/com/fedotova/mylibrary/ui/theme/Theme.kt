package com.fedotova.mylibrary.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MyLibraryTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = LibraryPrimary,
            secondary = LibrarySecondary,
            tertiary = LibraryAccent,
            background = LibraryBackground,
            surface = LibrarySurface,
            onPrimary = Color.White,
            onSecondary = Color.White,
            onBackground = LibraryTextPrimary,
            onSurface = LibraryTextPrimary,
            primaryContainer = LibraryPrimaryContainer,
            onPrimaryContainer = LibraryTextPrimary,
            secondaryContainer = LibrarySecondaryContainer,
            onSecondaryContainer = LibraryTextSecondary,
            error = LibraryError,
            onError = Color.White
        ),
        typography = Typography(),
        content = content
    )
}