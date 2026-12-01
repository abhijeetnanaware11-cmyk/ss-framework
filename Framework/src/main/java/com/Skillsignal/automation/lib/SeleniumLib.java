package com.Skillsignal.automation.lib;
import com.Skillsignal.automation.config.Config;
import com.Skillsignal.automation.util.LogUtil;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
/*import org.openqa.selenium.interactions.WheelInput;*/
import org.openqa.selenium.remote.Augmenter;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

public class SeleniumLib extends Browserfactory  {
    Config config = new Config();
    Actions actions = new Actions(driver);

    //private static final Logger logger = LogManager.getLogger(SeleniumLib.class);


    public WebElement getElement(String subject, By byLocator) {
        return driver.findElement(byLocator);
    }

    public String getTitle() {
        String title = driver.getTitle();
        LogUtil.info("SeleniumLib - Title : " + title);
        return title;
    }

    public String getCurrentUrl() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl;
    }

    public void enter(String subject, WebElement element, String text) {
        try {
            element.clear();
            element.sendKeys(text);
            LogUtil.info("SeleniumLib - Enter : " + subject + " - " + text);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
    }

    public void click(String subject, WebElement element) {
        try {
            if (fluentWaitForClickable(element)) {
                try {
                    element.click();
                } catch (Exception clickEx) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                }
                LogUtil.info("SeleniumLib - Click : " + subject + " - " + element.toString());
            }
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
    }
    public boolean fluentWaitForClickable(WebElement element) {
        boolean flag = false;
        try {
            Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(config.getExplicitWait()))
                    .pollingEvery(Duration.ofSeconds(5))
                    .ignoring(NoSuchElementException.class);
            wait.until(ExpectedConditions.elementToBeClickable(element));
            flag = true;
            LogUtil.info("SeleniumLib - FluentWaitForClickable : ", element.toString());
        } catch (Exception e) {
            LogUtil.error("Error : ", e.getMessage());
        }
        return flag;
    }

//  Get text from the element and return as string

    public String getText(String subject, WebElement element) {
        String text = null;
        try {
            if (fluentWaitForVisibilityOf(element))
                text = element.getText();
            LogUtil.info("SeleniumLib - Get Text : " + subject + " - " + text);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
        return text;
    }

    public String getAttributeOf(String subject, WebElement element, String attribute)
    {
        String text = null;
        try {
            if (fluentWaitForVisibilityOf(element))
                text = element.getAttribute(attribute);
            LogUtil.info("SeleniumLib - Get Text : " + subject + " - " + text);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
        return text;
    }
//browser - window

    public void screenshot(String subject, String path) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(source, new File(path));
        } catch (IOException e) {
            //Reporter.error("Error : "+e);
        }
    }

    public String captureScreen() {
        String path;
        try {
            WebDriver augmentedDriver = new Augmenter().augment(driver);
            File source = ((TakesScreenshot)augmentedDriver).getScreenshotAs(OutputType.FILE);
            path = "./target/screenshots/" + source.getName();
            FileUtils.copyFile(source, new File(path));
        }
        catch(IOException e) {
            path = "Failed to capture screenshot: " + e.getMessage();
        }
        return path;
    }


// Get currentwindowHandle code

    public String currentWindowHandle(String subject) {
        String windowHandle = null;
        try {
            windowHandle = driver.getWindowHandle();
            LogUtil.info("SeleniumLib - Window Handle : " + windowHandle);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
        return windowHandle;
    }

// Get windowHandles

    public Set<String> getWindowHandles(String subject) {
        Set<String> windowHandles = null;
        try {
            windowHandles = driver.getWindowHandles();
            LogUtil.info("SeleniumLib - Window Handles : " + windowHandles);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
        return windowHandles;
    }

//Window - Switching windows or tabs

    public void switchToWindow(String subject, String title) {
        try {
            Set<String> windowHandles = getWindowHandles(subject);
            for (String windowHandle : windowHandles) {
                driver.switchTo().window(windowHandle);
                if (getTitle().equalsIgnoreCase(title)) {
                    LogUtil.info("Successfully navigated to window : "+title);
                    return;
                }
            }
            LogUtil.verify("Not able to find the page : "+title, false);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
    }
    public boolean fluentWaitForVisibilityOf(WebElement element) {
        boolean flag = false;
        try {
            Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                    .withTimeout(Duration.ofSeconds(config.getExplicitWait()))
                    .pollingEvery(Duration.ofSeconds(5))
                    .ignoring(NoSuchElementException.class);
            wait.until(ExpectedConditions.visibilityOf(element));
            flag = true;
            LogUtil.info("SeleniumLib - FluentWaitForVisibilityOf : ", element.toString());
        } catch (Exception e) {
            LogUtil.error("Error : ", e.getMessage());
        }
        return flag;
    }

    public boolean isDisplayed(String subject, WebElement element) {
        boolean isTrue = false;
        try {
            isTrue = (element.isDisplayed());
            LogUtil.info("SeleniumLib - Search Box is visible. Return: " + element.isDisplayed());

        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }
        return isTrue;
    }
    public void switchToMainWindow(String subject) {
        try {
            driver.switchTo().defaultContent();
            LogUtil.info("Switch to main window : "+subject);
        } catch (Exception e) {
            LogUtil.error(subject, "Error : " + e);
        }

    }

}
