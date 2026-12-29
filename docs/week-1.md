# 1주차 남은 일 (공개 저장소)

해야 할 것만 적는다. 끝나면 지우고 `week-1-complete.md`로 옮긴다.

- 기준: 2026-12-29 21:59 작업 파일
- 수집기 쪽은 수집기 저장소에 따로 기록함
- `…` = `src/main/java/com/hwan8530/jobfinder`
- **반복 N회** = 같은 원인으로 검사에서 지적된 횟수

## 1. `PostingEntity`에 값을 넣고 고칠 수 있게 (12/30)

`jobfinder-app/…/posting/PostingEntity.java`

엔티티는 `postings` 테이블의 한 줄을 Java 객체로 옮긴 것. 지금은 칸(필드)만 있고 값을 넣을 방법이 없어 저장을 시작할 수 없음.

### 1-1. `statusAt` 타입

- 지금: DB 칸은 날짜+시각+시간대(`timestamptz`), Java 필드는 날짜만(`LocalDate`)
- 문제: 저장하면 시각이 00:00으로 들어가고, 읽으면 시각이 잘림
- 방향: `OffsetDateTime`(날짜+시각+시간대)

### 1-2. 객체를 만드는 세 가지 길

| 만드는 상황 | 누가 부르나 | 만들 것 |
| --- | --- | --- |
| DB에서 읽어 올 때 | JPA(Hibernate) | 빈 생성자 `protected PostingEntity() {}` |
| 처음 보는 공고를 저장할 때 | 저장 Service | `static PostingEntity from(Posting p)` |
| 이미 있는 공고를 다시 수집했을 때 | 저장 Service | `void updateFrom(Posting p)` |

- 빈 생성자: JPA는 빈 객체를 먼저 만든 뒤 칸을 채움. 다른 코드가 빈 객체를 만들지 못하게 `protected`
- `from`: `Posting`의 값을 엔티티 칸에 옮겨 새 줄을 만듦
- `updateFrom`: 제목·마감처럼 사이트에서 바뀔 수 있는 칸만 덮어씀. `status` 같은 사용자가 정한 칸은 건드리지 않음
- setter를 열지 않는 이유: 어디서든 `setStatus(…)`를 부를 수 있으면 값이 바뀐 곳을 찾기 어려움. 바꾸는 길을 위 두 메서드로 좁힘

### 1-3. `status` 기본값

- 지금: 필드 `status`에 값이 없음(`null`). DB에는 `default '미작성'`이 있음
- 문제: DB 기본값은 INSERT에서 그 칸을 **빼면** 쓰임. Hibernate는 모든 칸을 넣으므로 `status = null`을 직접 넣고, `not null` 제약에 걸려 저장이 실패함
- 방향: Java 쪽에서 처음부터 넣음. 필드에 `= "미작성"` 또는 `from()` 안에서

## 2. 수집기 설정 파일 불러오기

`jobfinder-app/src/main/resources/application.yaml`

- 지금: 수집기 저장소가 같은 이름의 `application.yaml`을 두어 이 파일이 가려짐
- 방향: 이 파일에 `spring.config.import: optional:classpath:collectors.yaml`을 넣음. 수집기 쪽은 `collectors.yaml`로 이름을 바꿈. `optional:`이라 이 저장소만으로 CI를 돌려도 문제없음

## 3. 저장 메서드 (12/30, 완료 기준 1-1)

`jobfinder-app/…/posting/PostingService.java`

- 지금: 없음
- 방향: `saveAll(List<Posting>)`. `findByPostingKey`로 있으면 `updateFrom`, 없으면 `from`. `@Transactional`이면 변경 감지로 반영

## 4. 페이지 조회 (12/31, 완료 기준 1-3)

`jobfinder-app/…/posting/PostingController.java`, `PostingService.java`, `PostingDTO.java`

- 지금: `GET /list`가 전체 목록을 돌려줌. 응답 필드 `company_name`
- 방향: `GET /postings?page=0&size=20`, `Pageable` → `findAll(pageable).map(PostingTitle::from)`. 필드는 `companyName`

## 선택

- `PostingEntity`의 `deadLine` → `deadline`이면 `@Column(name = …)`이 필요 없음
- `Posting.java`, `PostingSource.java`의 diff가 파일 전체로 보임(줄바꿈 문자). `.gitattributes`에 `* text=auto eol=lf`
