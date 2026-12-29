package io.github.leeeunjeong1.portfolio.data.local

internal fun picalocaProject() = ProjectEntity(
    id = "picaloca",
    isCompanyProject = true,
    name = "PicALoca",
    description = "누적 다운로드 9만 건 이상의 위치 기반 SNS · Google Maps 전환과 이미지 마커 클러스터링",
    tags = listOf("Kotlin", "Google Maps SDK", "Fused Location Provider", "FCM", "AppsFlyer"),
    period = "2022.08 — 2023.11",
    role = "Android 개발",
    team = "CB Financial Solution · 회사 프로젝트",
    overview = "사진을 촬영한 위치에 기록하고 주변 게시물을 탐색하는 위치 기반 SNS로, 누적 다운로드 9만 건을 넘겼습니다. 해외에서도 사용할 수 있도록 지도 SDK 전환과 글로벌 기능 개발을 담당했습니다.",
    highlights = listOf(
        "메인·프로필·위치 선택 지도를 Naver Maps에서 Google Maps SDK로 전환",
        "위도와 줌 레벨을 반영한 검색 반경 계산",
        "2,000개 이상의 이미지 마커를 대표 이미지와 개수로 묶는 클러스터 마커 구현",
        "Android 10·13의 위치·미디어·알림 권한 변화 대응",
        "4개 언어와 현지 시간대, OneLink 딥링크, FCM 알림 그룹화",
    ),
    screenTitles = emptyList(),
    challenges = listOf(
        ProjectChallengeEntity(
            title = "지도 SDK를 바꾸면서 사라진 축척 값 직접 계산하기",
            problem = "주변 게시물을 찾으려면 지금 화면이 실제로 몇 미터를 보여주는지 알아야 합니다. Naver Maps에서는 SDK가 주는 축척 값을 사용했지만, Google Maps로 전환하면서 이 값을 직접 구해야 했습니다.",
            solution = "웹 메르카토르 투영에서는 줌 레벨이 같아도 위도가 높을수록 화면에 담기는 실제 거리가 짧아집니다. 위도와 줌 레벨로 픽셀당 거리를 계산하고 화면 너비를 곱해 검색 반경을 구했습니다.",
            result = "지도를 이동하거나 확대할 때마다 보이는 범위에 맞춰 검색 반경이 달라지도록 했습니다. 화면 밀도는 고정값으로 보정해 단말에 따라 오차가 남는 한계가 있습니다.",
        ),
        ProjectChallengeEntity(
            title = "사진 마커가 모두 준비된 시점 알아내기",
            problem = "지도에 표시할 사진 마커가 2,000개를 넘었고, 각 마커는 이미지를 내려받은 뒤에 나타납니다. 처음에는 정해진 시간만큼 기다렸다가 화면을 갱신해, 네트워크가 느리면 일부 마커가 빠질 수 있었습니다.",
            solution = "Maps Utils의 클러스터 렌더러를 확장해 대표 이미지와 개수를 하나의 마커로 합성했습니다. 고정 지연 대신 이미지마다 성공·실패·취소를 집계하고, 전체 개수에 도달하면 로딩을 끝내도록 바꿨습니다.",
            result = "겹치는 사진 마커를 묶어 보여주고, 일부 이미지를 불러오지 못해도 로딩이 끝나도록 했습니다.",
        ),
        ProjectChallengeEntity(
            title = "Android 10부터 사진의 촬영 위치가 사라진 이유",
            problem = "사진을 올리면 촬영 장소를 자동으로 채우는 기능이 Android 10 이상에서 동작하지 않았습니다. OS가 개인정보 보호를 위해 사진의 위치정보를 가린 채 앱에 전달했기 때문입니다.",
            solution = "미디어 위치 권한을 확인한 뒤 원본 사진에서 위치정보를 읽도록 접근 방식을 변경했습니다. 위치정보가 없는 사진은 사용자가 지도에서 직접 위치를 선택할 수 있습니다.",
            result = "Android 10 이상에서도 사진의 촬영 위치를 게시물에 자동으로 연결했습니다.",
        ),
        ProjectChallengeEntity(
            title = "지도를 움직이는 동안에는 검색하지 않기",
            problem = "지도를 움직일 때마다 주변 게시물을 조회하면 사용자가 보지 않을 위치까지 서버에 요청하게 됩니다.",
            solution = "지도 이동이 끝난 시점에만 중심 좌표로 게시물을 조회하고, 0.5초 안에 반복된 요청은 보내지 않도록 했습니다.",
            result = "지도를 멈춘 위치를 기준으로 주변 게시물을 보여주고 짧은 간격의 중복 요청을 차단했습니다.",
        ),
        ProjectChallengeEntity(
            title = "해외 사용자를 위한 언어·시간·OS 대응",
            problem = "글로벌 출시를 위해 언어와 시간대가 다른 사용자를 지원하고, Android 13의 새로운 권한 정책에도 대응해야 했습니다.",
            solution = "영어·한국어·일본어·중국어를 지원하고 서버의 UTC 시각을 현지 시간대로 변환했습니다. 위치·알림 권한은 OS 버전별로 나눠 요청하고, Android 13을 지원하지 않던 이미지 선택 라이브러리는 포크해 SDK 33에 맞춰 배포했습니다.",
            result = "OneLink로 공유받은 게시물과 프로필을 앱에서 바로 열고, 여러 FCM 알림은 묶어서 확인할 수 있도록 했습니다.",
        ),
    ),
)
