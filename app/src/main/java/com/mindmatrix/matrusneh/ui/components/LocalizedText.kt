package com.mindmatrix.matrusneh.ui.components

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

@Composable
fun localizedText(
    kannadaEnabled: Boolean,
    @StringRes englishRes: Int,
    kannadaText: String,
): String = if (kannadaEnabled) kannadaText else stringResource(englishRes)

@Composable
fun localizedText(
    kannadaEnabled: Boolean,
    @StringRes englishRes: Int,
    vararg englishArgs: Any,
    kannadaText: String,
): String = if (kannadaEnabled) kannadaText else stringResource(englishRes, *englishArgs)
