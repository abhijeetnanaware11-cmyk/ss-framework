package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ClickSafetyPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'ClickSafety')]")
    WebElement safety;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ClickSafetyPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnSafetyPage() throws InterruptedException {
        sel.click("Repots Page :", safety);
        Thread.sleep(2000);
    }

    public void verifySafetyPage() throws InterruptedException {
        String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/clicksafety" );
        sel.captureScreen();
        sel.click("Reports Page :", home);
        Thread.sleep(2000);
    }
}
