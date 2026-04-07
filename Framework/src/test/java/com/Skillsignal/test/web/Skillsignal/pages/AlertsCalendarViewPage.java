package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlertsCalendarViewPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Alerts')]")
    WebElement alerts;
    @FindBy(xpath = "//a[contains(text(),'Calendar View')]")
    WebElement calendar;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public AlertsCalendarViewPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickCalendarView() throws InterruptedException {
        WebElement element = alerts;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Alerts Page :", alerts);
        Thread.sleep(2000);
        sel.click("Calendar Tab :", calendar);
        Thread.sleep(1000);
        sel.captureScreen();
    }
}
