package com.mlab.social.presentation.navigation.route

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.mlab.social.presentation.MainViewModel
import com.mlab.social.presentation.navigation.BottomNavItems

@Composable
fun HomePagerRoute(
    pagerState: PagerState,
    viewModel: MainViewModel,
    modifier: Modifier,
    bottomPadding: Dp
) {
    HorizontalPager(
        state = pagerState,
    ) { page ->
        when (BottomNavItems.entries[page]) {
            BottomNavItems.Dashboard -> Box(
                contentAlignment = Alignment.Center,
                modifier = modifier
            ) {
                Text("Dashboard")
            }

            BottomNavItems.Social -> Box(
                contentAlignment = Alignment.Center,
                modifier = modifier
            ) {
                Text("Social")
            }
        }
    }
}