# 1주차 회고: 방향을 바로잡은 것 (공개 저장소)

1주차(수집·저장·조회) 작업 중 이 저장소의 구조와 구현 방향이 어긋났던 곳과 고친 방향을 적는다.
완료 여부는 `완료` · `부분 완료` · `미완료` 중 하나로 적고, 고칠 때마다 갱신한다.

- 처음 작성: 2026-12-28 15:20 / 마지막 확인: 2026-12-28 20:24(`week-1` 브랜치의 작업 중인 파일 기준)
- 파일 칸의 `…`는 `src/main/java/com/hwan8530/jobfinder`를 줄인 것
- 이 저장소 파일만 다룸. 수집기 쪽 문제는 수집기 저장소에 따로 기록함

## 요약

| 구분 | 완료 | 부분 완료 | 미완료 |
| --- | --- | --- | --- |
| 구조·빌드 | 5 | 0 | 1 |
| DB·엔티티·API | 5 | 2 | 0 |
| 이름 규칙 | 2 | 0 | 0 |
| 합계 | 12 | 2 | 1 |

## 구조·빌드

| 파일 | 문제점 | 이유 | 개선 방향 | 완료 여부 |
| --- | --- | --- | --- | --- |
| `.github/workflows/deploy.yml`(삭제), `.github/workflows/ci.yml` | self-hosted 러너로 배포하는 워크플로가 있었음 | 공개 저장소는 누구나 PR을 올릴 수 있어, 그 코드가 배포용 기기에서 실행될 수 있음. 테스트도 `-x test`로 건너뜀 | `deploy.yml`을 지우고 GitHub 러너에서 빌드·테스트만 하는 `ci.yml`을 둠 | 완료 |
| `jobfinder-core/…/core/common/http.java`(삭제) | HTTP 클라이언트를 core에 static 클래스로 둠 | core는 공고 모델과 판단 규칙만 두는 순수 Java 모듈. static 호출은 테스트에서 가짜 서버로 바꿀 수 없음 | core에서 지움. 이후 상황은 다음 행 | 완료 |
| `jobfinder-app/…/common/Http.java`(삭제) | core에서 옮긴 `Http` 컴포넌트가 `java.net.http.HttpClient` 빈을 주입받았음 | ① `HttpClient` 빈을 만드는 곳이 없어 앱이 뜨지 않음 ② `MockRestServiceServer`는 `RestClient`에만 붙어 가짜 서버 테스트(완료 기준 1-2·1-4)를 만들 수 없음 ③ 200이 아니면 `RuntimeException`을 던져 상태 코드별로 처리할 수 없음 | 지움. HTTP가 필요한 수집기가 Boot가 만든 `RestClient.Builder`를 주입받음 | 완료 |
| `jobfinder-app/build.gradle` | `jar { enabled = false }`가 있었음 | 다른 빌드가 app을 라이브러리로 가져갈 수 없음 | 설정을 지워 일반 jar도 만들게 함 | 완료 |
| `jobfinder-app/…/common/JacksonConfig.java`(삭제) | 모르는 필드를 무시하려고 `JsonMapper` 빈을 새로 정의함 | Jackson 3는 `FAIL_ON_UNKNOWN_PROPERTIES`가 기본으로 꺼져 있어 필요 없음. 빈을 새로 정의하면 Boot가 만드는 빈을 대신하게 됨 | 지움. 바꿀 설정이 생기면 `JsonMapperBuilderCustomizer`로 덧붙임 | 완료 |
| `jobfinder-core/…/core/posting/PostingSource.java` | 인터페이스에 요청 간격 상수(`DELAY`, `HOST_DELAY`)를 넣음 | ① 사이트 호스트 이름이 공개 저장소에 들어감(완료 기준 1-6 위반) ② 요청 간격은 HTTP를 쓰는 쪽의 정책이지 "공고 목록을 돌려준다"는 약속(`PostingSource`)의 일부가 아님. 예시 수집기(`SamplePostingSource`)처럼 HTTP를 쓰지 않는 구현에는 의미가 없음 ③ 인터페이스 필드는 자동으로 `public static final`이라 모든 곳에서 보이고, `HashMap`이라 누구나 내용을 바꿀 수 있는 전역 상태가 됨 | 두 상수를 지우고 `PostingSource`에는 `name()`과 `collect()`만 남김. 간격 값은 수집기 쪽 설정 파일(`application.yml`)에 기본값과 호스트별 값으로 두고, 그 설정을 읽는 요청 간격 인터셉터를 수집기 쪽에 둠. 값이 꼭 코드에 있어야 하면 `Map.of(…)`(바꿀 수 없는 Map)로 수집기 쪽 클래스에 둠 | 미완료 |

## DB·엔티티·API

| 파일 | 문제점 | 이유 | 개선 방향 | 완료 여부 |
| --- | --- | --- | --- | --- |
| `jobfinder-app/src/main/resources/db/migration/V1__init.sql` | `analysis.result`가 `date` 타입 | 판단 결과 JSON을 담는 칸임 | `jsonb`로 바꿈 | 완료 |
| `jobfinder-app/src/main/resources/db/migration/V1__init.sql` | `postings.status_at`이 `text` 타입 | 시각을 문자열로 두면 정렬·비교를 할 수 없음 | `timestamptz`로 바꿈 | 완료 |
| `jobfinder-app/build.gradle` | Security 의존성이 남아 있음 | 설정 없이 두면 모든 API가 로그인을 요구해 조회 API 테스트가 401로 실패함 | Security와 관련 테스트 의존성을 뺌 | 완료 |
| `jobfinder-app/src/main/resources/db/migration/V1__init.sql`, `jobfinder-app/…/posting/PostingEntity.java` | `sig`가 `not null`인데 아직 계산하지 않았음 | 1주차에는 `sig`를 만들지 않아 저장하는 순간 실패함 | V1과 엔티티에서 `not null` 제약을 뺌. 2주차에 `sig` 계산을 넣을 때 V2 마이그레이션으로 기존 행을 채운 뒤 다시 검. V1을 고쳤으므로 로컬 DB 볼륨을 지우고 다시 띄움(`podman compose down -v`) | 완료 |
| `jobfinder-app/…/posting/PostingRepository.java` | core의 record `Posting`을 엔티티로 썼음(`JpaRepository<Posting, Long>`) | record는 JPA 엔티티가 될 수 없어 앱을 띄울 때 "관리되는 타입이 아님" 오류가 남 | `JpaRepository<PostingEntity, Long>`로 바꾸고 `findByPostingKey()`를 추가함. 쓰지 않는 `import …core.posting.Posting`은 지움 | 완료 |
| `jobfinder-app/…/posting/PostingEntity.java` | 엔티티가 테이블과 맞지 않음 | 처음에는 ① `@Id` 생성 전략 없음 ② `deadLine` 필드가 `dead_line` 열을 찾음 ③ `statusAt`이 `String` ④ 값을 넣고 꺼낼 방법이 없음. ①·②는 고침(`@GeneratedValue(strategy = IDENTITY)`, `@Column(name = "deadline")`). 남은 것: ③ `statusAt`을 `LocalDate`로 바꿨는데 열은 `timestamptz`(날짜+시각+시간대)라 시각이 버려짐 ④ 생성자·변환 메서드가 아직 없음 ⑤ `status`가 `@Column(nullable = false)`인데 필드 기본값이 없음. DB의 `default '미작성'`은 INSERT에 열이 빠졌을 때만 쓰이는데, Hibernate는 모든 열을 넣으므로 `status = null`로 INSERT해 실패함 | ③ `OffsetDateTime`(또는 `Instant`) ④ JPA용 `protected` 기본 생성자 + `static PostingEntity from(Posting p)` + 다시 수집했을 때 바뀐 값만 고치는 `void updateFrom(Posting p)`. setter를 전부 열지 않음 ⑤ 필드에 `private String status = "미작성";`처럼 기본값을 두거나 `from()` 안에서 넣음. 필드 이름 `deadLine`은 `deadline`으로 바꾸면 `@Column(name = …)`도 필요 없음 | 부분 완료 |
| `jobfinder-app/…/posting/PostingService.java`, `PostingController.java`, `PostingDTO.java` | 저장·조회 코드가 완료 기준과 다름 | 전체 목록 조회(`GET /list`)는 동작함. 남은 것: ① 저장 메서드가 없음(완료 기준 1-1) ② 목록 전체를 한 번에 돌려줘 페이지 단위 응답이 아님(완료 기준 1-3). 공고가 수천 건이 되면 응답이 커짐 ③ 응답 DTO에 snake_case 필드(`company_name`) | ① `saveAll(List<Posting>)`: `findByPostingKey`로 찾아 있으면 `updateFrom`, 없으면 `PostingEntity.from`으로 새로 저장. 메서드에 `@Transactional`을 붙이면 `updateFrom`으로 바꾼 값은 `save()` 없이도 끝날 때 반영됨(변경 감지) ② `GET /postings?page=0&size=20`에서 `Pageable`을 받아 `repository.findAll(pageable).map(PostingTitle::from)`으로 `Page<PostingTitle>`를 돌려줌. 지금의 `for`문과 `ArrayList`도 이 한 줄로 바뀜 ③ `companyName` | 부분 완료 |

## 이름 규칙

| 파일 | 문제점 | 이유 | 개선 방향 | 완료 여부 |
| --- | --- | --- | --- | --- |
| `jobfinder-core/…/core/common/http.java`(삭제) | 클래스 이름이 소문자(`http`)였음 | Java 관례는 클래스 이름을 대문자로 시작함 | 클래스를 지워 해결됨 | 완료 |
| `jobfinder-core/…/core/posting/Deadline.java`, `Experience.java` | 도메인 record에 snake_case 필드가 있었음(`always_open`, `min_exp`·`max_exp`) | Java 관례는 camelCase. record는 필드 이름이 곧 접근자 이름이라 `deadline.always_open()`처럼 쓰게 됨 | `alwaysOpen`, `min`·`max`로 바꿈. `Deadline`의 `getDeadLine()`은 record 접근자 `deadline()`과 이름이 비슷해 헷갈리므로, `Optional`이 필요하면 `deadlineIfAny()`처럼 하는 일이 드러나는 이름으로 | 완료 |

## 배운 점

- core에 무엇을 둘지는 "Spring이 없는가"가 아니라 "사이트와 무관하게 쓰이는 규칙과 모델인가"로 정한다.
- 도메인 모델(record)과 저장 모델(JPA 엔티티)은 나눈다. 엔티티는 값이 바뀌는 칸만 메서드로 고치게 한다.
- 라이브러리 기본값은 버전마다 바뀐다(Jackson 2 → 3). 설정을 넣기 전에 지금 기본값을 확인한다.
- 테스트할 수 있는 구조인지(가짜 서버를 끼울 수 있는지)를 클래스를 만들 때부터 따진다.
