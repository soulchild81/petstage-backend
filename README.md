# PetStage Backend

펫스테이지 서비스의 백엔드 애플리케이션입니다.

## 🚀 기술 스택

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security**
- **Spring Data JPA**
- **PostgreSQL**
- **Redis**
- **JWT**
- **OAuth2 (네이버, 카카오, 구글)**
- **AWS S3**

## 📁 프로젝트 구조

```
src/main/java/com/petstage/backend/
├── controller/          # REST API 컨트롤러
│   ├── AuthController.java           # 인증 관련 API
│   ├── UserController.java           # 사용자/반려동물 프로필 관리
│   ├── PostController.java           # 성장 앨범(피드) API
│   ├── StoryController.java          # 스토리 API
│   ├── DiaryController.java          # 펫 다이어리 API
│   ├── CommunityController.java      # 커뮤니티(펫모임) API
│   ├── FollowController.java         # 팔로우/팔로잉 API
│   ├── SearchController.java         # 검색 API
│   ├── FileUploadController.java     # 파일 업로드 API
│   └── NotificationController.java   # 알림 API
├── service/             # 비즈니스 로직
├── repository/          # 데이터 접근 계층
├── entity/              # JPA 엔티티
├── dto/                 # 데이터 전송 객체
├── config/              # 설정 클래스
├── security/            # 보안 설정
└── exception/           # 예외 처리
```

## 🔧 주요 기능

### 1. 인증 및 사용자 관리
- 소셜 로그인 (네이버, 카카오, 구글)
- JWT 토큰 기반 인증
- 사용자/반려동물 프로필 관리

### 2. 성장 앨범 (피드)
- 게시물 CRUD
- 이미지/동영상 업로드
- 좋아요/댓글 기능
- 생애 주기별 태그

### 3. 스토리
- 24시간 한정 콘텐츠
- 자동 삭제 스케줄러
- 조회 기록 관리

### 4. 펫 다이어리
- 건강 기록 관리
- 캘린더 뷰
- 비공개 설정

### 5. 커뮤니티 (펫모임)
- 그룹 생성/관리
- 그룹 게시물
- 품종/지역별 검색

### 6. 팔로우 시스템
- 팔로우/언팔로우
- 팔로워/팔로잉 목록
- 추천 알고리즘

### 7. 검색 기능
- 통합 검색
- 해시태그 검색
- 자동완성

### 8. 파일 업로드
- S3 연동
- 이미지 썸네일 생성
- 동영상 트랜스코딩

## 🚀 실행 방법

### 1. 환경 설정
```bash
# PostgreSQL 데이터베이스 생성
createdb petstage

# Redis 서버 실행
redis-server
```

### 2. 환경 변수 설정
```bash
export DB_USERNAME=petstage
export DB_PASSWORD=petstage123
export REDIS_HOST=localhost
export REDIS_PORT=6379
export JWT_SECRET=your-secret-key
export NAVER_CLIENT_ID=your-naver-client-id
export NAVER_CLIENT_SECRET=your-naver-client-secret
export KAKAO_CLIENT_ID=your-kakao-client-id
export KAKAO_CLIENT_SECRET=your-kakao-client-secret
export GOOGLE_CLIENT_ID=your-google-client-id
export GOOGLE_CLIENT_SECRET=your-google-client-secret
export AWS_S3_BUCKET=your-s3-bucket
export AWS_REGION=ap-northeast-2
```

### 3. 애플리케이션 실행
```bash
mvn spring-boot:run
```

## 📚 API 문서

애플리케이션 실행 후 Swagger UI에서 API 문서를 확인할 수 있습니다:
- http://localhost:8080/swagger-ui.html

## 🔗 주요 엔드포인트

### 인증
- `POST /api/auth/login` - 소셜 로그인
- `POST /api/auth/refresh` - 토큰 갱신
- `POST /api/auth/logout` - 로그아웃

### 사용자 관리
- `GET /api/users/{userId}` - 사용자 프로필 조회
- `PUT /api/users/{userId}` - 사용자 프로필 수정
- `POST /api/users/{userId}/pets` - 반려동물 프로필 생성

### 피드
- `GET /api/posts` - 피드 목록 조회
- `POST /api/posts` - 게시물 생성
- `POST /api/posts/{postId}/like` - 좋아요 토글

### 스토리
- `GET /api/stories` - 스토리 목록 조회
- `POST /api/stories` - 스토리 생성
- `POST /api/stories/{storyId}/view` - 스토리 조회

### 다이어리
- `GET /api/diary/calendar/{petId}` - 다이어리 캘린더 조회
- `POST /api/diary/entries` - 다이어리 엔트리 생성

### 커뮤니티
- `GET /api/communities` - 커뮤니티 목록 조회
- `POST /api/communities` - 커뮤니티 생성
- `POST /api/communities/{communityId}/join` - 커뮤니티 가입

### 팔로우
- `POST /api/follow/{targetUserId}` - 팔로우 토글
- `GET /api/follow/followers/{userId}` - 팔로워 목록
- `GET /api/follow/following/{userId}` - 팔로잉 목록

### 검색
- `GET /api/search` - 통합 검색
- `GET /api/search/users` - 사용자 검색
- `GET /api/search/posts` - 게시물 검색

## 🧪 테스트

```bash
# 단위 테스트 실행
mvn test

# 통합 테스트 실행
mvn verify
```

## 📝 개발 가이드

### 코드 스타일
- Java 컨벤션 준수
- Lombok 사용
- Validation 어노테이션 활용
- RESTful API 설계 원칙 준수

### 보안
- JWT 토큰 기반 인증
- OAuth2 소셜 로그인
- 입력 데이터 검증
- SQL 인젝션 방지

### 성능
- 페이징 처리
- Redis 캐싱
- 이미지 최적화
- 데이터베이스 인덱싱
