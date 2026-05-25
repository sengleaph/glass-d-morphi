package com.sifu.myglasssi.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sifu.myglasssi.R
import com.sifu.myglasssi.local.GriddyActions
import com.sifu.myglasssi.local.banners
import com.sifu.myglasssi.local.schools
import com.sifu.myglasssi.ui.component.AppTopBar
import com.sifu.myglasssi.ui.component.BalanceCard
import com.sifu.myglasssi.ui.component.QuickActionGrid
import com.sifu.myglasssi.ui.component.Recommended
import com.sifu.myglasssi.ui.component.SchoolList
import io.github.fletchmckee.liquid.liquefiable
import io.github.fletchmckee.liquid.liquid
import io.github.fletchmckee.liquid.rememberLiquidState

@Composable
fun HomePage() {
    val scrollState = rememberScrollState()
    val liquidState = rememberLiquidState()

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_app),
            contentDescription = null,
            modifier = Modifier.matchParentSize().liquefiable(liquidState),
            contentScale = ContentScale.Crop
        )
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                AppTopBar(
                    title = "ACLEDA",
                    leadingIcon = painterResource(R.drawable.ic_app),
                    actionIcon = painterResource(R.drawable.ic_khqr),
                    onActionClick = { /* open search */ },
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier.padding(paddingValues)
            ) {
                Column(
                    modifier = Modifier.verticalScroll(scrollState)
                ) {
                    BalanceCard(
                        modifier = Modifier.padding(top = 10.dp),
                        usdAmount = 1250.50,
                        khrAmount = 8_200_000.0,
                        exchangeRate = 4100.0,
                        liquidState= liquidState,
                    )

                    QuickActionGrid(
                        actions = GriddyActions,
                        modifier = Modifier.padding(20.dp),
                        liquidState = liquidState,
                    )

                    Recommended(
                        items = banners,
                        autoScrollDelay = 4000L,
                        height = 170.dp,
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                            .liquid(liquidState) {
                                frost = 5.dp
                                tint = Color.White.copy(alpha = 0.02f)
                                shape = RoundedCornerShape(40.dp)
                            }
                    ) {
                        SchoolList(items = schools)
                    }
                }
            }
        }
    }
}