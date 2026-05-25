package com.sifu.myglasssi.domain.model

import androidx.annotation.DrawableRes

data class CarouselItem(
    @DrawableRes val image: Int,
    val title: String? = null,
    val subtitle: String? = null,
    val onClick: () -> Unit = {},
)