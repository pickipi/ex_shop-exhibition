package com.shoppingmall.exhibition;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class DbConnectionTest {
 @Autowired DataSource dataSource;

 @Test
 void connect() throws Exception {
     try (Connection conn = dataSource.getConnection()) {
         assertTrue(conn.isValid(1));
         System.out.println("DB 연결 성공: " + conn.getMetaData().getUserName());
     }
 }
}
