# Java CRUD Application

Spring Boot를 사용한 MVC 패턴 기반 CRUD 애플리케이션입니다.

## 프로젝트 구조

```
src/
├── main/
│   ├── java/
│   │   └── com/example/crud/
│   │       ├── CrudApplication.java      # 메인 애플리케이션
│   │       ├── controller/               # Controller 계층 (요청 처리)
│   │       │   └── UserController.java
│   │       ├── service/                  # Service 계층 (비즈니스 로직)
│   │       │   └── UserService.java
│   │       ├── repository/               # Repository 계층 (데이터 접근)
│   │       │   └── UserRepository.java
│   │       └── model/                    # Entity 모델
│   │           └── User.java
│   └── resources/
│       └── application.properties        # 설정 파일
└── pom.xml                                # Maven 의존성 관리
```

## 기술 스택

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (인메모리 데이터베이스)
- **SpringDoc OpenAPI (Swagger)** - API 문서화
- **Maven**

## MVC 패턴 구조

- **Model**: `User` 엔티티 클래스
- **View**: REST API 응답 (JSON)
- **Controller**: `UserController` - HTTP 요청 처리
- **Service**: `UserService` - 비즈니스 로직 처리
- **Repository**: `UserRepository` - 데이터베이스 접근

## API 엔드포인트

### 1. 사용자 생성 (Create)
```
POST /api/users
Content-Type: application/json

{
  "name": "홍길동",
  "email": "hong@example.com",
  "address": "서울시 강남구"
}
```

### 2. 모든 사용자 조회 (Read All)
```
GET /api/users
```

### 3. 사용자 조회 (Read by ID)
```
GET /api/users/{id}
```

### 4. 사용자 수정 (Update)
```
PUT /api/users/{id}
Content-Type: application/json

{
  "name": "홍길동",
  "email": "hong@example.com",
  "address": "서울시 서초구"
}
```

### 5. 사용자 삭제 (Delete)
```
DELETE /api/users/{id}
```

## 사전 요구사항

- **Java 17 이상** 설치 필요
- **Maven** 설치 필요 (시스템 전역 설치 또는 Maven Wrapper 사용)

> 💡 **Maven 설치 방법**: `MAVEN_INSTALL.md` 파일 참고

## 실행 방법

### 방법 1: 빌드와 실행을 한 번에 (권장)
```bash
mvn spring-boot:run
```
이 명령어는 자동으로 컴파일하고 애플리케이션을 실행합니다. 별도 빌드 과정이 필요 없습니다.

### 방법 2: 빌드 후 실행 (JAR 파일 생성이 필요한 경우)
```bash
# 1. 빌드 (JAR 파일 생성)
mvn clean install

# 2. 생성된 JAR 파일 실행
java -jar target/java-crud-1.0.0.jar
```

애플리케이션이 실행되면 `http://localhost:8080`에서 접근 가능합니다.

## 접근 가능한 경로

- **홈 페이지**: `http://localhost:8080/` - API 정보 및 엔드포인트 안내
- **사용자 API**: `http://localhost:8080/api/users` - CRUD 작업

## Swagger UI 접근

API 문서 및 테스트를 위한 Swagger UI에 접근하려면:
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api-docs`

Swagger UI에서 모든 API 엔드포인트를 확인하고 직접 테스트할 수 있습니다.

## H2 콘솔 접근

개발 중 H2 데이터베이스 콘솔에 접근하려면:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (비워두기)

## 테스트 예시

### cURL 명령어 예시

**사용자 생성:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"홍길동\",\"email\":\"hong@example.com\",\"address\":\"서울시 강남구\"}"
```

**모든 사용자 조회:**
```bash
curl http://localhost:8080/api/users
```

**사용자 조회 (ID: 1):**
```bash
curl http://localhost:8080/api/users/1
```

**사용자 수정:**
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"홍길동\",\"email\":\"hong@example.com\",\"address\":\"서울시 서초구\"}"
```

**사용자 삭제:**
```bash
curl -X DELETE http://localhost:8080/api/users/1
```
