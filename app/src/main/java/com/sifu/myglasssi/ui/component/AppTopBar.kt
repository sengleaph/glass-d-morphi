package com.sifu.myglasssi.ui.component

import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.fletchmckee.liquid.LiquidState
import io.github.fletchmckee.liquid.liquid

@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    leadingIcon: Painter? = null,
    actionIcon: Painter? = null,
    onActionClick: (() -> Unit)? = null,
    contentColor: Color = Color.White,
    centerTitle: Boolean = true,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(56.dp)
            .padding(horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(48.dp),
            contentAlignment = Alignment.Center
        ) {
            if (leadingIcon != null) {
                IconButton(onClick = { }) {
                    Image(
                        painter = leadingIcon,
                        contentDescription = "Leading",
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            color = contentColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = if (centerTitle) TextAlign.Center else TextAlign.Start,
        )

        Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
            if (actionIcon != null) {
                IconButton(onClick = { onActionClick?.invoke() }) {
                    Image(
                        painter = actionIcon,
                        contentDescription = "Action",
                    )
                }
            }
        }
    }
}