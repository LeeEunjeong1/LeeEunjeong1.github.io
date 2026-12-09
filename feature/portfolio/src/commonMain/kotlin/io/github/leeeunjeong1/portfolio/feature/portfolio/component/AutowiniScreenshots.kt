package io.github.leeeunjeong1.portfolio.feature.portfolio.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import io.github.leeeunjeong1.portfolio.feature.portfolio.resources.*
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
internal fun AutowiniScreenshots(seller: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (seller) {
            Screenshot(Res.drawable.autowini_seller_recording, "차량 동영상 촬영", Modifier, wide = true)
            Screenshot(Res.drawable.autowini_seller_masking, "말소증 마스킹 기능 예시", Modifier)
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Screenshot(Res.drawable.autowini_buyer_list, "차량 목록", Modifier.weight(1f))
                Screenshot(Res.drawable.autowini_buyer_detail, "차량 상세", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun Screenshot(
    resource: DrawableResource,
    caption: String,
    modifier: Modifier,
    wide: Boolean = false,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Image(
            painter = painterResource(resource),
            contentDescription = caption,
            modifier = Modifier.widthIn(max = if (wide) 560.dp else 260.dp)
                .fillMaxWidth()
                .aspectRatio(if (wide) 2160f / 996f else 1080f / 2094f)
                .clip(RoundedCornerShape(12.dp)),
        )
        Text(caption, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
