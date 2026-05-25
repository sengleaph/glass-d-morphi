package com.sifu.myglasssi.ui.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sifu.myglasssi.ui.theme.KhrColor
import com.sifu.myglasssi.ui.theme.UsdColor
import io.github.fletchmckee.liquid.LiquidState
import io.github.fletchmckee.liquid.liquid

@Composable
fun BalanceCard(
    usdAmount: Double,
    khrAmount: Double,
    exchangeRate: Double = 4100.0,   // 1 USD ≈ 4,100 KHR
    modifier: Modifier = Modifier,
    liquidState: LiquidState,
) {
    val khrInUsd = khrAmount / exchangeRate
    val total = usdAmount + khrInUsd
    val usdPercent = if (total > 0) (usdAmount / total).toFloat() else 0f
    val khrPercent = 1f - usdPercent

    // Animate the arc sweep
    val animatedUsd by animateFloatAsState(
        targetValue = usdPercent,
        animationSpec = tween(durationMillis = 800),
        label = "usdArc"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp,)
            .liquid(liquidState) {
                curve = 1f
                frost = 10.dp
                edge = 0.1f
                tint = Color.White.copy(alpha = 0.03f)
                shape = RoundedCornerShape(20.dp)
            },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // LEFT — Dual-arc circular progress
            DualCurrencyProgress(
                usdPercent = animatedUsd,
                modifier = Modifier.size(110.dp),
            )

            Spacer(modifier = Modifier.width(20.dp))

            // RIGHT — Currency amounts
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                CurrencyRow(
                    indicatorColor = UsdColor,
                    label = "USD",
                    amount = usdAmount,
                    percent = usdPercent,
                )
                Divider(color = Color(0xFFEFEFEF), thickness = 1.dp)
                CurrencyRow(
                    indicatorColor = KhrColor,
                    label = "KHR",
                    amount = khrAmount,
                    percent = khrPercent,
                )
            }
        }
    }
}

@Composable
private fun DualCurrencyProgress(
    usdPercent: Float,
    modifier: Modifier = Modifier,
) {
    val khrPercent = 1f - usdPercent
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 14.dp.toPx()
            val gapDeg = 6f   // visual gap between the two arcs

            val usdSweep = (usdPercent * 360f - gapDeg).coerceAtLeast(0f)
            val khrSweep = (khrPercent * 360f - gapDeg).coerceAtLeast(0f)

            // USD arc — starts at top (-90°), sweeps clockwise
            drawArc(
                color = UsdColor,
                startAngle = -90f + gapDeg / 2,
                sweepAngle = usdSweep,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )

            // KHR arc — continues after USD
            drawArc(
                color = KhrColor,
                startAngle = -90f + usdPercent * 360f + gapDeg / 2,
                sweepAngle = khrSweep,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }

        // Center label
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "${(usdPercent * 100).toInt()}%",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
            )
            Text(
                text = "USD",
                fontSize = 11.sp,
                color = Color.White,
            )
        }
    }
}

@Composable
private fun CurrencyRow(
    indicatorColor: Color,
    label: String,
    amount: Double,
    percent: Float,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        // Color indicator dot
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(indicatorColor, CircleShape),
        )
        Spacer(modifier = Modifier.width(10.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.White,
            )
            Text(
                text = formatCurrency(amount, label),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
            )
        }

        Text(
            text = "${(percent * 100).toInt()}%",
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = indicatorColor,
        )
    }
}

private fun formatCurrency(amount: Double, currency: String): String = when (currency) {
    "USD" -> "$${"%,.2f".format(amount)}"
    "KHR" -> "៛${"%,.0f".format(amount)}"
    else -> amount.toString()
}

