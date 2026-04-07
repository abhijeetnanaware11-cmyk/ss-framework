package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PrintProjectTrackerPage {

    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Project Tracker')]")
    WebElement tracker;
    @FindBy(xpath = "//button[contains(text(),'VIEW')]")
    WebElement view;
    @FindBy(xpath = "//button[contains(text(),' PRINT ')]")
    WebElement print;

    public PrintProjectTrackerPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void printProjectRecord() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.click("Daily Highlights  :", tracker);
        Thread.sleep(2000);
       /* sel.click("View  :", view);
        Thread.sleep(5000);
        sel.click("PRINT  :", print);
        Thread.sleep(5000);*/

    }
}
