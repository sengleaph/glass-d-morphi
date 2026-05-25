package com.sifu.myglasssi.domain.model

import androidx.annotation.DrawableRes

data class SchoolItem(
    @DrawableRes val icon: Int,
    val name: String,
    val description: String? = null,
    val onClick: () -> Unit = {},
)