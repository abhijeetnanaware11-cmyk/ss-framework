package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DailyHighlightsPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Daily Highlights')]")
    WebElement daily;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DailyHighlightsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnDailyHighlights() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(5000);
        sel.click("Executive  :", daily);
        Thread.sleep(2000);
        sel.captureScreen();

    }
}
