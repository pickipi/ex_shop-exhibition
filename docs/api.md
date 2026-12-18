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

### 기획전 목록 조회 API

**GET** `/api/exhibitions`

#### 요청 파라미터

| 이름 | 타입 | 필수 | 기본값 | 설명 |
|---|---|---|---|---|
| brand | String | X | 없음 | 브랜드 필터 |
| theme | String | X | 없음 | 테마 필터 |
| page | Integer | X | 1 | 페이지 번호 (1 이상) |

**요청 예시**
```http
GET /api/exhibitions?brand=&theme=&page=1
```

#### 정상 응답 (200 OK)

```json
{
  "items": [
    {
      "id": 1,
      "name": "기획전 예시",
      "image": "/images/example.jpg",
      "brand": "브랜드A",
      "theme": "시즌"
    }
  ],
  "totalCount": 1,
  "totalPages": 1,
  "currentPage": 1,
  "size": 5
}
```

#### 응답 필드

| 필드 | 타입 | 설명 |
|---|---|---|
| items | Array | 기획전 목록 |
| totalCount | Integer | 필터 조건에 해당하는 전체 기획전 수 |
| totalPages | Integer | 전체 페이지 수 |
| currentPage | Integer | 현재 페이지 |
| size | Integer | 페이지당 조회 개수 |

#### 조회 조건

- 전시 여부가 `Y`인 기획전만 조회
- 현재 날짜가 전시 기간에 포함된 기획전만 조회
- 브랜드·테마 조건이 있으면 필터링
- 기획전 ID 내림차순 정렬
- OFFSET / FETCH NEXT 방식으로 페이지네이션 처리
- 조회 결과가 없으면 `items: []` 반환
