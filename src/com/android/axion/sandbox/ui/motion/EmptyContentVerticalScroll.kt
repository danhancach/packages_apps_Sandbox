/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.axion.sandbox.ui.motion

import androidx.compose.foundation.OverscrollEffect
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.rememberOverscrollEffect
import androidx.compose.foundation.scrollableArea
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Keeps empty/loading content vertically draggable for the collapsing header. */
@Composable
fun Modifier.emptyContentVerticalScroll(
    overscrollEffect: OverscrollEffect? = rememberOverscrollEffect(),
): Modifier {
    val state = rememberScrollableState { 0f }
    return scrollableArea(
        state = state,
        orientation = Orientation.Vertical,
        overscrollEffect = overscrollEffect,
    )
}
