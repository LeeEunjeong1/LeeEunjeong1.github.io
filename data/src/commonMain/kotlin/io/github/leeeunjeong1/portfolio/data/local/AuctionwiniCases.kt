package io.github.leeeunjeong1.portfolio.data.local

internal fun auctionPagination() = ProjectAreaEntity(
    title = "옥션위니 바이어앱 · 무한 스크롤에서 다음 페이지를 두 번 요청하지 않으려면?",
    period = "",
    description = "입찰 내역 목록의 끝에 도달했을 때 이전 요청이 아직 진행 중일 수 있습니다. 마지막 항목이 보인다는 사실만으로는 다음 페이지가 남아 있는지도 알 수 없습니다.",
    highlights = listOf(
        "화면은 스크롤 위치만 판단합니다. LazyListState에서 마지막으로 보이는 항목의 위치를 읽고, derivedStateOf로 다음 페이지가 필요한지 계산했습니다.",
        "snapshotFlow로 이 조건의 변화를 관찰하고 filter로 참인 경우만 MVI 이벤트로 전달했습니다. 스크롤할 때마다 직접 네트워크를 호출하지 않았습니다.",
        "ViewModel은 이미 로딩 중이거나 현재 탭의 목록이 전체 건수에 도달했다면 요청을 보내지 않습니다. 조건을 통과한 경우에만 다음 페이지를 요청하고, flowOn(Dispatchers.IO)으로 네트워크 작업을 실행했습니다.",
    ),
    achievements = listOf(
        "화면은 목록 끝에 도달했음을 알리고, 요청 여부는 ViewModel에서 최종 결정합니다. 로딩 중 다시 끝에 도달하거나 마지막 페이지를 본 경우 추가 요청을 차단했습니다.",
    ),
    flows = listOf(
        ProjectFlowEntity("화면", "목록 끝 도달 → derivedStateOf → snapshotFlow·filter → 다음 페이지 이벤트"),
        ProjectFlowEntity("ViewModel", "로딩 중인가? → 남은 항목이 있는가? → 둘 다 통과하면 요청"),
    ),
)

internal fun youtubePlayerLifecycle() = ProjectAreaEntity(
    title = "옥션위니 바이어앱 · Compose 화면이 사라질 때 YouTube 플레이어는 누가 정리할까?",
    period = "",
    description = "기존 Android View인 YouTubePlayerView를 Compose에 연결한 화면에서 크래시가 발생했습니다. AndroidView에서 플레이어를 만들기만 하고, 화면이 사라질 때 정리하는 코드가 없었습니다. Activity가 살아 있어도 영상 UI는 먼저 사라질 수 있어, 화면이 다시 그려질 때와 완전히 사라질 때를 구분해야 했습니다.",
    highlights = listOf(
        "Hilt의 ActivityScoped로 주입 객체의 범위를 Activity에 맞추고, Compose에서는 remember로 재구성 때마다 플레이어를 새로 만들지 않도록 했습니다.",
        "LocalLifecycleOwner에서 현재 화면의 생명주기를 가져와 DisposableEffect에서 플레이어를 관찰자로 등록했습니다.",
        "onDispose에서 등록했던 관찰자를 먼저 제거한 뒤 플레이어의 release()를 호출했습니다. Activity 종료만 기다리지 않고 영상 UI가 사라질 때 정리하도록 했습니다.",
    ),
    achievements = listOf(
        "기존 YouTube 플레이어 연동 중 발생한 크래시를 해결했습니다. 관찰자를 등록하는 코드와 해제하는 코드를 한곳에 두어 화면을 수정할 때 정리 절차도 함께 확인할 수 있도록 했습니다.",
    ),
)
