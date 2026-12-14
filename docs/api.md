# API 명세 (FE ↔ BE 약속)

> 기능을 만들기 **전에** 여기 먼저 적고 합의한다. FE는 API 완성 전엔 아래 예시 JSON으로 화면을 먼저 만든다.

## 공통
- 화면 URL: 사용자 `/exhibitions`, `/exhibitions/{id}` / 관리자 `/admin/exhibitions`, `/admin/exhibitions/new`
- API URL: 사용자 `/api/...`, 관리자 `/api/admin/...`
- 응답 형식 (합의 필요)
  ```json
  { "success": true, "data": {}, "message": null }
  ```

## 사용자
| 기능 | 메서드 | URL | 상태 |
|---|---|---|---|
| 기획전 목록 | GET | `/api/exhibitions` | 미정 |
| 기획전 상세 (+상품 목록) | GET | `/api/exhibitions/{id}` | 미정 |

## 관리자
| 기능 | 메서드 | URL | 상태 |
|---|---|---|---|
| 기획전 목록 | GET | `/api/admin/exhibitions` | 미정 |
| 기획전 등록 | POST | `/api/admin/exhibitions` | 미정 |
| 기획전 수정 | PUT | `/api/admin/exhibitions/{id}` | 미정 |
| 기획전 삭제 | DELETE | `/api/admin/exhibitions/{id}` | 미정 |
| 기획전-상품 연결 | POST | `/api/admin/exhibitions/{id}/products` | 미정 |

<!-- 각 API 상세(요청 파라미터, 요청/응답 JSON 예시)는 아래에 하나씩 추가 -->
