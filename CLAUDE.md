# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 프로젝트 개요

Java 기반의 더미 데이터 생성기 프로젝트입니다. Gradle(Kotlin DSL)로 빌드되며, JUnit Jupiter(JUnit 6)를 테스트 프레임워크로 사용합니다.

## 빌드 및 테스트 명령어

```bash
# 빌드
./gradlew build

# 전체 테스트 실행
./gradlew test

# 특정 테스트 클래스 실행
./gradlew test --tests "com.example.MyTest"

# 특정 테스트 메서드 실행
./gradlew test --tests "com.example.MyTest.myMethod"

# 빌드 없이 테스트만 실행
./gradlew test --rerun-tasks

# 클린 빌드
./gradlew clean build
```

Windows에서는 `./gradlew` 대신 `gradlew.bat` 또는 `.\gradlew`를 사용합니다.

## 아키텍처

- **빌드 시스템**: Gradle with Kotlin DSL (`build.gradle.kts`)
- **소스 루트**: `src/main/java/` — 프로덕션 코드
- **테스트 루트**: `src/test/java/` — JUnit Jupiter 테스트
- **그룹 ID**: `org.example`
- **JUnit 버전**: 6.0.0 (BOM 관리)

소스 디렉터리 구조는 표준 Maven/Gradle 레이아웃을 따릅니다. 패키지 구조는 `src/main/java/` 아래에 추가되는 코드에 따라 결정됩니다.
