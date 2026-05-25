package com.sifu.myglasssi.local

import androidx.compose.runtime.remember
import com.sifu.myglasssi.R
import com.sifu.myglasssi.domain.model.CarouselItem

val banners = listOf(
    CarouselItem(
        image = R.drawable.im_metfone,
        title = "Low-Interest Loans",
        subtitle = "Apply in minutes",
    ) { /* onClick */ },
    CarouselItem(
        image = R.drawable.im_security,
        title = "FX Promotions",
        subtitle = "Best USD/KHR rates this week",
    ) { /* onClick */ },
    CarouselItem(
        image = R.drawable.im_wonder_pass,
        title = "New Visa Platinum",
        subtitle = "Earn cashback on every swipe",
    ) { /* onClick */ },
)


//onClickAutoScrollCarousel(
//items = banners,
//autoScrollDelay = 4000L,
//height = 170.dp,
//)height