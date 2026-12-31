# 1주차 남은 일 (공개 저장소)

해야 할 것만 적는다. 끝나면 지우고 `week-1-complete.md`로 옮긴다.

- 기준: 2026-12-30 23:10 커밋 `86500c5`
- 수집기 쪽은 수집기 저장소에 따로 기록함
- `…` = `src/main/java/com/hwan8530/jobfinder`
- **반복 N회** = 같은 원인으로 검사에서 지적된 횟수

## 1. `normCompany` 정규식에 플래그가 없음 (반복 7회, Python 표현을 옮기며 동작이 바뀜)

`jobfinder-core/…/core/common/util/CompanyNormalizer.java`

- 지금: `replaceAll("…\\b(inc|corp|co|ltd)\\b…")`을 플래그 없이 씀. 자바 기본 `\b`는 한글을 단어 글자로 보지 않음
  - `에코co` → 원본 `에코co`, 지금 `에코`(원본은 한글 바로 뒤의 `co`를 지우지 않음)
- 방향: `StringUtils`의 `FLAGS`로 `static final Pattern` 두 개를 컴파일해 `matcher().replaceAll("")`. `toLowerCase(Locale.ROOT)`

## 2. `updateFrom`이 바꾸는 칸이 원본보다 적음 (반복 2회)

`jobfinder-app/…/posting/PostingEntity.java`, `PostingService.java`

- 지금: `title`, `deadline`만 바꾸고, 새 sig를 받지 않음
- 방향: `updateFrom(Posting p, String sig)`로 `sig`·`company`·`title`·`url`·`location`·`deadline`을 갱신. `status`·`note`는 그대로

## 3. 조회 API 파라미터 중복 (반복 2회)

`jobfinder-app/…/posting/PostingController.java`

- 지금: `@RequestParam page`·`size`와 `Pageable`을 함께 받음
- 방향: `Pageable`만 받음(기본 크기는 `@PageableDefault(size = 20)`)

## 4. 테스트 (완료 기준 1-1~1-5)

- 1-1 `saveAll` 두 번 저장, 1-3 `@WebMvcTest`, `contextLoads`가 DB 없이 실패하지 않게
- core 테스트는 지어낸 회사명으로(`new SigMaker(new CompanyNormalizer(Map.of(...)))`)
- 작성법: 이식 문서의 '테스트 작성법' 탭

## 선택

- `firstSeen = LocalDate.now()`는 서버 시간대를 따름 → `Clock` 주입 또는 `ZoneId.of("Asia/Seoul")`
- `Page`를 그대로 JSON으로 돌려주면 Spring Data가 경고를 남김
- `saveAll`에서 이미 있는 엔티티는 `save()` 없이도 반영됨(변경 감지)
