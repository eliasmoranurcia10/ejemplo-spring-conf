package com.example.ejemplo_spring_conf.persistence.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbUtil {
    private static String url;
    private static String user;
    private static String password;

    static {
        Properties p = new Properties();
        try(InputStream is = DbUtil.class.getClassLoader().getResourceAsStream("application-dev.properties")){
            if (is != null) p.load(is);
            url = p.getProperty("db.url","jdbc:postgresql://localhost:5433/postgres");
            user = p.getProperty("db.user","postgres");
            password = p.getProperty("db.password","root");
        } catch (IOException exception){
            throw new RuntimeException("No se pudo cargar application.properties: ", exception);
        }
    }

    public DbUtil() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
