package com.pph.uicomponents.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import com.pph.uicomponents.theme.tokens.DelictumDimens
import com.pph.uicomponents.theme.tokens.DelictumDimensImpl
import com.pph.uicomponents.theme.tokens.DelictumShapesImpl
import com.pph.uicomponents.theme.tokens.DelictumTypography
import com.pph.uicomponents.theme.tokens.DelictumTypographyImpl

private val DarkColorScheme = darkColorScheme(
    primary = Blue80, secondary = BlueGrey80, tertiary = Yellow80
)

private val LightColorScheme = lightColorScheme(
    primary = Blue40, secondary = BlueGrey40, tertiary = Yellow40
)

private val LocalDelictumDimens = staticCompositionLocalOf { DelictumDimens() }
private val LocalDelictumShapes = staticCompositionLocalOf { Shapes() }
private val LocalDelictumTypography = staticCompositionLocalOf { DelictumTypography() }

@Composable
fun DelictumTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    CompositionLocalProvider(
        LocalDelictumDimens provides DelictumDimensImpl,
        LocalDelictumShapes provides DelictumShapesImpl,
        LocalDelictumTypography provides DelictumTypographyImpl
    ) {
        MaterialTheme(
            colorScheme = colorScheme, content = content
        )
    }
}


object DelictumTheme {
    val dimens: DelictumDimens
        @Composable get() = LocalDelictumDimens.current

    val shapes: Shapes
        @Composable get() = LocalDelictumShapes.current

    val typography: DelictumTypography
        @Composable get() = LocalDelictumTypography.current
}