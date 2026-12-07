package com.Skillsignal.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.pojo.DataPojo;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.WebDriverException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks extends Browserfactory  {
    public static Scenario scenario;
    public static String UI_OR_API;

    public static DataPojo data = new DataPojo();

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                Path project = Paths.get(System.getProperty("user.dir"));
                Path spark = project.resolve("Spark.html");
                if (!Files.exists(spark)) {
                    spark = project.resolve("target").resolve("extent-reports").resolve("spark12.html");
                }
                if (!Files.exists(spark)) {
                    return;
                }
                String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy_HHmmss"));
                Path destDir = project.resolve("extent-reports-history").resolve("Run-" + stamp);
                Files.createDirectories(destDir);
                Files.copy(spark, destDir.resolve("Spark.html"), StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }));
    }

    @Before
    public void setup(Scenario bddScenario) {
        scenario = bddScenario;
    }

    public void addScreenshot(Scenario bddScenario) {
        try {
            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            bddScenario.attach(screenshot, "image/png", "image");
        } catch (WebDriverException e) {
            e.printStackTrace();
        }
    }

    @After
    public void cleanup(Scenario scenario) {
        try {
            if (UI_OR_API != null && UI_OR_API.equalsIgnoreCase("UI")) {
                addScreenshot(scenario);
                closeapp();
            }
        } catch (Exception ignored) {
        }
    }

}
