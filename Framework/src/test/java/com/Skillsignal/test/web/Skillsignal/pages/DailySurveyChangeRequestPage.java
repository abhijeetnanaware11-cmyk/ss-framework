package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DailySurveyChangeRequestPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Daily Survey Change')]")
    WebElement request;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DailySurveyChangeRequestPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnDailySurveyChangeRequest() throws InterruptedException {
        WebElement element = request ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Daily survey Change Request :", request);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Home",home);
    }

}
