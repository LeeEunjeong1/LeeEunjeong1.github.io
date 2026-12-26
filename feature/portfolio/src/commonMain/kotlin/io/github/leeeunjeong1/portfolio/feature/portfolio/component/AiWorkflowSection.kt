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
    "코드 작성 가이드 문서화" to
        "CLAUDE.md, AGENTS.md, POLICY.md에 프로젝트 구조, 코드 작성 규칙, 작업 정책을 정리해 AI 코딩 도구가 참고하도록 구성",
    "반복 릴리즈 작업 자동화" to
        "릴리즈 노트 작성, 버전 업데이트, 릴리즈 이슈 생성을 Skills로 만들어 정해진 절차를 반복 실행하도록 구성",
    "Figma MCP로 화면 구현" to
        "Figma의 레이아웃, 간격, 컴포넌트 정보를 가져와 Compose UI 구현에 활용",
    "Claude Code로 점검 스크립트 작성" to
        "Appium 스크립트 초안을 작성한 뒤 기기에서 잘못 찾은 요소를 수정하고, 기대값을 일부러 바꿔 실패를 감지하는지 확인",
)

@Composable
internal fun AiWorkflowSection(compact: Boolean) = PortfolioSection("AI 활용과 개발 자동화") {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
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
