# 1주차 남은 일 (공개 저장소)

해야 할 것만 적는다. 끝나면 지우고 `week-1-complete.md`로 옮긴다.

- 기준: 2026-12-30 16:09 작업 파일
- 수집기 쪽은 수집기 저장소에 따로 기록함
- `…` = `src/main/java/com/hwan8530/jobfinder`
- **반복 N회** = 같은 원인으로 검사에서 지적된 횟수

## 1. 수집기 설정이 불러와지지 않음 (반복 5회)

`jobfinder-app/src/main/resources/application.yaml`

- 지금: `import:` 아래에 `optional: classpath:collectors.yaml`로 씀. YAML에서는 `optional`이라는 키가 생겨 `spring.config.import.optional`이 되고, Spring은 이것을 import로 읽지 않음
- 결과: `collectors.yaml`이 안 읽혀 `site-a.base`가 null, 요청 간격이 0
- 방향: 한 줄 값으로 `import: "optional:classpath:collectors.yaml"`(따옴표 권장)
- 확인: 앱 시작 로그에서 `collectors.yaml`을 읽었는지(설정 파일 탭 7절)

## 2. `makeSig`·`normCompany`가 원본과 다른 값을 냄 (반복 6회, Python 표현을 옮기며 동작이 바뀜)

`jobfinder-core/…/core/common/util/StringUtils.java`

- 지금
  - `replaceFirst`를 씀. Python `re.sub`는 **모두** 바꿈. 첫 번째만 지워 공백·`corp` 등이 남음
    - `주식회사 우아한 형제들` → 원본 `우아한형제들`, 지금 `우아한 형제들`
    - `ABC Corp.` → 원본 `abc`, 지금 `abccorp.`
  - `"\bsw\b"`: 자바 문자열에서 `\b`는 백스페이스 글자. 정규식 `\b`는 `\\b`
  - `SIG_NOISE`에 플래그가 없음(`\bjunior\b`, `\d`가 원본과 다르게 동작할 수 있음)
  - `CO_ALIAS`(회사 별칭) 변환이 없음
- 방향
  - `replaceFirst` → `replaceAll`(또는 컴파일한 `Pattern`의 `matcher().replaceAll`)
  - `\\bsw\\b`, `SIG_NOISE`에도 `FLAGS`
  - `normCompany` 끝에 별칭 `Map` 조회
  - 2주차 정답 `expectedSig`로 테스트를 먼저 만들어 확인

## 3. `updateFrom`이 바꾸는 칸이 원본보다 적음

`jobfinder-app/…/posting/PostingEntity.java`

- 지금: `title`, `deadline`만 바꿈
- 원본(`upsert_seen`): `sig`, `company`, `title`, `url`, `location`, `deadline`을 새 값으로. `status`·`note` 같은 사용자 칸은 그대로
- 방향: 위 칸을 모두 갱신. 제목이 바뀌면 `sig`도 다시 계산
- `note`는 사용자가 적는 메모라 수집 값으로 덮지 않음(코드 주석의 질문)

## 4. 조회 API 정리

`jobfinder-app/…/posting/PostingController.java`, `PostingDTO.java`

- 지금
  - `@RequestParam page`·`size`와 `Pageable`을 함께 받음. 두 값은 `Pageable`이 이미 읽으므로 쓰이지 않음
  - 응답 필드 `company_name`(snake_case)
  - `GET /list`가 남아 있음
- 방향: `Pageable`만 받음, `companyName`, `/list`와 `getAllPostingTitle()` 삭제

## 5. 테스트 (완료 기준 1-1~1-5)

- 1-1 `saveAll` 두 번 저장, 1-3 `@WebMvcTest`, `contextLoads`가 DB 없이 실패하지 않게
- 시나리오: 같은 목록 두 번 저장 → 행 수 그대로, 제목 바뀐 공고 → 수정, 사용자 칸(`status`) 보존, 페이지 크기·순서

## 선택

- `firstSeen = LocalDate.now()`는 서버 시간대를 따름. 맥 컨테이너가 UTC면 밤 9시 이후 날짜가 하루 어긋남 → `LocalDate.now(ZoneId.of("Asia/Seoul"))` 또는 `Clock` 주입
- `Page`를 그대로 JSON으로 돌려주면 Spring Data가 경고를 남김 → 응답 DTO로 감싸거나 `@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)`
- `saveAll`에서 이미 있는 엔티티는 `save()` 없이도 반영됨(변경 감지). 지워도 됨
