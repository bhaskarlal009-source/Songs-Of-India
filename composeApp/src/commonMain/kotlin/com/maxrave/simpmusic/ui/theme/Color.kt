package com.maxrave.simpmusic.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

// ===== Brand (Songs of India Premium) =====

/**
 * Brand seed color (Antique Gold). Used when deriving custom/dynamic palettes — see [AppTheme].
 */
val seed = Color(0xFFD7B66D)

// Core brand & cultural heritage palette from Songs of India Premium design system.
val soiInkBlack = Color(0xFF070711)
val soiMidnightNavy = Color(0xFF101024)
val soiNavyDim = Color(0xFF0B0B1A)
val soiNavyLowest = Color(0xFF0D0D1E)
val soiNavyLow = Color(0xFF1A1A2E)
val soiNavyContainer = Color(0xFF24233B)
val soiNavyHigh = Color(0xFF2F2E44)
val soiWarmIvory = Color(0xFFF4EFE5)
val soiLavenderMist = Color(0xFFC6C4DF)
val soiAntiqueGold = Color(0xFFD7B66D)
val soiAntiqueGoldLight = Color(0xFFB79555)
val soiMutedTerracotta = Color(0xFFB66B4D)
val soiTerracottaLight = Color(0xFF904B2E)
val soiHeritageGreen = Color(0xFF315D4A)
val soiHeritageGreenLight = Color(0xFF214F3D)
val soiOutlineDark = Color(0xFF908EA8)
val soiOutlineVariantDark = Color(0xFF45455B)

val soiWarmAlabaster = Color(0xFFFDF9F0)
val soiAlabasterDim = Color(0xFFDDDAD1)
val soiParchmentLow = Color(0xFFF7F3EA)
val soiParchment = Color(0xFFF1EEE5)
val soiParchmentHigh = Color(0xFFECE8DF)
val soiDeepMidnightNavy = Color(0xFF14162E)
val soiCharcoalMuted = Color(0xFF46464D)
val soiOutlineLight = Color(0xFF77767E)
val soiOutlineVariantLight = Color(0xFFC8C5CE)

val soiError = Color(0xFFBA1A1A)
val soiOnError = Color(0xFFFFFFFF)

// ===== Semantic colors (not derivable from the color scheme) =====

/** Liked/favorite state (heart buttons, favorite tiles). */
val favoriteColor = Color(0xFFFF4081)

/** Currently playing lyric line (Antique Gold). */
val lyricActiveColor = soiAntiqueGold

val shimmerBackground = Color(0x7E24233B)
val shimmerLine = Color(0xFF45455B)

// Light-theme counterparts of the shimmer tokens.
val shimmerBackgroundLight = Color(0x7EDDDAD1)
val shimmerLineLight = Color(0xFFC8C5CE)

val overlay = Color(0x32101024)
val blackMoreOverlay = Color(0x99070711)

// ===== Desktop shell =====
// Spotify-style layering for the desktop window: the window itself takes the extreme, panels
// step one shade back towards the middle so they read as raised. The light panel is not here —
// it comes from colorScheme.surfaceContainer, which already sits at the right distance.

val desktopWindowDark = soiInkBlack
val desktopWindowLight = Color(0xFFFFFFFF)
// Under the AMOLED theme the panels go pure black with the window, like every other page.
val desktopPanelDark: Color
    @Composable @ReadOnlyComposable
    get() = if (LocalIsAmoled.current) Color.Black else soiMidnightNavy

// ===== Legacy — do not add new usages =====

/**
 * Old M3 primary (lavender). Kept only for the SettingScreen storage bar,
 * which stays untouched by owner's decision.
 */
@Deprecated("Legacy storage bar color only — use MaterialTheme.colorScheme.primary in new code")
val md_theme_dark_primary = Color(0xFFB2C5FF)
