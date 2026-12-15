# 협업 컨벤션

## 1. 브랜치 흐름
```
main ← develop ← practice ← 기능 브랜치(feat/#3-exhibition-structure ...)
```
- `main`, `develop`, `practice`에는 **직접 커밋·push 금지**. 모든 변경은 PR로만 들어간다.
- 기능 브랜치는 항상 **최신 `practice`에서 분기**한다.
  ```bash
  git switch practice
  git pull
  git switch -c feat/#3-exhibition-structure
  ```
- PR 방향은 아래만 허용 (다른 방향의 PR은 GitHub Actions `branch-flow` 검사가 실패시킴)

| PR | 승인 | 비고 |
|---|---|---|
| 기능 브랜치 → `practice` | 0명 (자유) | 작성자가 바로 병합 가능 |
| `practice` → `develop` | 1명 이상 | 기능 묶음 완성 시 |
| `develop` → `main` | 1명 이상 | 배포·최종 완료 시 |

## 2. 브랜치 이름
`타입/#이슈번호-소문자-케밥-설명`

| 타입 | 언제 | 예시 |
|---|---|---|
| feat | 새 기능 | `feat/#12-exhibition-list-api` |
| fix | 버그 수정 | `fix/#15-image-path-404` |
| refactor | 동작 그대로, 코드 개선 | `refactor/#20-exhibition-service` |
| chore | 세팅·의존성·설정·gitignore | `chore/#2-init-project` |
| docs | 문서만 수정 | `docs/#5-api-spec` |
| style | 포맷·CSS만 | `style/#30-detail-page-css` |

## 3. 커밋 메시지
```
타입: 무엇을 했는지 (#이슈번호)

예) feat: 기획전 목록 조회 API 구현 (#12)
```

## 4. 작업 순서
1. 이슈 생성 (라벨 + Projects 보드 연결)
2. `practice`에서 기능 브랜치 생성
3. 작업 → 커밋 → push
4. `practice`로 PR (본문에 `close #이슈번호`)
5. 기능 묶음이 끝나면 `practice → develop` PR, 상대가 리뷰·승인 후 병합

## 5. 금지 사항
- `application-local.yml`(DB 비밀번호) 커밋 금지 → 새로 만들 땐 `.example` 파일만 수정
- SSF 상품 이미지(`static/images/seed/`) 커밋 금지 → 드라이브로 공유

## 6. 개선 항목
- 알려진 오타 : 기존 SQL의 `PRODUCTGROUPINFO` 테이블의 전시기간 컬럼이 `PRDGRPRRIOD`로 되어있음 -> ✅`PRDGRPERIOD`
- main까지 구조가 병합되어있기때문에 PRRIOD로 그대로 진행
