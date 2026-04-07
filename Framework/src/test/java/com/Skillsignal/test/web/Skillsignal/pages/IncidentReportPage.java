package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IncidentReportPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Incident')]")
    WebElement incident;
    @FindBy(xpath = "//label[contains(text(),'NEAR MISS')]")
    WebElement nearmiss;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public IncidentReportPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnIncidentReportPage() throws InterruptedException {
        sel.click("IncidentReportPage :", incident);
        Thread.sleep(5000);

    }

    public void verifyIncidentReportPage() throws InterruptedException {
        String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/incidentReports" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }




}
