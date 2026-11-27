/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.axion.sandbox.ui.motion

import androidx.compose.foundation.OverscrollEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.staticCompositionLocalOf

/** Tracks the visible page's native overscroll for same-gesture pager arbitration. */
internal class ContentScrollArbitration {
    private var active: OverscrollEffect? = null

    fun setActive(owner: OverscrollEffect) {
        active = owner
    }

    fun clearActive(owner: OverscrollEffect) {
        if (active === owner) active = null
    }

    fun captureActiveOwner(): OverscrollEffect? = active
}

internal val LocalContentScrollArbitration =
    staticCompositionLocalOf<ContentScrollArbitration?> { null }

/** Page index trong HorizontalPager (null = ngoai pager). */
internal val LocalSandboxPagerPageIndex =
    staticCompositionLocalOf<Int?> { null }

/** currentPage visible — chi page khop moi setActive. */
internal val LocalSandboxPagerVisiblePage =
    staticCompositionLocalOf<Int> { 0 }

/** Pager khong dang scroll ngang — Back selection chi khi settled. */
internal val LocalSandboxPagerSettled =
    staticCompositionLocalOf { true }

@Composable
internal fun RememberOverscrollArbitrationRegistration(
    effect: OverscrollEffect?,
) {
    val gate = LocalContentScrollArbitration.current
    val owner = effect
    val pageIndex = LocalSandboxPagerPageIndex.current
    val visiblePage = LocalSandboxPagerVisiblePage.current
    // Ngoai pager (pageIndex null): active nhu cu. Trong pager: chi page dang visible.
    val active = pageIndex == null || pageIndex == visiblePage
    DisposableEffect(gate, owner, active, pageIndex, visiblePage) {
        if (gate == null || owner == null) {
            return@DisposableEffect onDispose { }
        }
        if (active) {
            gate.setActive(owner)
        } else {
            gate.clearActive(owner)
        }
        onDispose {
            gate.clearActive(owner)
        }
    }
}
