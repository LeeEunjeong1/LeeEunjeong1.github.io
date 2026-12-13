package io.github.leeeunjeong1.portfolio.core.model

data class Experience(
    val company: String,
    val role: String,
    val period: String,
    val description: String,
    val videos: List<ExperienceVideo> = emptyList(),
)

data class ExperienceVideo(val title: String, val url: String)
