-- =====================================================================
-- 00_create_user.sql : 프로젝트용 Oracle 계정 만들기 (처음 한 번만)
-- 실행 계정 : SYSTEM
-- 접속 대상 : XEPDB1 (XE 21c) / FREEPDB1 (23ai Free)
--             ※ 서비스 이름 XE(CDB 루트)로 접속하면 ORA-65096 오류
-- 실행 방법 : SQL Developer 워크시트에 붙여넣고 F5 (스크립트 실행)
-- 계정명·비밀번호는 application-local.yml 의 username / password 와 맞춘다
-- =====================================================================

SELECT SYS_CONTEXT('USERENV', 'CON_NAME') AS CON_NAME FROM DUAL;   -- XEPDB1 이 나와야 정상

CREATE USER exhibition IDENTIFIED BY "비밀번호"
  DEFAULT TABLESPACE USERS
  TEMPORARY TABLESPACE TEMP
  QUOTA UNLIMITED ON USERS;

GRANT CONNECT, RESOURCE TO exhibition;
GRANT CREATE VIEW, CREATE SEQUENCE TO exhibition;

-- (다시 만들어야 할 때만) DROP USER exhibition CASCADE;
