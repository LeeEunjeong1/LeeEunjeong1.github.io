package io.github.leeeunjeong1.portfolio.feature.portfolio.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.sp
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioCard
import io.github.leeeunjeong1.portfolio.core.designsystem.component.PortfolioSection
import io.github.leeeunjeong1.portfolio.core.model.Project
import io.github.leeeunjeong1.portfolio.feature.portfolio.resources.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.imageResource

internal val Project.isAutomation: Boolean
    get() = id == "mobile-qa" || id == "android-delivery"

@Composable
fun ProjectsSection(
    projects: List<Project>,
    compact: Boolean,
    onProjectClick: (String) -> Unit,
) = PortfolioSection("Projects") {
    val companyProjects = projects.filter { it.isCompanyProject && !it.isAutomation }
    val personalProjects = projects.filterNot(Project::isCompanyProject)

    ProjectGroup(
        title = "회사 프로젝트",
        description = "실제 서비스의 개발과 운영에 참여한 프로젝트",
        projects = companyProjects,
        compact = compact,
        onProjectClick = onProjectClick,
    )

    Spacer(Modifier.height(36.dp))
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    Spacer(Modifier.height(36.dp))

    ProjectGroup(
        title = "Engineering & Automation",
        description = "앱을 검증하고 테스트 버전을 전달하는 과정에서 줄인 수작업",
        projects = projects.filter(Project::isAutomation),
        compact = compact,
        onProjectClick = onProjectClick,
    )
    Spacer(Modifier.height(36.dp))
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
    Spacer(Modifier.height(36.dp))

    ProjectGroup(
        title = "개인 프로젝트",
        description = "아이디어를 직접 구현하며 기술을 탐구한 프로젝트",
        projects = personalProjects.filter(Project::featured),
        compact = compact,
        onProjectClick = onProjectClick,
    )

    val smallerPersonalProjects = personalProjects.filterNot(Project::featured)
    if (smallerPersonalProjects.isNotEmpty()) {
        Spacer(Modifier.height(24.dp))
        Text("기타 개인 프로젝트", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            smallerPersonalProjects.forEach { project ->
                CompactProjectCard(project) { onProjectClick(project.id) }
            }
        }
    }
}

@Composable
private fun ProjectGroup(
    title: String,
    description: String,
    projects: List<Project>,
    compact: Boolean,
    onProjectClick: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Spacer(Modifier.height(18.dp))
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (compact) {
            projects.forEach { project ->
                ProjectCard(project) { onProjectClick(project.id) }
            }
        } else {
            projects.chunked(2).forEach { rowProjects ->
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    rowProjects.forEach { project ->
                        Box(Modifier.weight(1f)) {
                            ProjectCard(project) { onProjectClick(project.id) }
                        }
                    }
                    if (rowProjects.size == 1) Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ProjectCard(project: Project, onClick: () -> Unit) = PortfolioCard {
    Text(project.period, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
        ProjectIcon(project)
        Text(project.name, fontSize = 25.sp, fontWeight = FontWeight.Bold)
    }
    Text(project.description, lineHeight = 25.sp)
    Text(project.tags.joinToString("  ·  "), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
    TextButton(onClick = onClick, contentPadding = PaddingValues(0.dp)) {
        Text("프로젝트 상세 보기 →", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun CompactProjectCard(project: Project, onClick: () -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(14.dp),
    ) {
        TextButton(onClick = onClick, contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)) {
            ProjectIcon(project, small = true)
            Spacer(Modifier.width(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(project.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                Text(
                    project.tags.take(2).joinToString(" · "),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ProjectIcon(project: Project, small: Boolean = false) {
    val icons = when (project.id) {
        "autowini-buyer" -> listOf(Res.drawable.project_icon_auto, Res.drawable.project_icon_auto_pro)
        "auctionwini" -> listOf(Res.drawable.project_icon_auction, Res.drawable.project_icon_auction_pro)
        "pp" -> listOf(Res.drawable.project_icon_pp)
        "moazip" -> listOf(Res.drawable.project_icon_moazip)
        "picaloca" -> listOf(Res.drawable.project_icon_picaloca)
        "savings-platform" -> listOf(Res.drawable.project_icon_savings)
        "gptalk" -> listOf(Res.drawable.project_icon_gptalk)
        "firetalk" -> listOf(Res.drawable.project_icon_firetalk)
        "harry-potter-spells" -> listOf(Res.drawable.project_icon_spells)
        "gual" -> listOf(Res.drawable.project_icon_gual)
        "ycheck" -> listOf(Res.drawable.project_icon_ycheck)
        else -> emptyList()
    }
    if (icons.isNotEmpty()) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            icons.forEach { icon ->
                Image(
                    painter = if (icon == Res.drawable.project_icon_savings) {
                        val bitmap = imageResource(icon)
                        if (bitmap.width >= 541 && bitmap.height >= 1323) {
                            BitmapPainter(
                                image = bitmap,
                                srcOffset = IntOffset(415, 1197),
                                srcSize = IntSize(126, 126),
                            )
                        } else {
                            BitmapPainter(bitmap)
                        }
                    } else {
                        painterResource(icon)
                    },
                    contentDescription = null,
                    modifier = Modifier.size(if (small) 30.dp else if (icons.size > 1) 34.dp else 40.dp)
                        .clip(RoundedCornerShape(9.dp)),
                )
            }
        }
        return
    }

    val mark = when (project.id) {
        "kmp-portfolio" -> "EJ"
        "mobile-qa" -> "QA"
        "android-delivery" -> "CI"
        "santa-party" -> "SP"
        else -> project.name.take(2).uppercase()
    }
    val colors = MaterialTheme.colorScheme
    Surface(
        modifier = Modifier.size(if (small) 30.dp else 40.dp).clearAndSetSemantics {},
        shape = RoundedCornerShape(if (small) 8.dp else 11.dp),
        color = if (project.isCompanyProject) colors.primaryContainer else colors.tertiaryContainer,
        contentColor = if (project.isCompanyProject) colors.onPrimaryContainer else colors.onTertiaryContainer,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(mark, fontSize = if (small) 11.sp else 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}
