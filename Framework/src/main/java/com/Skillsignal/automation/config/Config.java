package com.Skillsignal.automation.config;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {
    Properties config;

    public Config() {
        config =new Properties();
        readProperty();
    }

    public void readProperty() {
        try {
            FileInputStream input = new FileInputStream("src/test/resources/property/config.properties");
            config.load(input);
        } catch (IOException e) {
            System.out.println("Error in reading the property file "+e);
        }
    }

    public void setProperty(String key, String value) {
        config.setProperty(key, value);
        System.out.println("config setProperty - "+key+" = "+value);
    }

    public String getProperty(String key) {
        String value = config.getProperty(key);
        System.out.println("config getProperty - "+key+" = "+value);
        return value;
    }

    public String getPropertyWithMobileEnvironment(String key) {
        return getProperty(getEnvironment() + key);
    }

    public Long getExplicitWait() {
        return Long.valueOf(getProperty("explicit_wait"));
    }

    public String getEnvironment() {
        return getProperty("environment");
    }

    public String getMobileEnvironment() {
        return getProperty("mobile_environment");
    }

    public String getAppFolder() {
        return getProperty("app_folder");
    }

    public String getApp() {
        return getPropertyWithMobileEnvironment("_app");
    }

    public String getAppPackage() {
        return getPropertyWithMobileEnvironment("_app_package");
    }

    public String getAppActivity() {
        return getPropertyWithMobileEnvironment("_app_activity");
    }

    public String getBundleId() {
        return getPropertyWithMobileEnvironment("_bundle_id");
    }

    public String getDeviceName() {
        return getPropertyWithMobileEnvironment("_device_name");
    }

    public String getPlatformVersion() {
        return getPropertyWithMobileEnvironment("_platform_version");
    }

    public int getImplicitTimeout() {
        return Integer.parseInt(getProperty("implicit_wait_seconds"));
    }

    public String getBrowser() {
        return getProperty("browser");
    }

    public String getTestDataPath() {
        return getProperty("test_data");
    }

    public String getApplicationUrl() {
        return getProperty(getEnvironment() + "_application_url");
    }
}
