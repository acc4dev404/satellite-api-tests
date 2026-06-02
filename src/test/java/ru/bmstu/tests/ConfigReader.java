package ru.bmstu.tests;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                properties.setProperty("server.base.url", "http://localhost:8080");
                properties.setProperty("server.api.path", "/api");
                properties.setProperty("connection.timeout", "5000");
                properties.setProperty("socket.timeout", "60000");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("server.base.url");
    }

    public static String getApiPath() {
        return properties.getProperty("server.api.path");
    }

    public static int getConnectionTimeout() {
        return Integer.parseInt(properties.getProperty("connection.timeout", "5000"));
    }

    public static int getSocketTimeout() {
        return Integer.parseInt(properties.getProperty("socket.timeout", "60000"));
    }
}