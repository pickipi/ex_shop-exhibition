# 쇼핑몰 기획전 만들기

SSFshop 기획전 탭을 참고해 쇼핑몰 **기획전** 기능(관리자 등록·수정·삭제, 사용자 목록·상세 조회)을 구현하는 프로젝트

> ⚠️ **비상업적 교육용 프로젝트**
> - 학습 목적으로만 만들었으며 상업적으로 이용하지 않음
> - 상품 이미지 등 저장소에 포함하지 않음

## 기술 스택
| 구분 | 내용 |
|---|---|
| Backend | Java 17, Spring Boot 4.0.x, Maven, MyBatis |
| Frontend | Thymeleaf, JavaScript |
| DB | Oracle (XE 21c) |
| 설정 | YAML (`application.yml`, 개인 DB 설정은 `application-local.yml`) |

## 실행 방법
1. Oracle(XEPDB1)에 프로젝트용 계정을 만들고, SQL Developer에서 그 계정으로 `src/main/resources/sql/schema.sql` 실행 (F5)
2. `src/main/resources/application-local.yml.example`을 복사해서 이름을 `application-local.yml`로 바꾸고 DB 비밀번호 입력 (GitHub에 올라가지 않음)
3. 상품 이미지는 `src/main/resources/static/images/seed/`에 넣기 (GitHub에 올라가지 않음)
4. `ExhibitionApplication` 실행 (Eclipse: Run As › Spring Boot App 등) → http://localhost:8080

## 브랜치
```
main ← develop ← practice ← feat/#이슈번호-설명, fix/..., refactor/...
```
| 브랜치 | 설명 | 규칙 |
|---|---|---|
| `main` | 서비스 구현 완료 후 병합할 최종 브랜치 | 직접 커밋 금지, `develop`에서 오는 PR만, 승인 1명 이상 |
| `develop` | 기능 완성 등으로 병합할 개발 브랜치 | 직접 커밋 금지, `practice`에서 오는 PR만, 승인 1명 이상 |
| `practice` | 기능 추가·수정 등을 develop 병합 전에 모으는 브랜치 | 직접 커밋 금지, PR은 자유(승인 없이 병합 가능) |
| 하위 브랜치 | `practice`에서 분기해서 작업 | 예) `feat/#1-controller-logic`, `refactor/#1-update`, `fix/#1-repository-bug` |

자세한 브랜치·커밋·PR 규칙은 [docs/convention.md](docs/convention.md)를 참고

## 문서
- [docs/convention.md](docs/convention.md) — 브랜치·커밋·PR 규칙
- [docs/api.md](docs/api.md) — FE·BE 사이 API 약속 (URL, 요청·응답 JSON)

### 개인 환경에서 준비할 파일 (GitHub에 올라가지 않음)
경로는 프로젝트 최상위 폴더(`pom.xml`이 있는 위치) 기준

| 경로 | 용도 | 준비 방법 |
|---|---|---|
| `src/main/resources/application-local.yml` | DB 접속 정보 | `.example` 파일을 복사해 비밀번호 입력 |
| `src/main/resources/static/images/seed/` | 테스트 데이터용 이미지 | 폴더를 만들고 이미지 넣기. DB 값: `/images/seed/파일명` |
| `uploads/` | 관리자 화면에서 올린 이미지 | 첫 업로드 때 자동 생성. DB 값: `/uploads/UUID.확장자` |

- DB와 `uploads/`는 PC마다 따로이므로, PC를 옮길 때는 둘 다 옮겨야 이미지가 보임 (팀원 간 구글 드라이브 공유)
