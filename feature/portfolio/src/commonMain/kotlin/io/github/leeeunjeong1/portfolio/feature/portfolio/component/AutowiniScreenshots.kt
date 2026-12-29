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
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioSection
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
internal fun AuctionwiniScreenshots(seller: Boolean) {
    if (seller) {
        Screenshot(Res.drawable.auctionwini_carhistory, "카히스토리 조회 및 매물 등록", Modifier)
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Screenshot(Res.drawable.auctionwini_home, "경매 메인", Modifier.weight(1f))
            Screenshot(Res.drawable.auctionwini_list, "경매 차량 목록", Modifier.weight(1f))
            Screenshot(Res.drawable.auctionwini_shorts, "Shorts 영상 탐색", Modifier.weight(1f))
        }
    }
}

@Composable
internal fun PicALocaScreenshot() {
    Screenshot(
        Res.drawable.picaloca_map_search,
        "지도에서 주변 사진과 인기 키워드 검색",
        Modifier,
        aspectRatio = 512f / 910f,
    )
}

@Composable
internal fun SavingsScreenshots() {
    val screens = listOf(
        Res.drawable.savings_screen_1 to "예금상품 비교",
        Res.drawable.savings_screen_2 to "예금상품 필터",
        Res.drawable.savings_screen_3 to "금융회사 목록",
        Res.drawable.savings_screen_4 to "서비스 정보",
    )
    BoxWithConstraints {
        val columns = if (maxWidth < 680.dp) 2 else 4
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            screens.chunked(columns).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { (resource, caption) ->
                        Screenshot(resource, caption, Modifier.weight(1f), aspectRatio = 512f / 1010f)
                    }
                }
            }
        }
    }
}

@Composable
internal fun SideProjectScreenshots(projectId: String) {
    when (projectId) {
        "moazip" -> PortfolioSection("앱 화면") {
            val screens = listOf(
                Res.drawable.moazip_home to "순자산 대시보드",
                Res.drawable.moazip_assets to "자산 목록",
                Res.drawable.moazip_add_asset to "자산 추가",
                Res.drawable.moazip_records to "월별 자산 기록",
                Res.drawable.moazip_settings to "우리 집 설정",
            )
            BoxWithConstraints {
                val columns = if (maxWidth < 680.dp) 2 else 3
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    screens.chunked(columns).forEach { row ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            row.forEach { (resource, caption) ->
                                Screenshot(resource, caption, Modifier.weight(1f), aspectRatio = 899f / 1748f)
                            }
                            repeat(columns - row.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                }
            }
        }
        "santa-party" -> PortfolioSection("게임 화면") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Screenshot(Res.drawable.santa_tv_play, "TV 진행 화면", Modifier, wide = true, aspectRatio = 1280f / 800f)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Screenshot(Res.drawable.santa_phone_play, "휴대폰 리모컨", Modifier.weight(1f), aspectRatio = 780f / 1400f)
                    Screenshot(Res.drawable.santa_phone_pick, "1등의 선물 선택", Modifier.weight(1f), aspectRatio = 780f / 1400f)
                }
            }
        }
        "ycheck" -> PortfolioSection("앱 화면") {
            Screenshot(Res.drawable.ycheck_preview, "로그인, QR 출석 체크와 출석 현황", Modifier, wide = true, aspectRatio = 1150f / 365f)
        }
        "gual" -> PortfolioSection("앱 화면") {
            Screenshot(Res.drawable.gual_preview, "카카오 로그인, 파티 매칭과 구독 결제일 관리", Modifier, wide = true, aspectRatio = 1892f / 738f)
        }
        "firetalk" -> PortfolioSection("앱 화면") {
            Screenshot(Res.drawable.firetalk_preview, "친구 목록, 실시간 채팅과 프로필 수정", Modifier, wide = true, aspectRatio = 1410f / 583f)
        }
        "pp" -> PortfolioSection("앱 화면") {
            Screenshot(Res.drawable.pp_preview, "공개 게시물, 프로필, 비공개 일기", Modifier, wide = true, aspectRatio = 548f / 329f)
        }
        "gptalk" -> PortfolioSection("앱 화면") {
            Screenshot(Res.drawable.gptalk_preview, "채팅, 응답 설정과 메시지 공유", Modifier, wide = true, aspectRatio = 1280f / 609f)
        }
        "harry-potter-spells" -> PortfolioSection("앱 화면") {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Screenshot(Res.drawable.spells_list, "주문 목록", Modifier.weight(1f), aspectRatio = 368f / 796f)
                Screenshot(Res.drawable.spells_search, "주문 검색 결과", Modifier.weight(1f), aspectRatio = 368f / 796f)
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
    aspectRatio: Float = if (wide) 2160f / 996f else 1080f / 2094f,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Image(
            painter = painterResource(resource),
            contentDescription = caption,
            modifier = Modifier.widthIn(max = if (wide) 560.dp else 260.dp)
                .fillMaxWidth()
                .aspectRatio(aspectRatio)
                .clip(RoundedCornerShape(12.dp)),
        )
        Text(caption, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
