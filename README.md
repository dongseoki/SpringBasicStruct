# Spring Basic Struct

헥사고날 아키텍처를 적용한 Spring Boot 3.x 프로젝트의 초기 골격입니다.

## 🏗️ 아키텍처

이 프로젝트는 **헥사고날 아키텍처(Hexagonal Architecture)**를 기반으로 구성되어 있습니다.

### 패키지 구조

```
src/main/java/com/company/projectname/
├── common/                    # 공통 유틸리티 및 DTO
├── infrastructure/           # 인프라 계층
│   ├── config/              # Spring 설정
│   ├── persistence/         # JPA Entity, Repository
│   └── client/              # 외부 API 클라이언트
└── domain/                  # 도메인 계층
    └── {feature}/           # 기능별 도메인
        ├── application/     # Use Case, Service
        ├── port/           # Port 인터페이스
        │   ├── in/         # Input Port
        │   └── out/        # Output Port
        ├── domain/         # Domain Model
        └── adapter/        # Adapter
            ├── in/         # Controller, Event Listener
            └── out/        # Repository, Client 구현
```

## 🚀 기술 스택

- **Java 21** (LTS)
- **Spring Boot 3.3.x**
- **Spring Data JPA**
- **MySQL 8.0**
- **Gradle 8.11.1**
- **Docker & Docker Compose**
- **Flyway** (DB 마이그레이션)
- **MapStruct** (DTO 변환)
- **SpringDoc OpenAPI** (API 문서화)
- **WebClient** (외부 API 호출)

## 📋 요구사항

- Java 21+
- Docker & Docker Compose
- Gradle (또는 Gradle Wrapper 사용)

## 🛠️ 로컬 실행 방법

### 1. Docker Compose로 실행 (권장)

```bash
# 프로젝트 클론
git clone <repository-url>
cd spring-basic-struct

# Docker Compose로 실행
docker-compose up --build

# 백그라운드 실행
docker-compose up -d --build
```

### 2. 로컬 환경에서 실행

```bash
# MySQL 실행 (Docker)
docker run --name mysql -e MYSQL_ROOT_PASSWORD=password -e MYSQL_DATABASE=spring_basic_struct -p 3306:3306 -d mysql:8.0

# 애플리케이션 실행
./gradlew bootRun
```

## 📖 API 문서

애플리케이션 실행 후 다음 URL에서 API 문서를 확인할 수 있습니다:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🧪 테스트

```bash
# 전체 테스트 실행
./gradlew test

# 특정 테스트 실행
./gradlew test --tests "UserServiceTest"
```

## 🐳 Docker 배포

### 이미지 빌드

```bash
docker build -t spring-basic-struct:latest .
```

### 컨테이너 실행

```bash
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DB_HOST=your-db-host \
  -e DB_USERNAME=your-username \
  -e DB_PASSWORD=your-password \
  spring-basic-struct:latest
```

## 🔧 환경별 설정

프로파일별 설정 파일이 제공됩니다:

- `application-local.yml`: 로컬 개발 환경
- `application-dev.yml`: 개발 환경
- `application-staging.yml`: 스테이징 환경
- `application-prod.yml`: 운영 환경

## 📁 주요 기능

### 1. 사용자 관리 (User Domain)

헥사고날 아키텍처 패턴을 보여주는 샘플 도메인입니다.

**API 엔드포인트:**
- `POST /api/v1/users` - 사용자 생성
- `GET /api/v1/users/{id}` - 사용자 조회
- `GET /api/v1/users/email/{email}` - 이메일로 사용자 조회

### 2. 공통 기능

- **예외 처리**: `GlobalExceptionHandler`로 통합 예외 처리
- **API 응답**: 표준화된 `ApiResponse` 형식
- **유효성 검증**: Bean Validation 적용
- **로깅**: 환경별 로그 레벨 설정
- **헬스 체크**: Spring Actuator 활용

## 🔄 헥사고날 아키텍처 패턴

### 1. Domain Layer (도메인 계층)
- **Domain Model**: 비즈니스 로직이 포함된 핵심 도메인 객체
- **Port**: 도메인과 외부 계층 간의 인터페이스 정의

### 2. Application Layer (애플리케이션 계층)
- **Use Case**: 비즈니스 로직을 구현하는 서비스
- **Port 구현**: 도메인의 Port를 구현

### 3. Infrastructure Layer (인프라 계층)
- **Adapter**: 외부 시스템과의 연동을 담당
- **Persistence**: 데이터베이스 연동
- **Configuration**: Spring 설정

### 4. Adapter Layer (어댑터 계층)
- **Input Adapter**: Controller, Event Listener 등
- **Output Adapter**: Repository, External API Client 등

## 📝 개발 가이드

### 새로운 도메인 추가하기

1. `domain/{feature}` 디렉토리 생성
2. 도메인 모델 작성 (`domain/` 패키지)
3. Port 인터페이스 정의 (`port/in/`, `port/out/`)
4. Use Case 구현 (`application/`)
5. Adapter 구현 (`adapter/in/`, `adapter/out/`)
6. Infrastructure 구현 (`infrastructure/`)

### 예외 처리

```java
// 비즈니스 예외 발생
throw new BusinessException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다.");

// HTTP 상태 코드와 함께
throw new BusinessException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다.", HttpStatus.NOT_FOUND);
```

### API 응답 형식

```json
{
  "success": true,
  "message": "사용자가 성공적으로 생성되었습니다",
  "data": {
    "id": 1,
    "email": "user@example.com",
    "name": "홍길동",
    "phoneNumber": "010-1234-5678",
    "status": "ACTIVE"
  },
  "timestamp": "2024-01-01T00:00:00"
}
```

## 🤝 기여하기

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 라이선스

이 프로젝트는 Apache 2.0 라이선스 하에 배포됩니다. 자세한 내용은 `LICENSE` 파일을 참조하세요.
