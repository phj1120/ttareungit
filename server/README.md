# 따릉이 위젯 서버

서울시 따릉이 보관소 정보를 제공하는 Spring Boot API 서버입니다.

## 기능

- 사용자 회원가입/로그인
- 즐겨찾기 보관소 관리 (CRUD)
- 시간대별 즐겨찾기 보관소 설정
- 서울시 따릉이 API 프록시
- 실시간 자전거 대수 정보 제공

## 기술 스택

- **언어**: Kotlin
- **프레임워크**: Spring Boot 3.4.0
- **데이터베이스**: PostgreSQL
- **빌드 도구**: Gradle

## 개발 환경 설정

### 1. PostgreSQL 설치 및 설정

```bash
# PostgreSQL 설치 (macOS)
brew install postgresql
brew services start postgresql

# 데이터베이스 및 사용자 생성
createdb ttareungit
createuser ttareungit
psql -c "ALTER USER ttareungit WITH PASSWORD 'password';"
psql -c "GRANT ALL PRIVILEGES ON DATABASE ttareungit TO ttareungit;"
```

### 2. 서울시 API 키 설정

1. [서울시 공공데이터 포털](https://data.seoul.go.kr/)에서 API 키 발급
2. `src/main/resources/application.properties`에서 API 키 설정:
   ```properties
   seoul.bike.api.key=your-actual-api-key
   ```

### 3. 애플리케이션 실행

```bash
# 빌드
./gradlew build

# 실행
./gradlew bootRun
```

## API 엔드포인트

### 인증 관련
- `POST /api/auth/register` - 회원가입
- `POST /api/auth/login` - 로그인

### 즐겨찾기 보관소 관리
- `GET /api/favorite-stations?userId={userId}` - 즐겨찾기 목록 조회
- `GET /api/favorite-stations/current-time?userId={userId}` - 현재 시간대 즐겨찾기 조회
- `POST /api/favorite-stations?userId={userId}` - 즐겨찾기 추가
- `PUT /api/favorite-stations/{stationId}?userId={userId}` - 즐겨찾기 수정
- `DELETE /api/favorite-stations/{stationId}?userId={userId}` - 즐겨찾기 삭제

### 따릉이 보관소 정보
- `GET /api/stations/public/all` - 모든 보관소 정보 조회
- `GET /api/stations/public/{stationId}` - 특정 보관소 정보 조회
- `POST /api/stations/public/by-ids` - 여러 보관소 정보 조회

## 데이터베이스 스키마

### users 테이블
- `id` (BIGINT, PK)
- `email` (VARCHAR, UNIQUE)
- `password` (VARCHAR)
- `nickname` (VARCHAR)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

### favorite_stations 테이블
- `id` (BIGINT, PK)
- `user_id` (BIGINT, FK)
- `station_id` (VARCHAR)
- `station_name` (VARCHAR)
- `display_order` (INTEGER)
- `start_time` (TIME)
- `end_time` (TIME)
- `is_active` (BOOLEAN)
- `created_at` (TIMESTAMP)

## 개발 명령어

```bash
# 빌드
./gradlew build

# 테스트 실행
./gradlew test

# 실행
./gradlew bootRun

# 코드 포맷팅 (ktlint 사용 시)
./gradlew ktlintFormat
```