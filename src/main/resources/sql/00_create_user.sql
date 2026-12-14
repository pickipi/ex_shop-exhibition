-- =====================================================================
-- 00_create_user.sql : 프로젝트용 Oracle 계정 만들기 (처음 한 번만)
-- 실행 계정 : SYSTEM
-- 접속 대상 : XEPDB1 (XE 21c)
-- 실행 방법 : SQL Developer 워크시트에 붙여넣고 F5 (스크립트 실행)
-- 계정명·비밀번호는 application-local.yml 의 username / password
-- =====================================================================

CREATE USER 계정명 IDENTIFIED BY "계정비밀번호"
  DEFAULT TABLESPACE USERS
  TEMPORARY TABLESPACE TEMP
  QUOTA UNLIMITED ON USERS;

GRANT CONNECT, RESOURCE TO 계정명;
GRANT CREATE VIEW, CREATE SEQUENCE TO 계정명;
