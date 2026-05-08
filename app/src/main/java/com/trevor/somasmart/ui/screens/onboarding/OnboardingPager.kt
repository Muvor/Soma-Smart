package com.trevor.somasmart.ui.screens.onboarding

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch

@Composable
fun OnboardingPager(
    onOnboardingComplete: () -> Unit,
    onSkip: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        when (page) {
            0 -> OnboardingScreen1(
                onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(1)
                    }
                },
                onSkip = onSkip
            )
            1 -> OnboardingScreen2(
                onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(2)
                    }
                },
                onSkip = onSkip
            )
            2 -> OnboardingScreen3(
                onNext = onOnboardingComplete,
                onSkip = onSkip
            )
        }
    }
}
