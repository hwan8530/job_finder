# 1주차 남은 일 (공개 저장소)

해야 할 것만 적는다. 끝나면 지우고 `week-1-complete.md`로 옮긴다.

- 기준: 2026-12-29 17:16 작업 파일
- 수집기 쪽은 수집기 저장소에 따로 기록함
- `…` = `src/main/java/com/hwan8530/jobfinder`
- **반복 N회** = 같은 원인으로 검사에서 지적된 횟수

## 1. 설정 클래스 등록 (반복 2회)

`jobfinder-app/…/JobfinderApplication.java`

- 지금: 앱 클래스에 `@ConfigurationProperties`. 다른 설정 클래스를 등록하지 않아 수집기 설정 빈이 없음 → 앱이 뜨지 않음
- 방향: 지우고 `@ConfigurationPropertiesScan`. 다른 저장소의 클래스 이름을 몰라도 됨

## 2. `PostingEntity` 정리 (12/30)

`jobfinder-app/…/posting/PostingEntity.java`

- 지금
  - `statusAt`이 `LocalDate`(열은 `timestamptz`)
  - 생성자·변환 메서드가 없음
  - `status`(not null)에 기본값이 없음. Hibernate는 null로 INSERT함
- 방향
  - `OffsetDateTime`
  - `protected` 기본 생성자, `static from(Posting)`, `updateFrom(Posting)`. setter는 열지 않음
  - 필드 기본값 `"미작성"` 또는 `from()`에서 넣음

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
