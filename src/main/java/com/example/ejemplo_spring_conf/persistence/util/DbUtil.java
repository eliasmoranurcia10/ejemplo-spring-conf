package com.example.ejemplo_spring_conf.persistence.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


@Component
public class DbUtil {
    private static String url;
    private static String user;
    private static String password;

    public DbUtil(
        @Value("${db.url}") String url,
        @Value("${db.user}") String user,
        @Value("${db.password}") String password
    ) {
        DbUtil.url = url;
        DbUtil.user = user;
        DbUtil.password = password;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
