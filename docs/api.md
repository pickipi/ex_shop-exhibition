# 화면·요청 명세 (FE ↔ BE 약속)

> 화면은 서버에서 Thymeleaf로 그린다. 단, 사용자 기획전 목록 데이터는 JSON API로 조회한다.
> 기능을 만들기 **전에** 여기 먼저 적고 합의한다. 바뀌면 PR에 같이 반영한다.

## 공통 규칙
- 전시여부(`*View`)는 `Y`/`N`. 체크박스 해제 시 값이 안 넘어오므로 서버에서 `N`으로 저장
- 등록·삭제(POST) 처리 후에는 redirect(PRG). 결과 문구는 flash 속성 `msg`
- HTML 폼은 GET/POST만 사용 (삭제도 POST + 별도 URL)
- 브랜드·테마·패턴타입 select 값은 Controller에 직접 작성 (CODE/COMCODE 미사용)

## 관리자
| 기능 | 메서드 | URL | 결과 | 상태 |
|---|---|---|---|---|
| 테스트 상품 등록 화면 | GET | `/admin/insert-product` | `exhibition/insert-product` | 완료 |
| 테스트 상품 등록 | POST | `/admin/insert-product` | redirect `/admin/product-list` | 완료 |
| 전체 상품 목록 | GET | `/admin/product-list` | `exhibition/product-list` | 완료 |
| 기획전 등록 화면 | GET | `/admin/insert-productgroup` | `exhibition/insert-productgroup` | 완료 |
| 기획전 등록 | POST | `/admin/insert-productgroup` | redirect `/admin/insert-pattern?prdgrIdx={새 번호}` | 완료 |
| 패턴 등록 화면 | GET | `/admin/insert-pattern?prdgrIdx=` | `exhibition/insert-pattern` | 완료 |
| 패턴 추가 | POST | `/admin/insert-pattern` | redirect `/admin/insert-pattern?prdgrIdx=` | 완료 |
| 패턴 삭제 | POST | `/admin/delete-pattern` | redirect `/admin/insert-pattern?prdgrIdx=` | 완료 |
| 패턴 상세 추가 | POST | `/admin/insert-ptDetail` | redirect `/admin/insert-pattern?prdgrIdx=&prdptIdx=` | 완료 |
| 패턴 상세 삭제 | POST | `/admin/delete-ptDetail` | redirect `/admin/insert-pattern?prdgrIdx=&prdptIdx=` | 완료 |
| 기획전 상품 등록 화면 | GET | `/admin/insert-group-product?prdgrIdx=` | `exhibition/insert-group-product` | 완료 |
| 기획전 상품 담기 | POST | `/admin/insert-group-product` | redirect `/admin/insert-group-product?prdgrIdx=` | 완료 |
| 기획전 상품 전시여부 저장 | POST | `/admin/update-group-product` | redirect `/admin/insert-group-product?prdgrIdx=` | 완료 |
| 기획전 상품 빼기 | POST | `/admin/delete-group-product` | redirect `/admin/insert-group-product?prdgrIdx=` | 완료 |

## 사용자
| 기능 | 메서드 | URL | 결과 | 상태 |
|---|---|---|---|---|
| 기획전 목록 화면 | GET | `/exhibitions` | `exhibition-list` | 완료 |
| 기획전 목록 데이터 | GET | `/api/exhibitions?brand=&theme=&page=` | JSON | 완료 |
| 기획전 상세 화면 | GET | `/exhibitions/detail?prdgrIdx=` | `exhibition-detail` | 완료 |
| 기획전 상세 상품 데이터 | GET | `/api/exhibitions/detail/products?prdgrIdx=&category=&page=` | JSON | 완료 |

## 상세

### 테스트 상품 등록 `POST /admin/insert-product`
| input name | 값 | 검증 |
|---|---|---|
| prdView | `Y` (해제 시 `N`) | |
| prdBr | 브랜드 영문 코드 (예: `BEANPOLE`) | |
| prdCtgr | 카테고리 | |
| prdName | 상품명 | 필수 |
| prdPrc | 가격 (숫자) | 필수, 숫자만 |

- 상품 목록 화면 model: `products` (List&lt;ProductInfoVo&gt;), `msg`

### 기획전 상품 등록 화면 `GET /admin/insert-group-product`
| 파라미터 | 필수 | 설명 |
|---|---|---|
| prdgrIdx | X | 있으면 그 기획전 선택 + 좌우 상품 리스트 표시 |

| model | 타입 | 설명 |
|---|---|---|
| groups | List&lt;ProductGroupInfoVo&gt; | 기획전 select |
| selectedGroup | ProductGroupInfoVo | prdgrIdx 있을 때만 |
| products | List&lt;ProductInfoVo&gt; | 왼쪽: 같은 브랜드 중 아직 안 담은 상품 |
| groupProducts | List&lt;ProductGroupProductVo&gt; | 오른쪽: 담긴 상품 (salePrc = 할인가) |
| msg | String | flash |

### 기획전 상품 담기 `POST /admin/insert-group-product`
| input name | 값 | 설명 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 필수 |
| prdIdxList | 상품 번호 (체크박스, 여러 개) | 체크 안 하면 "담을 상품을 선택하세요." 전시여부는 `Y`로 저장 |

### 기획전 상품 전시여부 저장 `POST /admin/update-group-product`
| input name | 값 | 설명 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 필수 |
| viewIdxList | 전시상품 번호 (체크박스, 여러 개) | 체크한 상품은 `Y`, 나머지는 `N` |

### 기획전 상품 빼기 `POST /admin/delete-group-product`
| input name | 값 | 설명 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 필수 |
| prdgrPrdIdxList | 전시상품 번호 (체크박스, 여러 개) | 체크 안 하면 "삭제할 상품을 선택하세요." |

### 기획전 등록 `GET/POST /admin/insert-productgroup`
- GET model: `productGroupInfoVo`(prdgrView=`Y` 기본), `brands`(List&lt;String&gt;), `themes`(List&lt;String&gt;)

| input name | 값 | 검증 |
|---|---|---|
| prdgrName | 기획전명 | 필수 |
| prdgrBr | `common/ProductOptions 참고` | |
| prdgrTm | `NEW ARRIVAL` / `26FW NEW` / `OUTLET` / `BLACKFRIDAY` / `SUPER WEEK` | |
| imgFile | 대표 이미지 파일 | 선택, jpg·jpeg·png·gif·webp, 10MB 이하 |
| prdgrPrriod | `yyyy-MM-dd~yyyy-MM-dd (prdgrStart~prdgrEnd)` | |
| prdgrSale | 할인율 | 필수, 0~100 |
| prdgrView | `Y` (해제 시 `N`) | |

### 패턴 등록 화면 `GET /admin/insert-pattern`
| 파라미터 | 필수 | 설명 |
|---|---|---|
| prdgrIdx | X | 있으면 그 기획전 선택 + 패턴 리스트 표시 |

| model | 타입 | 설명 |
|---|---|---|
| groups | List&lt;ProductGroupInfoVo&gt; | 기획전 select (최근 등록순) |
| productPatternInfoVo | ProductPatternInfoVo | 추가 폼 기본값 (prdptView=`Y`) |
| patternTypes | Map&lt;String,String&gt; | `img1`=2단 이미지, `img2`=4단 이미지, `text`=텍스트, `movie`=동영상 |
| selectedGroup | ProductGroupInfoVo | prdgrIdx 있을 때만 |
| patterns | List&lt;ProductPatternInfoVo&gt; | prdgrIdx 있을 때만, 패턴순서(숫자) 오름차순 |
| msg | String | flash |

### 패턴 추가 `POST /admin/insert-pattern`
| input name | 값 | 검증 |
|---|---|---|
| prdgrIdx | 기획전 번호 | 필수 |
| prdptType | `img1` / `img2` / `text` / `movie` | 필수, 4개 값만 |
| prdptSort | 패턴순서 | 필수, 1 이상의 정수 |
| prdptView | `Y` (해제 시 `N`) | |

### 패턴 삭제 `POST /admin/delete-pattern`
| input name | 값 | 설명 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 삭제 후 돌아갈 기획전 |
| prdptIdxList | 패턴 번호 (체크박스, 여러 개) | 체크 안 하면 "삭제할 패턴을 선택하세요." |

### 패턴 상세 추가 `POST /admin/insert-ptDetail`
| input name | 값 | 검증 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 필수 |
| prdptIdx | 패턴 번호 (hidden) | 필수 |
| ptDetailType | `img` / `text` / `movie` | 필수, 3개 값만 |
| ptDetailDesc | 상세 텍스트 | |
| ptDetailMv | 동영상 URL | |
| ptDetailView | `Y` (해제 시 `N`) | |

- `imgFile`: 상세 이미지 파일. `ptDetailType`이 `img`면 필수, jpg·jpeg·png·gif·webp, 10MB 이하
- 검증 실패 시 첫 번째 오류 문구를 flash `msg`로 전달

### 패턴 상세 삭제 `POST /admin/delete-ptDetail`
| input name | 값 | 설명 |
|---|---|---|
| prdgrIdx | 기획전 번호 (hidden) | 삭제 후 돌아갈 기획전 |
| prdptIdx | 패턴 번호 (hidden) | 삭제 후 돌아갈 패턴 |
| ptDetailIdxList | 패턴 상세 번호 (체크박스, 여러 개) | 체크 안 하면 "삭제할 상세패턴을 선택하세요." |

---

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
