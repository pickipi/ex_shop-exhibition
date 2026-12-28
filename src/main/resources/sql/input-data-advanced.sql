-- 테스트 데이터 넣기
-- 기존 데이터와 겹치지 않기위해 101~142번 데이터로 진행
-- UNION ALL 로 행 별 (SELECT)로 성공한 후 모두 성공해야 INSERT 성공
INSERT INTO PRODUCTINFO (PRDIDX, PRDBR, PRDCTGR, PRDNAME, PRDPRC, PRDVIEW)
SELECT 101, 'BEANPOLE', '아우터', '핸드메이드 울 블루종 - 블랙', '599000', 'Y' FROM DUAL UNION ALL
SELECT 102, 'BEANPOLE', '아우터', '논퀼팅 다운 재킷 - 블랙', '599000', 'Y' FROM DUAL UNION ALL
SELECT 103, 'BEANPOLE', '아우터', '중경량 다운 재킷 - 베이지', '459000', 'Y' FROM DUAL UNION ALL
SELECT 104, 'BEANPOLE', '아우터', '더플 코트 - 카키', '899000', 'Y' FROM DUAL UNION ALL
SELECT 105, 'BEANPOLE', '아우터', '리얼 스웨이드 패딩 블루종 - 옐로이시 브라운', '1390000', 'N' FROM DUAL UNION ALL
SELECT 106, 'BEANPOLE', '재킷/베스트', '니트 인셋 퀼팅 다운 재킷 - 애쉬', '639000', 'Y' FROM DUAL UNION ALL
SELECT 107, 'BEANPOLE', '재킷/베스트', '방모 헤링본 레귤러핏 재킷 - 그레이', '539000', 'Y' FROM DUAL UNION ALL
SELECT 108, 'BEANPOLE', '재킷/베스트', '방모 헤링본 레귤러핏 재킷 - 브라운', '539000', 'Y' FROM DUAL UNION ALL
SELECT 109, 'BEANPOLE', '재킷/베스트', '논퀼팅 다운 하이브리드 재킷 - 블랙', '599000', 'Y' FROM DUAL UNION ALL
SELECT 110, 'BEANPOLE', '재킷/베스트', '페이크 스웨이드 퀼팅 다운 재킷 - 그레이', '679000', 'Y' FROM DUAL UNION ALL
SELECT 111, 'BEANPOLE', '기타상의', '[HARLEY] 소프트 헨리넥 풀오버 - 라이트 그린', '319000', 'Y' FROM DUAL UNION ALL
SELECT 112, 'BEANPOLE', '기타상의', '페어아일 니트 - 네이비', '359000', 'Y' FROM DUAL UNION ALL
SELECT 113, 'BEANPOLE', '기타상의', '[Essential] 푸즈예티 라운드 니트 - 그레이', '279000', 'Y' FROM DUAL UNION ALL
SELECT 114, 'BEANPOLE', '기타상의', '[Essential] V넥 니트 - 브라운', '279000', 'Y' FROM DUAL UNION ALL
SELECT 115, 'BEANPOLE', '기타상의', '[Essential] 풀집업 카디건 - 그레이', '359000', 'Y' FROM DUAL UNION ALL
SELECT 116, 'BEANPOLE', '기타상의', '[Essential] 남녀공용 데님 셔츠 - 블루', '199000', 'Y' FROM DUAL UNION ALL
SELECT 117, 'BEANPOLE', '기타상의', '[Essential] 남녀공용 옥스퍼드 셔츠 - 스카이 블루', '199000', 'Y' FROM DUAL UNION ALL
SELECT 118, 'BEANPOLE', '기타상의', '[Essential] 남녀공용 코듀로이 솔리드 셔츠 - 블랙', '219000', 'Y' FROM DUAL UNION ALL
SELECT 119, 'BEANPOLE', '기타상의', '브러쉬드 미디엄 체크 셔츠 - 네이비', '219000', 'Y' FROM DUAL UNION ALL
SELECT 120, 'BEANPOLE', '기타상의', '핸드메이드 블랙워치 아우터형 셔츠 - 네이비', '499000', 'Y' FROM DUAL UNION ALL
SELECT 121, 'BEANPOLE', '기타상의', '[Essential] 남녀공용 스웨트 셔츠 - 네이비', '179000', 'Y' FROM DUAL UNION ALL
SELECT 122, 'BEANPOLE', '기타상의', '[Essential] 남녀공용 스웨트 셔츠 - 그린', '179000', 'Y' FROM DUAL UNION ALL
SELECT 123, 'BEANPOLE', '기타상의', '[온라인전용] 쿼터집 스웨트 셔츠 - 블랙', '199000', 'Y' FROM DUAL UNION ALL
SELECT 124, 'BEANPOLE', '기타상의', '[Essential] 소프트 더블 저지 칼라넥 티셔츠 - 올리브', '189000', 'Y' FROM DUAL UNION ALL
SELECT 125, 'BEANPOLE', '기타상의', '[Essential] 소프트 더블 저지 쿼터집 티셔츠 - 그레이', '209000', 'Y' FROM DUAL UNION ALL
SELECT 126, 'BEANPOLE', '팬츠', '[Essential] 와이드 데님 팬츠 - 블루', '279000', 'Y' FROM DUAL UNION ALL
SELECT 127, 'BEANPOLE', '팬츠', '[Essential] 코듀로이 스트레이트 팬츠 - 베이지', '239000', 'Y' FROM DUAL UNION ALL
SELECT 128, 'BEANPOLE', '팬츠', '[Essential] 가먼트다잉 스트레이트 치노 팬츠 - 애쉬', '239000', 'Y' FROM DUAL UNION ALL
SELECT 129, 'BEANPOLE', '팬츠', '기모 트윌 스트레이트 슬랙스 - 애쉬', '239000', 'Y' FROM DUAL UNION ALL
SELECT 130, 'BEANPOLE', '팬츠', '기모 텍스처 스트레이트 데님 팬츠 - 블랙', '239000', 'N' FROM DUAL UNION ALL
SELECT 131, 'ADIDAS', '아우터', '테스트 벤치 다운 - 블랙', '259000', 'Y' FROM DUAL UNION ALL
SELECT 132, 'ADIDAS', '기타상의', '테스트 로고 티셔츠 - 화이트', '45000', 'Y' FROM DUAL UNION ALL
SELECT 133, 'ADIDAS', '팬츠', '테스트 트랙 팬츠 - 네이비', '89000', 'Y' FROM DUAL UNION ALL
SELECT 134, 'NIKE', '아우터', '테스트 윈드 재킷 - 그레이', '139000', 'Y' FROM DUAL UNION ALL
SELECT 135, 'NIKE', '기타상의', '테스트 러닝 티셔츠 - 블랙', '49000', 'Y' FROM DUAL UNION ALL
SELECT 136, 'NIKE', '팬츠', '테스트 플리스 조거 - 블랙', '79000', 'Y' FROM DUAL UNION ALL
SELECT 137, 'BLACKYAK', '아우터', '테스트 구스 다운 - 카키', '429000', 'Y' FROM DUAL UNION ALL
SELECT 138, 'BLACKYAK', '기타상의', '테스트 집업 티셔츠 - 네이비', '99000', 'Y' FROM DUAL UNION ALL
SELECT 139, 'BLACKYAK', '팬츠', '테스트 등산 팬츠 - 차콜', '129000', 'Y' FROM DUAL UNION ALL
SELECT 140, 'ARC''TERYX', '아우터', '테스트 하드쉘 재킷 - 블랙', '890000', 'Y' FROM DUAL UNION ALL
SELECT 141, 'ARC''TERYX', '기타상의', '테스트 베이스레이어 - 그레이', '129000', 'Y' FROM DUAL UNION ALL
SELECT 142, 'ARC''TERYX', '팬츠', '테스트 클라이밍 팬츠 - 블랙', '249000', 'Y' FROM DUAL;

-- 101번 테스트 데이터는 기획전까지 생성
INSERT INTO PRODUCTGROUPINFO (PRDGRIDX, PRDGRBR, PRDGRTM, PRDGRNAME, PRDGRIMG, PRDGRVIEW, PRDGRPRRIOD, PRDGRSALE)
VALUES (101, 'BEANPOLE', '26FW NEW', '[BEANPOLE] OOTB 26 F/W 컬렉션', NULL, 'Y', '2026-12-28~2027-01-31', '5');

-- 커밋 필수
COMMIT;

-- 입력된 데이터 확인
SELECT * FROM PRODUCTINFO;