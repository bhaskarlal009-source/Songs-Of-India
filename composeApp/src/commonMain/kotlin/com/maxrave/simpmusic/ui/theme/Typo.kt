package com.maxrave.simpmusic.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.Font
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.playfair_display_medium
import simpmusic.composeapp.generated.resources.playfair_display_semibold
import simpmusic.composeapp.generated.resources.raleway_medium
import simpmusic.composeapp.generated.resources.raleway_regular
import simpmusic.composeapp.generated.resources.raleway_semibold
import simpmusic.composeapp.generated.resources.red_hat_mono_medium
import simpmusic.composeapp.generated.resources.red_hat_mono_regular

/** Primary UI and body font family (Raleway — SIL OFL 1.1). */
@Composable
fun fontFamily(): FontFamily =
    FontFamily(
        Font(Res.font.raleway_regular, FontWeight.Normal, FontStyle.Normal),
        Font(Res.font.raleway_medium, FontWeight.Medium, FontStyle.Normal),
        Font(Res.font.raleway_semibold, FontWeight.SemiBold, FontStyle.Normal),
        Font(Res.font.raleway_semibold, FontWeight.Bold, FontStyle.Normal),
    )

/** Editorial display and heading font family (Playfair Display — SIL OFL 1.1). */
@Composable
fun displayFontFamily(): FontFamily =
    FontFamily(
        Font(Res.font.playfair_display_medium, FontWeight.Normal, FontStyle.Normal),
        Font(Res.font.playfair_display_medium, FontWeight.Medium, FontStyle.Normal),
        Font(Res.font.playfair_display_semibold, FontWeight.SemiBold, FontStyle.Normal),
        Font(Res.font.playfair_display_semibold, FontWeight.Bold, FontStyle.Normal),
    )

/** Monospace font family for tabular durations and timecodes (Red Hat Mono — SIL OFL 1.1). */
@Composable
fun monoFontFamily(): FontFamily =
    FontFamily(
        Font(Res.font.red_hat_mono_regular, FontWeight.Normal, FontStyle.Normal),
        Font(Res.font.red_hat_mono_medium, FontWeight.Medium, FontStyle.Normal),
    )

/**
 * When true, [typo] keeps the original always-light text colors (pure white titles, #A8A8A8 body)
 * regardless of theme. Immersive screens drawn over dark artwork provide `true` so their text stays
 * readable at light theme. Everything else leaves it false and gets theme-aware colors.
 */
val LocalForceDarkText = staticCompositionLocalOf { false }

@Composable
fun typo(
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    forceDark: Boolean = LocalForceDarkText.current,
): Typography {
    val bodyFontFamily = fontFamily()
    val headingFontFamily = displayFontFamily()

    // Titles were pure white, everything else muted gray (#A8A8A8) in the old dark-only palette.
    // forceDark keeps that; otherwise both come from the scheme (theme-aware light/dark).
    val titleColor = if (forceDark) soiWarmIvory else colorScheme.onBackground
    val bodyColor = if (forceDark) soiLavenderMist else colorScheme.onSurfaceVariant

    // Right-to-left layouts only. Compose gives every paragraph the layout's direction unless told
    // otherwise (TextStyle.resolveTextDirection), so a Latin title or URL was laid out right-to-left:
    // its closing punctuation jumped to the front, and titles mixing Latin with Hebrew came out
    // scrambled. Content lets each paragraph take its direction from its own text. Content alone
    // would also move Latin text to the left edge, so Right keeps it on the layout's start edge,
    // where a TextView keeps it with gravity START.
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val textDirection = if (rtl) TextDirection.Content else TextDirection.Unspecified
    val textAlign = if (rtl) TextAlign.Right else TextAlign.Unspecified

    val typo =
        Typography(
            /***
             * This typo().is use for the title of the Playlist, Artist, Song, Album, etc. in Home, Mood, Genre, Playlist, etc.
             */
            titleSmall =
                TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 18.sp,
                    letterSpacing = 0.1.sp,
                    fontFamily = bodyFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            titleMedium =
                TextStyle(
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 22.sp,
                    fontFamily = bodyFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            titleLarge =
                TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 30.sp,
                    letterSpacing = (-0.2).sp,
                    fontFamily = headingFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            bodySmall =
                TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 16.sp,
                    letterSpacing = 0.2.sp,
                    fontFamily = bodyFontFamily,
                    color = bodyColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            bodyMedium =
                TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 20.sp,
                    letterSpacing = 0.15.sp,
                    fontFamily = bodyFontFamily,
                    color = bodyColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            bodyLarge =
                TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 22.sp,
                    fontFamily = bodyFontFamily,
                    color = bodyColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            displayLarge =
                TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 34.sp,
                    letterSpacing = (-0.3).sp,
                    fontFamily = headingFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            headlineMedium =
                TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 26.sp,
                    fontFamily = bodyFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            headlineLarge =
                TextStyle(
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 30.sp,
                    fontFamily = bodyFontFamily,
                    color = titleColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            labelMedium =
                TextStyle(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 20.sp,
                    letterSpacing = 0.2.sp,
                    fontFamily = bodyFontFamily,
                    color = bodyColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            labelSmall =
                TextStyle(
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 18.sp,
                    letterSpacing = 0.2.sp,
                    fontFamily = bodyFontFamily,
                    color = bodyColor,
                    textDirection = textDirection,
                    textAlign = textAlign,
                ),
            // ...
        )
    return typo
}
