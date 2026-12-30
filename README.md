# 보드게임 3종 — 핸드폰 세로 최적화 Android APK

이윤표 님의 미니앱 3종(《루트: 숲속의 권력과 정의》, 《정령섬》, 《글룸헤이븐: 사자의 턱》)을
**핸드폰 세로 화면(portrait) 전용으로 다듬은 오프라인 Android 앱**으로 빌드하는 저장소입니다.

- 각 앱은 `assets/www/index.html` 한 장(+ `assets/` 그림)으로 끝나는 **완전 오프라인 WebView 앱**입니다. 인터넷 권한이 없습니다.
- 기존 태블릿·노트북 가로용 미니앱(`mini-apps/…`)은 수정하지 않았고, 이 저장소의 사본만 세로 최적화했습니다.
  (641px 이상 너비에서는 세로 최적화 CSS가 꺼져 기존 가로/태블릿 레이아웃 그대로 동작합니다.)
- `PYOSSAM/solar-system-explorer`(학생용)와는 무관한 별도 저장소입니다.

## 앱 3종

| 앱 이름 | 패키지명 | APK 파일 | 원본 미니앱 | www 용량 |
| --- | --- | --- | --- | --- |
| 루트 | `kr.yunpyo.boardgame.root` | `root-boardgame.apk` | `mini-apps/root-boardgame` | 2.0 MB (html 245 KB + assets 1.8 MB) · **v1.1.0 (versionCode 2)** |
| 정령섬 | `kr.yunpyo.boardgame.spiritisland` | `spirit-island.apk` | `mini-apps/spirit-island-classic` | 1.4 MB (html 145 KB + assets 1.3 MB) |
| 글룸헤이븐: 사자의 턱 | `kr.yunpyo.boardgame.jotl` | `gloomhaven-jotl.apk` | `mini-apps/gloomhaven-jotl` | 1.6 MB (html 197 KB + assets 1.4 MB) |

## 추가 앱 — 에친스톤의 용들 (2026-12-28)

| 앱 이름 | 패키지명 | APK 파일 | 원본 미니앱 | www 용량 |
| --- | --- | --- | --- | --- |
| 에친스톤의 용들 | `kr.yunpyo.boardgame.etchinstone` | `dragons-of-etchinstone.apk` | `mini-apps/dragons-of-etchinstone` | 1.2 MB (html 138 KB + assets 1.04 MB) · **v1.2.0 (versionCode 3)** |

- 프로젝트 위치: `dragons-of-etchinstone/` (독립 Gradle 프로젝트 — `apps/` 3종과 같은 구조·같은 debug keystore 서명, 같은 `gradle assembleDebug` 빌드).
- 세로 화면(portrait) 전용 핸드폰 최적화로 제작된 《에친스톤의 용들》(Dragons of Etchinstone 팬 구현) 미니앱 사본(`assets/www/index.html` + 일러스트 10장)을 그대로 탑재했습니다. 권한 0건(완전 오프라인), 세로 고정.
- **v1.2.0 (2026-12-28)**: 예측 패널의 `전투 피해 true` 표시를 실제 전투 피해 수치로 수정(원거리 선제 피해·총 피해 합산 포함), 로그·모달 문구 점검. 같은 debug keystore 서명이라 기존 v1.1.0 위에 업그레이드 설치됩니다.
- **v1.1.0 (2026-12-28)**: 행동 세트 슬롯과 손패 역할 버튼 바의 표시 순서를 `원소 · 주문 · 증폭`으로 교체(내부 역할 인덱스·저장 데이터는 그대로). 같은 debug keystore 서명이라 기존 v1.0.0 위에 업그레이드 설치됩니다.
- 빌드: `cd dragons-of-etchinstone && gradle assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- 직링크: `https://github.com/PYOSSAM/apk/raw/main/releases/dragons-of-etchinstone.apk`

공통: `compileSdk 34` · `targetSdk 34` · `minSdk 24` (Android 7.0+) · `versionCode 1` · `versionName "1.0.0"` (에친스톤의 용들 v1.2.0 · versionCode 3, 루트 v1.1.0 · versionCode 2) · 세로 고정(`android:screenOrientation="portrait"`) · 외부 라이브러리 없음(순수 Java + 표준 SDK).

## 루트 v1.1.0 (2026-12-30) — 이동 선택 UI · AI 턴 시각화

- 프로젝트: `apps/root` (기존과 같은 구조·같은 debug keystore 서명 → 기존 v1.0.0 위에 업그레이드 설치).
- **이동·공터 선택**: 전체 화면 모달 대신 **지도에서 공터를 직접 탭**하는 비차단 플로팅 패널(드래그 이동·접기·반투명). 출발지는 금색, 도착 가능/선택 가능 공터는 청록색 펄스 테두리와 연결선 강조. 행군(출발→도착→병사 수 스테퍼), 연합 이동, 방랑자 이동(숲 출입 포함), 건설, 과로, 조직화, 기지 모집, 이어리 칙령(이동·징집·건설·전투), 전투 공터/대상 선택이 모두 이 방식으로 바뀌었습니다.
- **AI 턴 속도·시각화**: AI(이어리·연합·방랑자)의 아침·낮·저녁 각 행동을 단계별 지연(보통: 일반 약 0.95초, 이동·전투·건설 등 핵심 약 1.25초)으로 순차 재생. 상단 AI 배너에 진영·단계·행동 설명과 속도 토글(**느림/보통/빠름/스킵**)·**⏸ 일시정지**가 있고, 지도에는 공터 펄스·이동 연결선과 토큰 이동·전투 ⚔️·주사위/피해 결과가 표시됩니다. 속도 설정은 `localStorage`의 `root_bg_ai_speed_v1`(세이브 `root_bg_save_v1`과 별도)에 저장.
- 타이머는 `clearTimeout` + 턴 토큰(`UI.aiSeq`) 가드로 새 게임·이어하기·타이틀 복귀·승리 시 이전 AI 타이머가 남지 않습니다.
- 빌드: `cd apps/root && gradle assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- 직링크: `https://github.com/PYOSSAM/apk/raw/main/releases/root-boardgame.apk`

## 폴더 구조

```
.
├─ .github/workflows/build-apks.yml   # GitHub Actions: 3개 앱 assembleDebug → APK 아티팩트(+태그 시 Release) — 워크플로우 권한이 있는 토큰 필요
├─ ci/build-apks.workflow.yml         # 위 워크플로우와 같은 내용 (권한 없이도 저장소에 남겨 둔 사본)
├─ signing/debug.keystore             # 모든 앱 공통 debug 서명 키 (비밀번호 android)
├─ apps/
│  ├─ root/                           # 독립 Gradle 프로젝트 (settings.gradle · build.gradle · app/)
│  │  └─ app/src/main/
│  │     ├─ AndroidManifest.xml
│  │     ├─ java/kr/yunpyo/boardgame/root/MainActivity.java
│  │     ├─ res/layout/activity_main.xml · res/values/{strings,colors,themes}.xml
│  │     ├─ res/mipmap-*/ic_launcher.png · ic_launcher_round.png · ic_launcher_foreground.png
│  │     └─ assets/www/index.html + assets/*.jpg
│  ├─ spirit-island/                  # 같은 구조 (kr.yunpyo.boardgame.spiritisland)
│  └─ gloomhaven-jotl/                # 같은 구조 (kr.yunpyo.boardgame.jotl)
└─ README.md
```

## 빌드 방법

### 1) GitHub Actions (권장 · 이 컨테이너에는 JDK/Android SDK가 없음)

> **활성화 메모** · 현재 Pickle의 GitHub 연결 토큰에는 `workflows` 권한이 없어 `.github/workflows/build-apks.yml` 파일을 저장소로 푸시할 수 없었습니다(거부 메시지: refusing to allow a GitHub App to create or update workflow … without `workflows` permission). 워크플로우 내용은 저장소의 **`ci/build-apks.workflow.yml`** 에 그대로 들어 있습니다.
> GitHub 웹(Add file → Create new file → 경로 `.github/workflows/build-apks.yml`)에 그대로 붙여 넣거나, Workflows 권한이 있는 토큰으로 `cp ci/build-apks.workflow.yml .github/workflows/build-apks.yml && git push` 하면 Actions가 살아납니다.
> (이미 만든 APK 3종은 `apps/*/app/build/outputs/apk/debug/app-debug.apk`를 빌드해 `downloads/`에 넣어 두었습니다.)

- `main`에 푸시하거나 Actions 탭에서 **Build APKs → Run workflow**를 실행하면 `ubuntu-latest`에서 3개 앱을 병렬 빌드합니다.
- 결과물: 아티팩트 `root-boardgame-apk`, `spirit-island-apk`, `gloomhaven-jotl-apk` (각각 `<이름>.apk` 1개).
- `v*` 태그를 푸시하거나 `workflow_dispatch`의 `release=true`로 실행하면 같은 APK를 **GitHub Release**에도 첨부합니다.
- 서명: 저장소의 `signing/debug.keystore`(debug 전용 키, 비밀번호 `android` · alias `androiddebugkey`)로 서명합니다. 로컬 빌드와 GitHub Actions 빌드가 **같은 키**로 서명되어 폰에서 바로 사이드로드·업그레이드 설치가 됩니다.

```bash
gh workflow run build-apks.yml            # 또는 main에 push
gh run list --workflow build-apks.yml
gh run download <run-id> -n root-boardgame-apk -D downloads
```

### 2) 로컬 빌드 (JDK 17 + Android SDK platform 34 + Gradle 8.7 이상)

```bash
cd apps/root            # 또는 apps/spirit-island, apps/gloomhaven-jotl
gradle assembleDebug    # → app/build/outputs/apk/debug/app-debug.apk
```

Gradle 래퍼(`gradlew`)는 저장소에 넣지 않았습니다. CI는 `gradle/actions/setup-gradle@v4`로 Gradle 8.7을 설치해 `gradle assembleDebug`로 빌드합니다.

## 설치 방법 (안드로이드 폰)

1. `root-boardgame.apk` · `spirit-island.apk` · `gloomhaven-jotl.apk` 중 원하는 파일을 폰으로 옮깁니다(또는 GitHub Release/아티팩트 링크에서 내려받기).
2. 파일 관리자에서 APK를 눌러 설치합니다. 처음이면 **설정 → 출처를 알 수 없는 앱 설치 허용**(파일 관리자/브라우저)을 켭니다.
3. 설치 후 홈 화면의 아이콘(루트=고양이 기사, 정령섬=숲의 거인 정령, 사자의 턱=레드 가드)을 눌러 실행합니다.
4. 진행 상황은 WebView `localStorage`에 자동 저장됩니다(앱을 지우면 함께 삭제). 이후 다시 빌드한 APK는 같은 키(`signing/debug.keystore`)로 서명되므로 그대로 덮어써 업그레이드할 수 있습니다.

뒤로가기 버튼: 게임 안에서 되돌아갈 화면이 있으면 뒤로, 없으면 “한 번 더 누르면 앱이 종료됩니다” 안내 후 종료합니다.

## 세로 화면(portrait) 최적화 요약

공통

- `viewport` 메타: `width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no, viewport-fit=cover` + `theme-color` 지정, `<html data-wide>` 강제 해제.
- `localStorage` 저장 키는 원본과 **동일** (`root_bg_save_v1` · `si_classic_save_v1` · 사자의 턱 `gh_jotl_*`) → 기존 세이브와 호환.
- 모든 게임 화면을 `height: 100dvh` 고정 + 내부 패널만 스크롤(페이지 전체 세로 스크롤 제거), 하단 탭 바 + 최신 로그 한 줄.
- 상태바·내비게이션바 여백: CSS `env(safe-area-inset-top/bottom)` 패딩 + Android `fitsSystemWindows="true"` + 상태바/내비바 색을 게임 테마색으로.
- 터치 영역: 버튼·탭·카드 최소 44~52px, 본문 글자 12~15px로 상향(9~10px 문구 제거).
- 가로 넘침(`scrollWidth > innerWidth`) 0건 — 360×800 · 390×844 · 412×915 실측(Playwright).

루트 (`apps/root`)

- 타이틀: 배너 42vh + 제목/소개/세력 4종/시작 버튼이 첫 화면에 균형 있게. 겹치던 제목·부제목 줄간격 수정.
- 게임: 하단 탭 **지도·행동 / 상태·카드 / 기록**.
  - 지도·행동: 지도 + 선택한 공터 정보(지도에서 공터를 누르면 바로 아래 표시) + 할 일 버튼(행군·전투·건설·모집·과로 등).
  - 상태·카드: 현재 진영 상태 + 손패 카드.
  - 기록: 게임 로그 전체 목록.
- 상단바: 점수 칩 가로 스크롤 + `라운드 · 차례 진영 · 단계` 한 줄 + 규칙/기록/메뉴 버튼. AI 차례에는 아래에 AI 배너(행동 설명 + 느림/보통/빠름/스킵 + ⏸)가 붙습니다.
- 선택 패널은 세로 화면에서 하단 탭·로그 줄 위에 도킹(지도 가림 0), 드래그·접기 가능.

정령섬 (`apps/spirit-island`)

- 타이틀: 5:4 배너 + 시작/이어하기/규칙 버튼이 첫 화면에. 초보자 룰 카드는 아래로 스크롤.
- 게임: 하단 탭 **지도 / 행동·권능 / 상태**.
  - 지도: 섬 지도(세로에서 글자가 작아지지 않게 지역 번호·지형명·유닛 칩을 약 1.6배 확대) + 지역 현황 + ‘지금 할 일’ 카드.
  - 행동·권능: 정령 상태 · 성장 3택1 · 발동할 권능 · 손패 권능 카드 · 타고난 능력.
  - 상태: 침략자 카드·침략자 수·공포·황폐·정령 현황.
- 지도에서 대상을 골라야 하는 단계(현현 배치·권능 대상 등)가 되면 **자동으로 지도 탭으로 전환**하고, 선택이 끝나면 행동 탭으로 돌아옵니다. 상단의 단계 표시줄·기록 줄은 항상 보입니다.

글룸헤이븐: 사자의 턱 (`apps/gloomhaven-jotl`)

- 전투 화면: 하단 탭 **전장 / 카드·행동 / 파티·상태** + 최신 로그 한 줄.
  - 전장: 라운드·남은 적 박스 + (대상 선택 중이면) 목표 안내 배너 + 헥스 지도(화면 가득, +/−/⤢ 확대 버튼 42px).
  - 카드·행동: 원소 6종 상태 바 + (선택 단계) 용병 탭·손패 카드 2열 그리드·전투 개시 / (턴 단계) 상태 바·상단/하단 행동 선택·남은 손패.
  - 파티·상태: 라운드 박스 · 용병 HP/방패/카드 수 · 주도권 순서 · 상태이상.
- 이동·공격 등 **대상 타일을 고르는 순간 자동으로 전장 탭**으로 넘어가고, 타일을 고르면 카드·행동 탭으로 돌아옵니다.
- 타일 선택 중에는 전장 탭 위에 “🎯 이동할 타일을 선택하세요 (2칸) · 건너뛰기” 배너가 뜹니다.

## 앱 아이콘

- 생성 스크립트: Python PIL로 각 게임 `hero_banner.jpg`에서 중앙 정사각형 크롭 → `mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}`.
  - 루트: 고양이 후작 기사(배너 왼쪽)
  - 정령섬: 대지의 활기찬 힘(나무 거인 정령)
  - 사자의 턱: 레드 가드(방패·뿔 투구)
- `ic_launcher.png`(둥근 사각), `ic_launcher_round.png`(원형), `ic_launcher_foreground.png`(적응형 아이콘 108dp, 가운데 64% 아트) + `mipmap-anydpi-v26/ic_launcher*.xml`.

## MainActivity 동작

- `WebView` 설정: `javaScriptEnabled`, `domStorageEnabled`, `databaseEnabled`, `allowFileAccess`, `allowFileAccessFromFileURLs=true`, `allowUniversalAccessFromFileURLs=false`, `mixedContentMode=NEVER_ALLOW`, `loadWithOverviewMode`, `useWideViewPort`, 확대(핀치줌) 끔.
- `loadUrl("file:///android_asset/www/index.html")` — 오프라인 전용, `android_asset` 밖의 URL은 WebView 밖으로 나가지 않게 차단.
- 상태바·내비바 색: 루트 `#1B2E22`/`#101D16`, 정령섬 `#07171D`/`#07171D`, 사자의 턱 `#0C0A08`/`#0C0A08`.
- 게임 중 화면 꺼짐 방지(`FLAG_KEEP_SCREEN_ON`), `configChanges`로 회전·글자 크기 변경 시 재생성 방지, `onSaveInstanceState`로 WebView 상태 저장.
