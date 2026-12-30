# 1주차 완료한 것 (공개 저장소)

1주차(수집·저장·조회)에서 방향이 어긋났다가 바로잡은 것을 적는다. 남은 일은 `week-1.md`에 있고, 그 문서가 비면 이 문서가 1주차 회고가 된다.

- 파일 칸의 `…`는 `src/main/java/com/hwan8530/jobfinder`를 줄인 것
- 확인일은 Claude 검사에서 고쳐진 것을 확인한 날

## 구조·빌드

| 파일 | 문제였던 것 | 이유 | 고친 방법 | 확인일 |
| --- | --- | --- | --- | --- |
| `.github/workflows/deploy.yml`(삭제), `ci.yml` | self-hosted 러너로 배포하는 워크플로가 있었고 테스트를 건너뜀 | 공개 저장소는 누구나 PR을 올릴 수 있어 그 코드가 배포용 기기에서 실행될 수 있음 | `deploy.yml`을 지우고 GitHub 러너에서 빌드·테스트만 하는 `ci.yml`을 둠 | 12/28 |
| `jobfinder-core/…/core/common/http.java`(삭제) | HTTP 클라이언트를 core에 static 클래스로 둠 | core는 공고 모델과 판단 규칙만 두는 순수 Java 모듈. static 호출은 테스트에서 가짜 서버로 바꿀 수 없음 | 지움 | 12/28 |
| `jobfinder-app/…/common/Http.java`(삭제) | `java.net.http.HttpClient` 빈을 주입받는 `Http` 컴포넌트 | 빈을 만드는 곳이 없어 앱이 뜨지 않고, `MockRestServiceServer`를 붙일 수 없으며, 200이 아니면 무조건 예외 | 지우고 수집기가 Boot의 `RestClient.Builder`를 주입받게 함 | 12/28 |
| `jobfinder-app/build.gradle` | `jar { enabled = false }` | 다른 빌드가 app을 라이브러리로 가져갈 수 없음 | 설정을 지움 | 12/28 |
| `jobfinder-app/…/common/JacksonConfig.java`(삭제) | 모르는 필드를 무시하려고 `JsonMapper` 빈을 새로 정의함 | Jackson 3는 `FAIL_ON_UNKNOWN_PROPERTIES`가 기본으로 꺼져 있음. 빈을 새로 정의하면 Boot의 빈을 대신함 | 지움. 바꿀 설정이 생기면 `JsonMapperBuilderCustomizer` | 12/28 |
| `jobfinder-core/…/core/posting/PostingSource.java` | 인터페이스에 요청 간격 상수(`DELAY`, `HOST_DELAY`)를 넣음 | 사이트 호스트가 공개 저장소에 들어감(완료 기준 1-6). 간격은 HTTP를 쓰는 쪽의 정책이고, 인터페이스 필드는 전역 상태가 됨 | `name()`과 `collect()`만 남김. 커밋 기록에도 사이트 주소 없음 | 12/29 |
| `jobfinder-app/build.gradle` | Security 의존성이 남아 있었음 | 설정 없이 두면 모든 API가 로그인을 요구해 조회 테스트가 401 | 뺌 | 12/28 |
| `jobfinder-app/…/JobfinderApplication.java` | 앱 클래스에 `@ConfigurationProperties`를 붙임 (지적 2회) | 다른 설정 클래스를 등록하지 않아 수집기 설정 빈이 없었음 | `@ConfigurationPropertiesScan` | 12/29 |
| `settings.gradle`, `build.gradle`, `jobfinder-app/build.gradle`, `jobfinder-core/build.gradle` | Gradle 스크립트가 Groovy였고 수집기 저장소는 Kotlin(`.kts`) | 두 저장소의 문법이 달라 설정을 옮기거나 비교하기 어려움 | 네 파일을 `.kts`로 바꿈(Claude가 변환, 사용자 요청). 내용은 그대로. `subprojects` 안에서는 `configure<JavaPluginExtension>`으로 씀. 빌드는 사용자 PC에서 확인 필요 | 12/29 |
| `jobfinder-app/…/posting/PostingEntity.java` | `statusAt`이 `LocalDate`, 생성·변경 방법 없음, `status` 기본값 없음 | 시각이 잘리고, 값을 넣을 수 없고, null INSERT로 실패 | `OffsetDateTime`, `@NoArgsConstructor(PROTECTED)`, `static from(Posting)`(sig 계산, `status = "미작성"`), `updateFrom(Posting)` | 12/30 |
| `jobfinder-app/…/posting/PostingService.java` | 저장 메서드가 없었음(1-1) | — | `saveAll`: `findByPostingKey`로 있으면 `updateFrom`, 없으면 `from`. 클래스는 `readOnly`, 메서드만 `@Transactional` | 12/30 |
| `jobfinder-app/…/posting/PostingController.java`, `PostingService.java` | 전체 목록만 있었음(1-3) | 공고가 늘면 응답이 커짐 | `GET /postings` + `Pageable` → `findAll(pageable).map(PostingTitle::from)` | 12/30 |
| `jobfinder-core/…/core/common/util/` | 날짜·HTML 정리가 수집기 저장소에 있었음 | 사이트와 무관한 처리라 다른 수집기도 씀 | `DateUtils`·`HtmlUtils`를 core로, jsoup 의존도 core로 | 12/30 |
| `jobfinder-app/src/main/resources/application.yaml` | `import:` 아래에 `optional: classpath:…`로 써서 수집기 설정이 안 읽힘 (지적 5회) | YAML에서 `optional`이 키가 되어 `spring.config.import` 값이 아니게 됨 | `import: "optional:classpath:collectors.yaml"` | 12/30 |
| `jobfinder-core/…/core/common/util/StringUtils.java` 등 | `makeSig`가 원본과 다른 값(`replaceFirst`, `"\b"`, 플래그 없음, 별칭 없음) (지적 6회) | Python `re.sub`는 모두 바꾸고, 자바 문자열 `\b`는 백스페이스 | `replaceAll`, `\\bsw\\b`, `SIG_NOISE`에 `FLAGS`. 별칭을 쓰는 함수는 `CompanyNormalizer`(별칭 보관)로, sig 계산은 `SigMaker`로 나눔(순환 의존 없이 `SigMaker` → `CompanyNormalizer` 한 방향). 빈은 app의 `JobfinderConfiguration`, 별칭 값은 비공개 `collectors.yaml`. `우아한형제들`·`abc`·별칭 사례가 원본과 같아짐(실행해 확인) | 12/30 |
| `jobfinder-app/…/posting/PostingEntity.java`, `PostingService.java` | 엔티티가 sig를 직접 계산함 | 별칭이 설정값이 되면 엔티티가 설정을 알아야 함 | Service가 `SigMaker`로 계산해 `from(p, sig)`로 넘김 | 12/30 |
| `jobfinder-app/…/posting/PostingDTO.java`, `PostingController.java` | 응답 필드 `company_name`, `GET /list`가 남아 있었음 | snake_case, 쓰지 않는 API | `companyName`, `/list` 삭제 | 12/30 |

## DB·엔티티·API

| 파일 | 문제였던 것 | 이유 | 고친 방법 | 확인일 |
| --- | --- | --- | --- | --- |
| `jobfinder-app/src/main/resources/db/migration/V1__init.sql` | `analysis.result`가 `date` | 판단 결과 JSON을 담는 칸 | `jsonb` | 12/28 |
| `V1__init.sql` | `postings.status_at`이 `text` | 문자열로는 정렬·비교를 할 수 없음 | `timestamptz` | 12/28 |
| `V1__init.sql`, `jobfinder-app/…/posting/PostingEntity.java` | `sig`가 `not null`인데 1주차에는 계산하지 않음 | 저장하는 순간 실패함 | `not null`을 뺌. 2주차에 V2로 채운 뒤 다시 검. V1을 고쳤으므로 로컬 DB 볼륨을 지움(`podman compose down -v`) | 12/28 |
| `jobfinder-app/…/posting/PostingRepository.java` | record `Posting`을 엔티티로 씀 | record는 JPA 엔티티가 될 수 없음 | `JpaRepository<PostingEntity, Long>`, `findByPostingKey()` | 12/28 |
| `jobfinder-app/…/posting/PostingEntity.java` | `@Id` 생성 전략이 없고 `deadLine`이 `dead_line` 열을 찾음 | 저장과 조회가 실패함 | `@GeneratedValue(strategy = IDENTITY)`, `@Column(name = "deadline")` | 12/28 |
| `jobfinder-app/…/posting/PostingController.java` 등 | 조회 API가 없었음 | — | `GET /list` 전체 목록 조회가 동작함(페이지 응답은 `week-1.md`에 남음) | 12/28 |

## 이름 규칙

| 파일 | 문제였던 것 | 이유 | 고친 방법 | 확인일 |
| --- | --- | --- | --- | --- |
| `jobfinder-core/…/core/common/http.java`(삭제) | 클래스 이름이 소문자 | Java 관례는 대문자로 시작 | 클래스를 지워 해결 | 12/28 |
| `jobfinder-core/…/core/posting/Deadline.java`, `Experience.java` | snake_case 필드(`always_open`, `min_exp`·`max_exp`) | record는 필드 이름이 곧 접근자 이름 | `alwaysOpen`, `min`·`max` | 12/28 |

## 검사 기록

| 검사 | 판정 | 메모 |
| --- | --- | --- |
| 12/28 중간 | 보완 필요 | 1-6 통과(공개 저장소에 사이트 정보 없음). 저장·페이지 조회·테스트 미구현 |
| 12/29 16:31 | 보완 필요 | `PostingSource` 상수 제거 확인. `@ConfigurationProperties` 위치 문제 새로 발견. 엔티티·저장·조회는 12/30·12/31 예정 |
| 12/29 17:16 | 보완 필요 | 이 저장소의 변경 없음. 설정 클래스 등록이 그대로 남음 |
| 12/29 21:59 | 보완 필요 | `@ConfigurationPropertiesScan`으로 설정 등록 해결(커밋 전). 엔티티·저장·조회는 12/30·12/31 예정 |
| 12/30 16:09 | 보완 필요 | 엔티티·저장·페이지 API 구현. 남은 반복: 설정 import 문법(5회), `makeSig` 원본과 다름(6회). 테스트 전 |
| 12/30 23:10 | 보완 필요 | import 문법·`makeSig`·`SigMaker` 분리 해결. 남은 반복: 정규식 플래그(7회), `updateFrom`(2회). 테스트 전 |

## 배운 점

- core에 무엇을 둘지는 "Spring이 없는가"가 아니라 "사이트와 무관하게 쓰이는 규칙과 모델인가"로 정한다.
- 도메인 모델(record)과 저장 모델(JPA 엔티티)은 나눈다. 엔티티는 값이 바뀌는 칸만 메서드로 고치게 한다.
- 라이브러리 기본값은 버전마다 바뀐다(Jackson 2 → 3). 설정을 넣기 전에 지금 기본값을 확인한다.
- 테스트할 수 있는 구조인지(가짜 서버를 끼울 수 있는지)를 클래스를 만들 때부터 따진다.
