package com.Skillsignal.automation.lib;

import org.openqa.selenium.chrome.ChromeDriver;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import com.Skillsignal.automation.config.Config;
import com.Skillsignal.automation.util.LogUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Browserfactory {
    public static WebDriver driver;
    public static Properties property;
    InputStream input;
    Config config;

    public void Launch() {
        config = new Config();
        if (config.getBrowser().equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--force-device-scale-factor=1");
            WebDriverManager.chromedriver().clearResolutionCache().setup();
            driver = new ChromeDriver(options);
        } else if (config.getBrowser().equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    }

    public void openApplication() {
        config = new Config();
        driver.get(config.getApplicationUrl());
        LogUtil.info("Application URL : "+ config.getApplicationUrl());
    }

    public void closeapp() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception ignored) {
        } finally {
            driver = null;
        }
    }

}
