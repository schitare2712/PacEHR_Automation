package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {

    private Properties properties;

    public configReader() {
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\schitare\\source\\PacEHR_Automation_Java\\src\\test\\java\\resources\\config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file: " + e.getMessage());
        }
    }

    public String getBaseUrl(String env) {
        if ("uat".equalsIgnoreCase(env)) {
            return properties.getProperty("base.url.uat");
        } else if ("qa".equalsIgnoreCase(env)) {
            return properties.getProperty("base.url.qa");
        } else if ("prod".equalsIgnoreCase(env)) {
            return properties.getProperty("base.url.prod");
        } else {
            throw new RuntimeException("Please select a valid environment: uat, qa, or prod");
        }
    }

    public String getUsername(String env) {
        if ("uat".equalsIgnoreCase(env)) {
            return properties.getProperty("username.uat");
        } else if ("qa".equalsIgnoreCase(env)) {
            return properties.getProperty("username.qa");
        } else if ("prod".equalsIgnoreCase(env)) {
            return properties.getProperty("username.prod");
        } else {
            throw new RuntimeException("Please select a valid environment: uat, qa, or prod");
        }
    }

    public String getPassword(String env) {
        if ("uat".equalsIgnoreCase(env)) {
            return properties.getProperty("password.uat");
        } else if ("qa".equalsIgnoreCase(env)) {
            return properties.getProperty("password.qa");
        } else if ("prod".equalsIgnoreCase(env)) {
            return properties.getProperty("password.prod");
        } else {
            throw new RuntimeException("Please select a valid environment: uat, qa, or prod");
        }
    }
    public String getAccount(String env) {
        String alertMessage = "Please enter the valid environment!";
        if (!"Test".equals(env)) {
            return properties.getProperty("account.account");
        } 
        return alertMessage;
    }
    
}
