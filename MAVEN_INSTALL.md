# Maven 설치 가이드 (Windows)

## 1. Maven 다운로드

### 추천 버전: **Apache Maven 3.9.12** (최신 안정 버전)

1. Maven 공식 사이트 접속: https://maven.apache.org/download.cgi
2. **Apache Maven 3.9.12** 섹션에서 **Binary zip archive** 다운로드
   - 파일명: `apache-maven-3.9.12-bin.zip`
   - 이 버전은 모든 사용자에게 권장되는 최신 안정 버전입니다
3. 적절한 위치에 압축 해제 (예: `C:\Program Files\Apache\maven` 또는 `C:\tools\maven`)

> **참고**: Maven 3.9+ 버전은 JDK 8 이상이 필요합니다. 현재 프로젝트는 Java 17을 사용하므로 문제없습니다.

## 2. 환경 변수 설정

### 방법 1: GUI로 설정 (권장)

1. **시스템 속성 열기**
   - `Win + R` → `sysdm.cpl` 입력 → Enter
   - 또는: 제어판 → 시스템 → 고급 시스템 설정

2. **환경 변수 버튼 클릭**

3. **시스템 변수에서 새로 만들기**
   - 변수 이름: `MAVEN_HOME`
   - 변수 값: Maven 설치 경로 (예: `C:\Program Files\Apache\maven`)

4. **Path 변수 편집**
   - 시스템 변수에서 `Path` 선택 → 편집
   - 새로 만들기 → `%MAVEN_HOME%\bin` 추가
   - 확인 클릭

### 방법 2: 명령 프롬프트로 설정 (관리자 권한 필요)

```cmd
# MAVEN_HOME 설정 (실제 경로로 변경)
setx MAVEN_HOME "C:\Program Files\Apache\maven" /M

# Path에 추가 (실제 경로로 변경)
setx PATH "%PATH%;%MAVEN_HOME%\bin" /M
```

## 3. 설치 확인

**새로운 명령 프롬프트 또는 PowerShell을 열고** (환경 변수 적용을 위해):

```cmd
mvn -version
```

다음과 같은 출력이 나오면 성공:
```
Apache Maven 3.9.12
Maven home: C:\Program Files\Apache\maven
Java version: 17.0.x
...
```

## 4. 프로젝트 실행

설치가 완료되면 프로젝트 디렉토리에서:

```cmd
mvn spring-boot:run
```

## 주의사항

- 환경 변수 설정 후 **반드시 새로운 터미널을 열어야** 변경사항이 적용됩니다
- Java가 설치되어 있어야 합니다 (Java 17 권장)
- Java 설치 확인: `java -version`
