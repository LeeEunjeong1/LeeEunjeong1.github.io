package io.github.leeeunjeong1.portfolio.feature.portfolio.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioCard
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioSection

private val workflows = listOf(
    "프로젝트 규칙을 먼저 공유" to
        "CLAUDE.md와 AGENTS.md에 모듈 구조와 코드 작성 규칙을 정리하고, POLICY.md에 작업 정책을 기록해 AI가 기존 프로젝트의 기준을 참고하도록 했습니다.",
    "디자인을 Compose 화면으로 옮기기" to
        "Figma MCP로 화면의 간격과 컴포넌트 구성을 가져와 Compose 레이아웃을 구현할 때 참고했습니다.",
    "기기에서 직접 확인한 테스트 초안" to
        "Claude Code로 만든 Appium 스크립트를 기기에서 실행했습니다. 화면 뒤에 가려진 iOS 메뉴도 검색돼 실제로 보이는 요소만 선택하도록 수정했습니다.",
    "릴리즈 준비와 배포 범위 구분" to
        "릴리즈 노트 작성, 버전 변경, 이슈 생성을 Skills로 묶었습니다. CI/CD는 QA 배포와 Google Play 내부 테스트까지만 자동화하고 일반 사용자 출시는 제외했습니다.",
)

@Composable
internal fun AiWorkflowSection(compact: Boolean) = PortfolioSection("AI 활용과 검증") {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("선택한 차량과 열린 차량의 일치 여부 검증", fontSize = 22.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold)
        Text(
            "Claude Code로 만든 Appium 테스트가 상세 화면을 열어도, 사용자가 선택한 차량이 맞는지는 별도로 확인해야 합니다. " +
                "목록과 상세의 매물번호를 비교하고, 기대값을 일부러 다른 번호로 바꿔 해당 단계에서 테스트가 실패하는지 직접 확인했습니다.",
            fontSize = 18.sp,
            lineHeight = 29.sp,
        )
        workflows.chunked(if (compact) 1 else 2).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                row.forEach { (title, description) ->
                    Column(Modifier.weight(1f)) {
                        PortfolioCard {
                            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(description, lineHeight = 25.sp)
                        }
                    }
                }
            }
        }
    }
}
