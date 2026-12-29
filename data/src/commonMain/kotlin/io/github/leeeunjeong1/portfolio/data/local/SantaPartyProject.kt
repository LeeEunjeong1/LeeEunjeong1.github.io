package io.github.leeeunjeong1.portfolio.data.local

internal fun santaPartyProject() = ProjectEntity(
    id = "santa-party",
    name = "Who's My Santa?",
    description = "TV를 진행 화면으로, 휴대폰을 리모컨으로 쓰는 2·4인용 크리스마스 선물 교환 게임",
    tags = listOf("Node.js", "JavaScript", "HTTP Polling", "Local Network"),
    period = "2026.12",
    role = "기획 · 개발 · AI 코딩 도구 활용",
    team = "개인 프로젝트",
    overview = "앱을 설치하지 않고 QR만 찍어 참여하는 파티 게임입니다. 노트북에서 서버를 실행해 TV에 연결하고, 같은 와이파이에 있는 휴대폰으로 네 가지 미니게임을 진행합니다. " +
        "라운드마다 1등이 받을 선물을 고르고 나머지는 추첨으로 정합니다.",
    highlights = listOf(
        "QR 스캔으로 입장하고, 새로고침해도 같은 참가자로 복귀",
        "타자 경주, 폭탄 넘기기, 반응속도, 연타 게임",
        "별도 프레임워크 없이 Node.js 기본 HTTP 서버로 구현",
        "2인·4인 게임을 각각 100회 끝까지 진행하는 자동 테스트",
    ),
    screenTitles = emptyList(),
    challenges = listOf(
        ProjectChallengeEntity(
            title = "늦게 도착한 입력이 다음 라운드를 바꾸지 않도록",
            problem = "휴대폰마다 네트워크 지연이 달라, 이미 끝난 라운드의 버튼 입력이 다음 화면에서 도착할 수 있음",
            solution = "점수와 진행 상태는 서버에서만 계산하고 화면은 응답을 받아 그리도록 역할을 분리\n단계가 바뀔 때마다 상태 버전을 올리고, 버전이 다른 요청은 상태에 반영하지 않음",
            result = "지난 단계의 요청이 현재 게임을 바꾸지 않도록 제한\n반응속도는 서버 도착 시각으로 재기 때문에 무선 연결 지연이 기록에 포함됨",
        ),
        ProjectChallengeEntity(
            title = "아무도 자기 선물을 받지 않는 추첨",
            problem = "1등이 선물을 먼저 고른 뒤 남은 사람을 순서대로 추첨하면, 마지막 사람에게 자기 선물만 남을 수 있음",
            solution = "네 명이 모두 자기 선물을 피하는 9가지 배정을 미리 만들고, 1등의 선택과 맞는 배정 중에서 무작위로 결정",
            result = "다시 뽑는 과정 없이 한 번에 결과를 정하고, 9가지 배정 모두 조건을 만족하는지 테스트로 확인",
        ),
    ),
    githubUrl = "https://github.com/LeeEunjeong1/santa-party",
)
