package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PreMobilizationAdminPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Pre-mobilization Admin')]")
    WebElement premobilize;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public PreMobilizationAdminPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void verifyPreMobilizationMenu() throws InterruptedException {
        /*sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/subsPrequal" );
        sel.captureScreen();
        sel.click("Reports Page :", home);
        Thread.sleep(2000);*/
    }

}
