# 쇼핑몰 기획전 만들기

SSFshop 기획전 탭을 참고해 쇼핑몰 **기획전** 기능(관리자 등록·수정·삭제, 사용자 목록·상세 조회)을 구현하는 2인 팀 프로젝트입니다.

> ⚠️ **비상업적 교육용 프로젝트입니다.**
> - 학습 목적으로만 만들었으며 상업적으로 이용하지 않습니다.
> - SSFshop(삼성물산 패션부문) 기획전의 UI·구성을 참고했으며, SSFshop과 어떤 제휴·후원 관계도 없습니다.
> - 상품 이미지 등 원저작물은 이 저장소에 포함하지 않습니다. 권리자의 요청이 있으면 관련 내용을 즉시 삭제합니다.

## 기술 스택
| 구분 | 내용 |
|---|---|
| Backend | Java 17, Spring Boot 4.0.x, Maven, MyBatis |
| Frontend | Thymeleaf, JavaScript |
| DB | MySQL |
| 설정 | YAML (`application.yml`, 개인 설정은 `application-local.yml`) |

## 실행 방법
1. MySQL에서 `CREATE DATABASE ssf_exhibition;`
2. `src/main/resources/application-local.yml.example`을 복사해서 이름을 `application-local.yml`로 바꾸고 본인 DB 비밀번호 입력 (이 파일은 커밋되지 않음)
3. 시드 이미지(팀 드라이브 공유본)를 `src/main/resources/static/images/seed/`에 넣기
4. `ExhibitionApplication` 실행 (Eclipse: Run As › Spring Boot App, 또는 `./mvnw spring-boot:run`) → http://localhost:8080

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

자세한 브랜치·커밋·PR 규칙은 [docs/convention.md](docs/convention.md)를 참고하세요.

## 문서
- [docs/convention.md](docs/convention.md) — 브랜치·커밋·PR 규칙
- [docs/api.md](docs/api.md) — FE·BE 사이 API 약속 (URL, 요청·응답 JSON)
