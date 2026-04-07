package com.Skillsignal.automation.util;
import com.Skillsignal.hooks.Hooks;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;

import java.io.File;

import static com.Skillsignal.automation.lib.Browserfactory.driver;

public class LogUtil  {
    public static void info(String message) {
        Hooks hooks = new Hooks();
        message = DataTimeUtil.getCurrentDateTime()+ " - Info : "+message;
        hooks.scenario.log(message);
        System.out.println(message);
    }

    public static void info(String subject, String value) {
        Hooks hooks = new Hooks();
        subject = DataTimeUtil.getCurrentDateTime()+ " - Info : "+subject+" - "+value;
        hooks.scenario.log(subject);
        System.out.println(subject);
    }

    public static void verify(String message, boolean isTrue) {
        Hooks hooks = new Hooks();
        String logMessage = isTrue ? "Pass" : "Fail";
        message = DataTimeUtil.getCurrentDateTime()+ " - " +logMessage+" : "+message;
        hooks.scenario.log(message);
        System.out.println(message);
        if (!isTrue)
            hooks.addScreenshot(hooks.scenario);
        Assert.assertTrue(isTrue);
    }

    public static void error(String message, String error) {
        Hooks hooks = new Hooks();
        message = DataTimeUtil.getCurrentDateTime()+ " - Error : "+message+" - "+error;
        hooks.scenario.log(message);
        System.out.println(message);
        hooks.addScreenshot(hooks.scenario);
        Assert.assertTrue(false);
    }
    public void Screenshot(){
        File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String screenshotBase64 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
    }

}
