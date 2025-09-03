package com.example.ejemplo_spring_conf.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


@Component
public class AppConfig {
    private static String url;
    private static String user;
    private static String password;

    public AppConfig(
        @Value("${spring.datasource.url}") String url,
        @Value("${spring.datasource.username}") String user,
        @Value("${spring.datasource.password}") String password
    ) {
        AppConfig.url = url;
        AppConfig.user = user;
        AppConfig.password = password;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
