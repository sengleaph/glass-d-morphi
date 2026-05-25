package com.sifu.myglasssi.domain.model

import androidx.annotation.DrawableRes

data class QuickAction(
    @DrawableRes val icon: Int,
    val label: String,
    val onClick: () -> Unit,
)