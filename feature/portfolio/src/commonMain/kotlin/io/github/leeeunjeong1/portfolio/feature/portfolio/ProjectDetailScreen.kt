package io.github.leeeunjeong1.portfolio.feature.portfolio

import io.github.leeeunjeong1.portfolio.feature.portfolio.component.isAutomation
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioCard
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioSection
import io.github.leeeunjeong1.portfolio.core.model.Project
import io.github.leeeunjeong1.portfolio.core.model.ProjectArea
import io.github.leeeunjeong1.portfolio.core.model.ProjectChallenge
import io.github.leeeunjeong1.portfolio.core.model.ProjectFlow
import io.github.leeeunjeong1.portfolio.feature.portfolio.component.AutowiniScreenshots
import io.github.leeeunjeong1.portfolio.feature.portfolio.component.AuctionwiniScreenshots
import io.github.leeeunjeong1.portfolio.feature.portfolio.component.PicALocaScreenshot
import io.github.leeeunjeong1.portfolio.feature.portfolio.component.SavingsScreenshots
import io.github.leeeunjeong1.portfolio.feature.portfolio.component.SideProjectScreenshots

@Composable
fun ProjectDetailScreen(
    project: Project,
    projects: List<Project>,
    onProjectClick: (String) -> Unit,
    onBack: () -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val compact = maxWidth < 840.dp
        Row(Modifier.fillMaxSize()) {
            val contentScroll = key(project.id) { rememberScrollState() }
            if (!compact) {
                val scope = rememberCoroutineScope()
                ProjectNavigation(projects, project.id, onProjectClick = { id ->
                    if (id == project.id) {
                        scope.launch { contentScroll.scrollTo(0) }
                    } else {
                        onProjectClick(id)
                    }
                }, onBack = onBack)
            }
            ProjectContent(project, compact, onBack, Modifier.weight(1f).verticalScroll(contentScroll))
        }
    }
}

@Composable
private fun ProjectNavigation(
    projects: List<Project>,
    selectedProjectId: String,
    onProjectClick: (String) -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .width(260.dp)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 36.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) {
            Text("← Portfolio", style = MaterialTheme.typography.bodyMedium)
        }
        Text("Projects", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        HorizontalDivider(Modifier.padding(vertical = 8.dp))
        ProjectNavigationGroup(
            title = "회사 프로젝트",
            projects = projects.filter { it.isCompanyProject && !it.isAutomation },
            selectedProjectId = selectedProjectId,
            onProjectClick = onProjectClick,
        )
        HorizontalDivider(Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
        ProjectNavigationGroup(
            title = "Engineering & Automation",
            projects = projects.filter(Project::isAutomation),
            selectedProjectId = selectedProjectId,
            onProjectClick = onProjectClick,
        )
        HorizontalDivider(Modifier.padding(vertical = 8.dp), color = MaterialTheme.colorScheme.outlineVariant)
        ProjectNavigationGroup(
            title = "사이드 프로젝트",
            projects = projects.filterNot(Project::isCompanyProject),
            selectedProjectId = selectedProjectId,
            onProjectClick = onProjectClick,
        )
    }
}

@Composable
private fun ProjectNavigationGroup(
    title: String,
    projects: List<Project>,
    selectedProjectId: String,
    onProjectClick: (String) -> Unit,
) {
    Text(
        text = title,
        color = MaterialTheme.colorScheme.primary,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
    )
    projects.forEach { item ->
        val selected = item.id == selectedProjectId
        Surface(
            color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(12.dp),
        ) {
            TextButton(
                onClick = { onProjectClick(item.id) },
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(14.dp),
            ) {
                Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(item.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text(item.period, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun ProjectContent(
    project: Project,
    compact: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uriHandler = LocalUriHandler.current
    val hasAppSections = project.id == "autowini-buyer" || project.id == "auctionwini"
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 1080.dp)
                .fillMaxWidth()
                .padding(if (compact) 20.dp else 48.dp),
            verticalArrangement = Arrangement.spacedBy(if (compact) 40.dp else 64.dp),
        ) {
            if (compact) {
                TextButton(onClick = onBack, contentPadding = PaddingValues(0.dp)) {
                    Text("← 프로젝트 목록으로", style = MaterialTheme.typography.bodyMedium)
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text(project.name, fontSize = if (compact) 40.sp else 56.sp, fontWeight = FontWeight.Black)
                Text(project.description, fontSize = 20.sp, lineHeight = 30.sp)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    project.tags.forEach { tag ->
                        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.large) {
                            Text(tag, Modifier.padding(horizontal = 14.dp, vertical = 8.dp), fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }

            PortfolioCard {
                Text("프로젝트 정보", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("기간  ${project.period}")
                Text("역할  ${project.role}")
                Text("구성  ${project.team}")
            }

            if (project.areas.isNotEmpty()) {
                PortfolioSection("프로젝트 맥락") {
                    Text(project.overview, fontSize = 18.sp, lineHeight = 30.sp)
                }
            }

            when (project.id) {
                "mobile-qa" -> CoverageSummary()
                "android-delivery" -> DeliverySummary()
            }
            if (hasAppSections && project.areas.isNotEmpty()) {
                project.areas.groupBy { it.title.substringBefore(" · ") }.forEach { (app, cases) ->
                    PortfolioSection(app) {
                        if (project.id == "autowini-buyer") {
                            AutowiniScreenshots(seller = app == "오토위니 셀러앱")
                        } else {
                            AuctionwiniScreenshots(seller = app == "옥션위니 셀러앱")
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            cases.forEach { area -> ProjectCaseCard(area) }
                        }
                    }
                }
            } else if (project.areas.isNotEmpty()) {
                PortfolioSection("문제 해결 사례") {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        project.areas.forEach { area -> ProjectAreaCard(area, compact) }
                    }
                }
            }

            if (project.id == "picaloca") {
                PortfolioSection("앱 화면") {
                    PicALocaScreenshot()
                }
            }

            if (project.id == "savings-platform") {
                PortfolioSection("앱 화면") { SavingsScreenshots() }
            }

            if (!project.isCompanyProject) {
                SideProjectScreenshots(project.id)
            }

            if (project.isCompanyProject && project.screenTitles.isNotEmpty() && !hasAppSections) {
                PortfolioSection("Screens") {
                    if (compact) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            project.screenTitles.forEachIndexed { index, title -> ProjectScreenSlot(index, title) }
                        }
                    } else {
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            project.screenTitles.forEachIndexed { index, title ->
                                Box(Modifier.weight(1f)) { ProjectScreenSlot(index, title) }
                            }
                        }
                    }
                    Text(
                        "실제 앱 스크린샷을 준비하면 각 슬롯의 이미지 리소스만 교체할 수 있습니다.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 14.sp,
                    )
                }
            }

            if (project.areas.isEmpty()) {
                PortfolioSection("요약") {
                    Text(project.overview, fontSize = 18.sp, lineHeight = 30.sp)
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        project.highlights.forEach { highlight -> Text("•  $highlight", lineHeight = 26.sp) }
                    }
                }
            }

            if (project.challenges.isNotEmpty() && project.areas.isEmpty()) {
                PortfolioSection(if (project.isCompanyProject) "기술적 고민과 개선" else "구현 과정") {
                    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                        project.challenges.forEach { challenge ->
                            if (project.isCompanyProject) {
                                ChallengeCard(challenge)
                            } else {
                                PortfolioCard {
                                    Text(challenge.title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                    ProjectCaseRow(CaseStage.Problem, challenge.problem)
                                    ProjectCaseRow(CaseStage.Solution, challenge.solution)
                                    ProjectCaseRow(CaseStage.Outcome, challenge.result)
                                }
                            }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                project.githubUrl?.let { url ->
                    OutlinedButton(onClick = { uriHandler.openUri(url) }) { Text("GitHub") }
                }
                project.serviceUrl?.let { url ->
                    Button(onClick = { uriHandler.openUri(url) }) { Text("서비스 보기") }
                }
            }
        }
    }
}

@Composable
private fun ProjectCaseCard(area: ProjectArea) = PortfolioCard {
    Text(area.title.substringAfter(" · "), fontSize = 22.sp, fontWeight = FontWeight.Bold)
    if (area.period.isNotBlank()) {
        Text(area.period, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    ProjectCaseRow(CaseStage.Problem, area.description)
    ProjectCaseRow(CaseStage.Solution, area.highlights.joinToString("\n"))
    if (area.flows.isNotEmpty()) ProjectFlowBox(area.flows)
    ProjectCaseRow(CaseStage.Outcome, area.achievements.joinToString("\n"))
}

@Composable
private fun ProjectFlowBox(flows: List<ProjectFlow>) {
    Column(
        modifier = Modifier
            .padding(start = 40.dp)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.primary.copy(alpha = .06f), RoundedCornerShape(12.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        flows.forEach { flow ->
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(flow.label, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(flow.steps, lineHeight = 25.sp)
            }
        }
    }
}

private enum class CaseStage(val label: String) {
    Problem("문제"),
    Solution("해결"),
    Outcome("결과"),
}

@Composable
private fun ProjectCaseRow(stage: CaseStage, description: String) {
    val colors = MaterialTheme.colorScheme
    val (container, foreground) = when (stage) {
        CaseStage.Problem -> colors.errorContainer to colors.onErrorContainer
        CaseStage.Solution -> colors.primaryContainer to colors.onPrimaryContainer
        CaseStage.Outcome -> colors.tertiaryContainer to colors.onTertiaryContainer
    }
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(
            modifier = Modifier.size(28.dp)
                .background(container, RoundedCornerShape(8.dp))
                .semantics { contentDescription = stage.label },
            contentAlignment = Alignment.Center,
        ) {
            Canvas(Modifier.size(16.dp)) {
                fun point(x: Float, y: Float) = Offset(x * size.width, y * size.height)
                fun segment(x1: Float, y1: Float, x2: Float, y2: Float) =
                    drawLine(foreground, point(x1, y1), point(x2, y2), 1.5.dp.toPx(), StrokeCap.Round)

                when (stage) {
                    CaseStage.Problem -> {
                        segment(.5f, .12f, .92f, .87f)
                        segment(.92f, .87f, .08f, .87f)
                        segment(.08f, .87f, .5f, .12f)
                        segment(.5f, .42f, .5f, .59f)
                        drawCircle(foreground, .8.dp.toPx(), point(.5f, .73f))
                    }
                    CaseStage.Solution -> {
                        segment(.12f, .5f, .84f, .5f)
                        segment(.58f, .24f, .84f, .5f)
                        segment(.84f, .5f, .58f, .76f)
                    }
                    CaseStage.Outcome -> {
                        drawCircle(foreground, size.minDimension * .43f, style = Stroke(1.5.dp.toPx()))
                        segment(.29f, .51f, .44f, .65f)
                        segment(.44f, .65f, .72f, .36f)
                    }
                }
            }
        }
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 25.sp)
    }
}

@Composable
private fun ProjectAreaCard(area: ProjectArea, compact: Boolean) = PortfolioCard {
    Text(area.title, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
    Text(area.period, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Text("마주한 문제", fontWeight = FontWeight.Bold)
    Text(area.description, lineHeight = 25.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    if (compact) {
        ProjectAreaList("접근과 해결", area.highlights)
        ProjectAreaList("개선 결과", area.achievements)
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            Box(Modifier.weight(1f)) { ProjectAreaList("접근과 해결", area.highlights) }
            Box(Modifier.weight(1f)) { ProjectAreaList("개선 결과", area.achievements) }
        }
    }
}

@Composable
private fun ProjectAreaList(title: String, items: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, fontWeight = FontWeight.Bold)
        items.forEach { item ->
            Text("•  $item", color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 23.sp)
        }
    }
}

@Composable
private fun ProjectScreenSlot(index: Int, title: String) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.58f)
                .background(
                    color = if (index % 2 == 0) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(24.dp),
                )
                .padding(20.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text("SCREEN\n${index + 1}", fontSize = 18.sp, fontWeight = FontWeight.Black, lineHeight = 24.sp)
        }
        Text(title, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun ChallengeCard(challenge: ProjectChallenge) = PortfolioCard {
    Text(challenge.title, fontSize = 21.sp, fontWeight = FontWeight.Bold)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(challenge.problem, lineHeight = 26.sp)
        Text(challenge.solution, lineHeight = 26.sp)
        Text(
            text = challenge.result,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 26.sp,
        )
    }
}

@Composable
private fun CoverageSummary() = PortfolioSection("7개 영역 · 92개 검증 단계") {
    val steps = listOf("메인" to 11, "로그인" to 10, "차량 목록" to 23, "검색" to 12,
        "매물 상세" to 12, "메뉴" to 12, "My Wini" to 12)
    PortfolioCard {
        steps.forEach { (name, count) ->
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(name, Modifier.width(80.dp), fontWeight = FontWeight.SemiBold)
                Box(Modifier.weight(1f).height(9.dp).background(MaterialTheme.colorScheme.primary.copy(alpha = .1f), RoundedCornerShape(50))) {
                    Box(Modifier.fillMaxWidth(count / 23f).fillMaxHeight().background(MaterialTheme.colorScheme.primary, RoundedCornerShape(50)))
                }
                Text(count.toString(), Modifier.width(28.dp), fontWeight = FontWeight.Bold)
            }
        }
        Text("테스트 명세 기준입니다. 로그인 10단계 중 한 단계는 iOS에서만 실행하며, 기기와 앱 상태에 따라 실행 범위가 달라집니다.",
            lineHeight = 23.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun DeliverySummary() = PortfolioSection("빌드 이후 달라진 과정") {
    PortfolioCard {
        Text("기존  ·  Jenkins", fontWeight = FontWeight.Bold)
        Text("APK 빌드 → 개발자가 파일 확인 → 메신저로 전달 · 내부 테스트 수동 등록", lineHeight = 26.sp)
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        Text("개선  ·  Bitbucket Pipelines", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("QA용 APK → Firebase App Distribution → 테스터에게 전달", lineHeight = 26.sp)
        Text("내부 테스트 빌드 → Fastlane → Google Play 내부 테스트 트랙", lineHeight = 26.sp)
    }
}
