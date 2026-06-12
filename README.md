# DummyDataGenerator

테스트용 더미 데이터를 생성하여 JSON 파일 기반 DB에 저장하는 도구입니다.

## 개요

카테고리별 한국어 상품 이름 템플릿을 이용해 랜덤 상품 데이터(이름, 가격, 재고, 카테고리)를 생성하고, `product:{id}` 키 형식의 JSON 파일로 영속화합니다.

### 생성 데이터 형식

```json
{
  "product:1": { "name": "무선 블루투스 이어폰", "price": 45000, "stock": 120, "category": "전자기기" },
  "product:2": { "name": "노트북 스탠드",         "price": 25000, "stock": 75,  "category": "주변기기" }
}
```

### 지원 카테고리

| 카테고리 | 가격 범위 |
|----------|-----------|
| 전자기기 | 5,000 ~ 500,000원 |
| 주변기기 | 3,000 ~ 80,000원 |
| 생활용품 | 2,000 ~ 100,000원 |
| 의류     | 5,000 ~ 150,000원 |
| 식품     | 3,000 ~ 50,000원 |

> 가격은 100원 단위로 반올림됩니다.

## 요구사항

- Java 17+
- Gradle 9.x (Wrapper 포함)

## 빌드 및 실행

```bash
# 빌드
./gradlew build

# 실행 (기본값: db.json, 5건 생성)
./gradlew run

# 실행 (파일 경로와 생성 건수 지정)
./gradlew run --args="my_db.json 10"
```

> Windows에서는 `./gradlew` 대신 `.\gradlew` 또는 `gradlew.bat`을 사용합니다.

실행 결과 예시:

```
=== Dummy Data Generator ===
DB 파일  : db.json
생성 전  : 0 건
생성 후  : 5 건 (+5)

product:1    : {name='게이밍 헤드셋', price=213,400원, stock=317, category='전자기기'}
product:2    : {name='텀블러', price=47,600원, stock=88, category='생활용품'}
product:3    : {name='원두 커피', price=18,200원, stock=204, category='식품'}
product:4    : {name='후드 집업', price=92,000원, stock=51, category='의류'}
product:5    : {name='USB 허브', price=34,500원, stock=139, category='주변기기'}
```

## 테스트

```bash
# 전체 테스트 실행
./gradlew test

# 특정 테스트 클래스 실행
./gradlew test --tests "org.example.db.JsonDatabaseTest"
./gradlew test --tests "org.example.generator.DummyDataGeneratorTest"

# 특정 테스트 메서드 실행
./gradlew test --tests "org.example.generator.DummyDataGeneratorTest.지정한_개수만큼_생성된다"
```

## 아키텍처

```
src/main/java/org/example/
├── model/
│   └── Product.java             # 상품 데이터 모델 (name, price, stock, category)
├── db/
│   └── JsonDatabase.java        # JSON 파일 기반 key-value 저장소
├── generator/
│   └── DummyDataGenerator.java  # 랜덤 더미 데이터 생성기
└── Main.java                    # CLI 진입점
```

### 주요 클래스

**`JsonDatabase`**
- 생성자에서 JSON 파일을 자동으로 로드하며, 파일이 없으면 빈 상태로 시작합니다.
- `put()` / `get()` / `getAll()`로 데이터를 조작하고, `save()`를 호출해야 파일에 반영됩니다.
- `nextId()`는 현재 저장된 항목 수 + 1을 반환합니다.

**`DummyDataGenerator`**
- `generate()` — 상품 1건 생성 (DB 저장 없음)
- `generate(int count)` — 지정 수량 생성 (DB 저장 없음)
- `insertIntoDb(int count)` — 생성 후 DB에 저장, 기존 데이터가 있으면 이어서 추가

고정 seed 생성자(`DummyDataGenerator(db, seed)`)를 사용하면 테스트에서 재현 가능한 결과를 얻을 수 있습니다.

## 의존성

| 라이브러리 | 버전 | 용도 |
|-----------|------|------|
| jackson-databind | 2.17.0 | JSON 직렬화/역직렬화 |
| junit-jupiter (JUnit 6) | 6.0.0 | 단위 테스트 |
