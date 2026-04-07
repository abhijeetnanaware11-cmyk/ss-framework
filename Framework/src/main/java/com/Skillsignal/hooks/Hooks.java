package com.Skillsignal.hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.pojo.DataPojo;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import org.openqa.selenium.WebDriverException;

public class Hooks extends Browserfactory  {
    public static Scenario scenario;
    public static String UI_OR_API;

    public static DataPojo data = new DataPojo();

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
    public void cleanup(Scenario scenario) throws InterruptedException {
        if (UI_OR_API.equalsIgnoreCase("UI")) {
            addScreenshot(scenario);
            closeapp();
        }
    }

}
