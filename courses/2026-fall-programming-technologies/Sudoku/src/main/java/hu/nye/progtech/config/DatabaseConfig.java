package hu.nye.progtech.config;

import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {

    private static final Properties properties = new Properties();
    private static Connection connection = null;

    static {
        try {
            InputStream input = DatabaseConfig.class.getClassLoader().getResourceAsStream("application.properties");

            if (input == null) {
                throw new RuntimeException(
                        "application.properties not found!"
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Could not load configuration!", e
            );
        }
    }

    public static Connection getConnection() throws SQLException {

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (DatabaseConfig.connection == null || connection.isClosed()) {
            DatabaseConfig.connection = DriverManager.getConnection(
                    url, username, password
            );
        }

        return DatabaseConfig.connection;
    }

    public static void closeConnection() throws SQLException {
        DatabaseConfig.connection.close();
        DatabaseConfig.connection = null;
    }

    public static String getUrl() {
        return properties.getProperty("db.url");
    }

    public static String getUsername() {
        return properties.getProperty("db.username");
    }

    public static String getPassword() {
        return properties.getProperty("db.password");
    }
}