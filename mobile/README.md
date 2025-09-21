# 따릉이 위젯 모바일 앱

서울시 따릉이 보관소 현황을 확인할 수 있는 Kotlin Multiplatform 모바일 앱입니다.

## 기능

- 즐겨찾기 보관소 관리
- 시간대별 보관소 표시
- 실시간 자전거 대수 확인
- Android 홈 화면 위젯
- iOS 위젯 (추후 구현)

## 기술 스택

- **언어**: Kotlin
- **플랫폼**: Kotlin Multiplatform Mobile
- **UI**: Compose Multiplatform
- **네트워킹**: Ktor Client
- **위젯**: Glance (Android), WidgetKit (iOS)

## 프로젝트 구조

```
src/
├── commonMain/              # 공통 비즈니스 로직
│   └── kotlin/
│       └── com/ttareungit/mobile/
│           ├── data/
│           │   ├── api/     # API 클라이언트
│           │   ├── model/   # 데이터 모델
│           │   └── repository/ # 리포지토리
│           └── ...
├── androidMain/             # Android 전용 코드
│   ├── kotlin/
│   │   └── com/ttareungit/mobile/
│   │       ├── MainActivity.kt
│   │       └── widget/      # Android 위젯
│   ├── AndroidManifest.xml
│   └── res/                 # Android 리소스
└── iosMain/                 # iOS 전용 코드 (추후 구현)
    └── kotlin/
```

## 개발 환경 설정

### 요구사항
- JDK 11 이상
- Android Studio (Android 개발용)
- Xcode (iOS 개발용, macOS에서만)
- 서버가 실행 중이어야 함 (`../server` 디렉토리)

### 빌드 및 실행

```bash
# Android 빌드
./gradlew assembleDebug

# Android 앱 실행 (에뮬레이터/디바이스 필요)
./gradlew installDebug

# iOS 빌드 (macOS에서만)
./gradlew iosX64Test

# 모든 플랫폼 빌드
./gradlew build
```

### 서버 연결 설정

기본적으로 `http://localhost:8080`에서 실행되는 서버에 연결됩니다.
실제 디바이스에서 테스트할 때는 `src/commonMain/kotlin/com/ttareungit/mobile/data/api/ApiClient.kt`에서 서버 주소를 수정하세요.

## Android 위젯

### 설치 방법
1. 앱을 설치합니다
2. 홈 화면에서 빈 공간을 길게 터치
3. "위젯" 선택
4. "따릉이 위젯" 찾아서 추가

### 위젯 기능
- 현재 시간대에 해당하는 즐겨찾기 보관소 표시
- 각 보관소의 실시간 자전거 대수 표시
- 위젯 터치 시 앱 실행
- 30분마다 자동 업데이트

## API 연동

이 앱은 `../server` 디렉토리의 Spring Boot 서버와 연동됩니다.
서버가 실행되지 않으면 앱이 정상적으로 작동하지 않습니다.

### 주요 API 엔드포인트
- `GET /api/favorite-stations/current-time?userId={userId}` - 현재 시간대 즐겨찾기 조회
- `GET /api/stations/public/all` - 모든 보관소 정보 조회
- `POST /api/favorite-stations` - 즐겨찾기 추가

## 개발 참고사항

### 공통 코드 (commonMain)
- 데이터 모델, API 클라이언트, 비즈니스 로직
- 플랫폼 독립적인 코드만 포함

### Android 전용 (androidMain)
- Activity, Widget Provider
- Android 전용 UI 컴포넌트
- Android 리소스 파일

### iOS 전용 (iosMain)
- 향후 iOS 위젯 구현 예정
- iOS 전용 네이티브 기능

## 향후 계획

- [ ] iOS 위젯 구현
- [ ] 사용자 인증 UI
- [ ] 즐겨찾기 보관소 추가/편집 UI
- [ ] 시간대별 설정 UI
- [ ] 위젯 설정 화면
- [ ] 다크 모드 지원