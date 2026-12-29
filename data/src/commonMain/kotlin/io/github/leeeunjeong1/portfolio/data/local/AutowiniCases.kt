package io.github.leeeunjeong1.portfolio.data.local

internal fun publicRequestAuthentication() = ProjectAreaEntity(
    title = "오토위니 바이어앱 · 로그인이 만료됐는데 왜 앱 실행까지 막혔을까?",
    period = "",
    description = "앱을 열면 스플래시 화면에서 더 이상 진행되지 않았습니다. 로그인 없이도 가능한 버전 확인 요청에 만료된 액세스 토큰이 붙어 401 응답이 돌아왔습니다.",
    highlights = listOf(
        "토큰이 있는지보다 이 요청에 인증이 필요한지를 먼저 판단하도록 변경했습니다. 주소를 비교하는 대신 Retrofit 메서드에 @NoAuth를 붙여 예외를 선언했습니다.",
        "인터셉터에서 Retrofit Invocation으로 호출된 메서드의 표시를 확인합니다. 인증이 필요 없는 요청은 토큰을 붙이지 않고, 401을 받아도 토큰을 갱신하지 않습니다.",
    ),
    achievements = listOf(
        "로그인이 만료돼도 버전 확인을 거쳐 앱에 진입할 수 있게 됐습니다.",
        "릴리즈 빌드에서도 인증 정책을 읽도록 난독화 시 어노테이션을 보존하고, 새 API에 인증 예외를 지정하는 기준을 문서화했습니다.",
    ),
    flows = listOf(
        ProjectFlowEntity("기존", "버전 확인 요청 → 만료된 토큰 첨부 → 401 → 스플래시에서 중단"),
        ProjectFlowEntity("개선", "버전 확인 요청 → @NoAuth 확인 → 토큰 없이 요청 → 앱 진입"),
    ),
)

internal fun nullableVehicleResponse() = ProjectAreaEntity(
    title = "오토위니 바이어앱 · Kotlin의 Non-null 필드에서 왜 NPE가 났을까?",
    period = "",
    description = "차량을 찜한 뒤 상태만 바꾸려고 data class의 copy()를 호출하자 앱이 종료됐습니다. 체크리포트에서도 하위 데이터가 빠진 차량을 열면 크래시가 발생했습니다.",
    highlights = listOf(
        "copy()가 바꾸지 않는 필드도 기존 객체에서 가져온다는 점에 주목했습니다. Gson이 응답의 null을 Kotlin에서 필수로 선언한 필드에 넣었고, 복사할 때 그 값이 생성자로 다시 전달됐습니다.",
        "찜 버튼에서만 예외를 막으면 다른 화면에서도 같은 문제가 생길 수 있어, 실제 응답에서 빠질 수 있는 필드를 DTO에서 nullable로 바꿨습니다.",
        "체크리포트 하위 항목이 없는 경우를 처리하고, 할인·차량 상태를 표시할 때 값이 누락된 경우와 실제 값이 있는 경우를 구분했습니다.",
    ),
    achievements = listOf(
        "찜 상태를 복사하거나 불완전한 체크리포트를 열 때 발생하던 크래시를 해결하고, 누락된 값 때문에 할인과 차량 상태가 잘못 표시되는 문제를 개선했습니다.",
    ),
)

internal fun multipartVideoUpload() = ProjectAreaEntity(
    title = "오토위니 셀러앱 · 대용량 영상 업로드에서 동시 전송 수를 제한한 이유",
    period = "2026.06",
    description = "전송 막바지에 오류가 나면 판매자가 영상 전체를 다시 보내야 합니다. 파일을 나누더라도 모든 파트를 한꺼번에 읽고 보내면 메모리와 네트워크 부담이 커집니다.",
    highlights = listOf(
        "Kotlin Coroutines의 async(Dispatchers.IO)로 파트별 작업을 만들고 Semaphore(6)으로 동시에 파일을 읽고 전송하는 작업을 최대 6개로 제한했습니다.",
        "RandomAccessFile의 seek로 각 파트의 시작 위치를 찾고 readFully로 해당 범위만 읽어 파트별 Presigned URL로 전송했습니다.",
        "실패한 파트만 0.5초, 1초로 간격을 늘려 다시 보내고 최초 요청을 포함해 최대 3회로 제한했습니다. awaitAll로 전송이 끝나면 파트별 ETag를 완료 순서가 아닌 파트 번호순으로 정렬해 병합을 요청했습니다.",
    ),
    achievements = listOf(
        "재시도 단위를 파일에서 파트로 좁혔습니다. 한 파트가 세 번 모두 실패하면 해당 영상의 업로드 완료를 보장할 수 없습니다.",
        "운영 환경에서 측정한 수치가 없어 속도 개선 폭은 적지 않았습니다.",
    ),
    flows = listOf(
        ProjectFlowEntity("전송", "업로드 등록 → 파트별 Presigned URL 수신 → 최대 6개 동시 전송 → ETag 수집"),
        ProjectFlowEntity("완료", "파트 번호순 정렬 → 병합 요청"),
    ),
)

internal fun videoDecoderFallback() = ProjectAreaEntity(
    title = "오토위니 바이어앱 · 같은 영상이 일부 단말에서만 재생되지 않는다면?",
    period = "2026.05 — 2026.09",
    description = "영상 재생은 단말의 디코더에 의존합니다. 같은 차량 영상도 단말이 디코딩하지 못하면 바이어는 차량 상태를 확인할 수 없습니다.",
    highlights = listOf(
        "ExoPlayer에서 디코더 대체를 허용해 기본 디코더가 실패하면 다른 디코더를 먼저 시도합니다.",
        "그래도 디코딩에 실패하면 네트워크 오류 등과 구분해, 디코딩 오류일 때만 HLS WebView 플레이어로 전환합니다.",
        "전환 직전의 재생 위치를 저장하고, 이후 비디오 피드에도 같은 방식을 적용했습니다.",
    ),
    achievements = listOf(
        "네이티브 플레이어가 디코딩하지 못한 영상도 WebView로 재생을 이어갈 수 있는 경로를 마련했습니다.",
    ),
    flows = listOf(
        ProjectFlowEntity("재생 순서", "기본 디코더 → 대체 디코더 → HLS WebView"),
    ),
)
