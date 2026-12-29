# 포트폴리오 작업 안내

Compose Multiplatform으로 만든 포트폴리오다. 구조와 의존성 규칙은 `README.md`를 따른다.

## 내용을 고치는 곳

문구는 `data/src/commonMain/kotlin/io/github/leeeunjeong1/portfolio/data/local/`에 있다.

| 내용 | 파일 |
|---|---|
| 소개, 기술, 경력, 나머지 프로젝트 | `PortfolioLocalDataSource.kt` |
| 오토위니 / 옥션위니 문제 해결 사례 | `AutowiniCases.kt` / `AuctionwiniCases.kt` |
| QA 자동화, CI/CD | `AutomationProjects.kt` |
| PicALoca | `PicalocaProject.kt` |
| Who's My Santa? | `SantaPartyProject.kt` |

- AI 활용 섹션의 문구는 `feature/portfolio`의 `AiWorkflowSection.kt`에 있다.
- 회사 앱 사례의 제목은 `앱 이름 · 사례 제목` 형식이다. ` · ` 앞부분으로 화면을 묶으므로 형식을 유지한다.
- 새 프로젝트의 아이콘은 `ProjectsSection.kt`, 스크린샷은 `AutowiniScreenshots.kt`에서 프로젝트 `id`로 연결한다.

## 글쓰기

- 사례 제목은 해결한 문제나 한 일을 서술형으로 쓴다. 질문형 제목은 쓰지 않는다.
- 문제, 해결, 결과 순서로 쓰고 한계가 있으면 함께 적는다.
- 근거 없는 성과나 수치를 만들지 않는다. 측정값에는 측정 조건을 적는다.
- 회사 소스 코드, 내부 주소, 이슈 번호, 인증 정보는 쓰지 않는다. 이 저장소는 공개되어 있다.
- 기간, 역할, 수치를 바꾸면 이력서와 PDF 포트폴리오도 같은지 사용자에게 확인한다. PDF는 이 저장소와 연동되지 않는다.

## 폰트

로딩 시간을 줄이려고 Noto Sans KR에서 상용 한글 2,350자, 영문, 기호만 남겼다. 한자나 드문 한글을 새로 쓰면 글자가 깨지므로 폰트를 다시 만든다. (Python `fonttools` 필요)

```shell
git show 4c38308:core/designsystem/src/commonMain/composeResources/font/noto_sans_kr.ttf > /tmp/noto_original.ttf
python scripts/subset_font.py /tmp/noto_original.ttf core/designsystem/src/commonMain/composeResources/font/noto_sans_kr.ttf
```

## 확인과 배포

- `./gradlew :composeApp:wasmJsBrowserDistribution`으로 빌드하고, 바뀐 화면을 데스크톱과 모바일 너비에서 확인한다.
- 화면은 캔버스에 그려져 DOM에서 글자를 찾을 수 없다. 스크린샷으로 확인한다.
- `main`에 머지하면 GitHub Pages에 자동 배포된다. 커밋, 푸시, 머지는 사용자의 확인을 받고 한다.
- 배포 후 https://leeeunjeong1.github.io 에서 반영됐는지 확인한다.
