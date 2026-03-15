# Cross-Schema Transaction Demo

PostgreSQL에서 스키마(public, archive)가 달라도 하나의 `@Transactional`로 묶이는지 검증하는 프로젝트입니다.

## 실행 방법

### 1. PostgreSQL 실행
```bash
docker-compose up -d
```

### 2. 애플리케이션 실행
```bash
./gradlew bootRun
```

### 3. 테스트

#### 현재 데이터 확인
```bash
curl -s localhost:8080/api/data | jq
```

#### 회원 탈퇴 실행 (userId=1001)
```bash
curl -s -X POST localhost:8080/api/withdraw/1001 | jq
```

#### 탈퇴 후 데이터 확인
```bash
# public.member → 마스킹됨 (name, email, phone = ***)
# archive.member → 원본 보관됨
curl -s localhost:8080/api/data | jq
```

#### 롤백 테스트 (userId=1002)
```bash
# archive 저장 후 의도적으로 예외 발생 → 전체 롤백
curl -s -X POST localhost:8080/api/withdraw-with-error/1002 | jq

# 데이터 확인 → 1002는 변경 없어야 함
curl -s localhost:8080/api/data | jq
```

## 검증 포인트

1. **크로스 스키마 트랜잭션**: `public` → `archive` 저장 + `public` 마스킹이 하나의 트랜잭션
2. **롤백 검증**: archive 저장 후 예외 발생 시, archive 저장도 함께 롤백됨
3. **JPA @Table(schema=...)**: 엔티티별로 스키마 지정만으로 동작

## 프로젝트 구조

```
src/main/kotlin/com/example/demo/
├── entity/
│   ├── PublicEntities.kt      # public 스키마 엔티티 (Member, Address, PaymentMethod)
│   └── ArchiveEntities.kt     # archive 스키마 엔티티 (ArchivedMember, ...)
├── repository/
│   └── Repositories.kt        # public + archive 리포지토리
├── service/
│   └── WithdrawalService.kt   # 탈퇴 로직 (@Transactional)
└── controller/
    └── WithdrawalController.kt # 테스트 API
```
