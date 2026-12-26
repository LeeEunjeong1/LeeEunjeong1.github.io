package io.github.leeeunjeong1.portfolio.data.local

internal fun mobileQaProject() = ProjectEntity(
    id = "mobile-qa",
    isCompanyProject = true,
    name = "모바일 QA 자동화",
    description = "Android와 iOS에서 같은 기능을 확인하는 7개 영역 · 92개 검증 단계",
    tags = listOf("Appium", "Node.js", "JavaScript", "UiAutomator2", "XCUITest"),
    period = "2026.12 — 진행 중",
    role = "저장소 구축 · 모바일 시나리오 구현 · 실행 도구 확장",
    team = "오토위니 · QA 담당자와 협업",
    overview = "QA 담당자가 로컬에서 개발하던 웹 자동화 코드를 함께 관리할 수 있도록 Bitbucket 저장소를 만들고 Git 사용을 도왔습니다. 기존 실행 도구에 앱 탭을 추가하고 오토위니 바이어앱을 첫 대상으로 삼았습니다.",
    highlights = emptyList(),
    screenTitles = emptyList(),
    challenges = emptyList(),
    areas = listOf(
        ProjectAreaEntity(
            title = "같은 동작을 서로 다른 화면에서 찾기",
            period = "01  /  Android · iOS",
            description = "Android의 일부 Compose 아이콘에는 식별자가 없었고, iOS에서는 다른 화면에 가려진 메뉴도 검색 결과에 남았습니다.",
            highlights = listOf(
                "공통 시나리오에서 Android는 UiAutomator2, iOS는 XCUITest로 실행",
                "ID와 텍스트로 먼저 찾고, 이름이 없는 아이콘은 주변 문구와 화면 위치를 함께 확인",
                "iOS는 실제 화면에 보이는 요소만 선택",
            ),
            achievements = listOf("메인 화면의 11단계를 Android 실기기와 iOS 시뮬레이터에서 각각 확인했습니다."),
        ),
        ProjectAreaEntity(
            title = "검색 결과가 정말 맞는지 검증하기",
            period = "02  /  검증 기준",
            description = "검색 결과 화면이 열려도 선택한 조건이 빠지거나 다른 차량의 상세 화면으로 이동할 수 있습니다.",
            highlights = listOf(
                "가격과 연식의 실제 정렬 순서, 필터 표시와 매물 정보, 목록과 상세의 매물번호 비교",
                "관심 차량을 등록하고 개수가 하나 늘어나는지 확인한 뒤 해제해 원래 상태로 복구",
            ),
            achievements = listOf("매물번호와 예상 문구를 일부러 바꿔 해당 단계가 실패하는지 확인했습니다. 한 단계의 오류가 뒤 단계까지 이어지지 않도록 화면 복귀 처리도 보완했습니다."),
        ),
        ProjectAreaEntity(
            title = "필요한 화면만 다시 실행하기",
            period = "03  /  실행 도구와 결과 기록",
            description = "수정한 기능만 다시 확인할 때도 전체 시나리오를 실행하면 실패 위치를 찾고 재현하는 데 시간이 걸립니다.",
            highlights = listOf(
                "실기기·에뮬레이터·시뮬레이터를 선택하고 연결, 잠금, 앱 설치 상태 확인",
                "화면별 실행과 단계별 성공 조건, 현재 진행 단계 표시",
            ),
            achievements = listOf("단계별 스크린샷과 HTML 리포트로 실패 시점을 확인하고 실행 이력을 TSV로 남겼습니다."),
        ),
    ),
)

internal fun androidDeliveryProject() = ProjectEntity(
    id = "android-delivery",
    isCompanyProject = true,
    name = "Android CI/CD",
    description = "APK를 메신저로 전달하던 과정에서 QA·내부 테스트 자동 배포까지",
    tags = listOf("Bitbucket Pipelines", "Firebase App Distribution", "Fastlane"),
    period = "2026.01 — 2026.02",
    role = "Android 전용 파이프라인 설계 및 전환 주도",
    team = "오토위니 · 앱 개발 파트",
    overview = "Jenkins가 APK를 만들고 나면 개발자가 파일을 찾아 QA 담당자에게 보냈습니다. 팀과 협의해 Android 배포 절차를 독립적으로 바꿀 수 있도록 Bitbucket Pipelines로 옮겼습니다.",
    highlights = emptyList(),
    screenTitles = emptyList(),
    challenges = emptyList(),
    areas = listOf(
        ProjectAreaEntity(
            title = "테스트 목적에 맞춰 전달 경로 분리",
            period = "01  /  배포 대상",
            description = "QA 담당자가 바로 설치할 파일과 Google Play에서 내부 테스터에게 제공할 빌드를 각각 수동으로 전달하고 있었습니다.",
            highlights = listOf(
                "QA용 APK는 Firebase App Distribution으로 테스터에게 전달",
                "내부 테스트는 Fastlane과 Google Play Developer API를 연동해 해당 트랙에 배포",
            ),
            achievements = listOf("메신저에 APK를 첨부하는 절차와 내부 테스트 트랙에 수동으로 업로드하는 작업을 자동화했습니다. 일반 사용자 대상 출시는 범위에서 제외했습니다."),
        ),
        ProjectAreaEntity(
            title = "빌드 결과와 변경 이력을 함께 전달",
            period = "02  /  릴리즈 기록",
            description = "테스터가 받은 버전에 어떤 변경이 들어갔는지, 배포가 끝났는지 확인할 방법이 필요했습니다.",
            highlights = listOf("Git 커밋 이력에서 버전별 릴리즈 노트 생성", "Naver Works Bot으로 빌드·배포 결과 알림 전송"),
            achievements = listOf("팀은 알림에서 배포 결과를 확인하고 릴리즈 노트에서 해당 버전의 변경 내용을 확인할 수 있습니다."),
        ),
    ),
)
