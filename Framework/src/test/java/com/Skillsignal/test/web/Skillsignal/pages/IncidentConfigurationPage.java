package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import io.cucumber.java.en.Given;
import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IncidentConfigurationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Incident')]")
    WebElement incident;
    @FindBy(xpath = "//a[contains(@class,'incidentConfiguration button')]")
    WebElement config;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-plus')])[1]")
    WebElement plus1;
    @FindBy(xpath = "(//input[contains(@placeholder,'Mobile Number*')])[2]")
    WebElement txt1;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-plus')])[2]")
    WebElement plus2;
    @FindBy(xpath = "(//input[contains(@placeholder,'Mobile Number*')])[4]")
    WebElement txt2;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-plus')])[3]")
    WebElement plus3;
    @FindBy(xpath = "(//input[contains(@placeholder,'Mobile Number*')])[6]")
    WebElement txt3;
    @FindBy(xpath = "//button[contains(@id,'update-btn')]")
    WebElement button;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public IncidentConfigurationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void incidentconfiguration() throws InterruptedException {
        sel.click("IncidentReportPage :", incident);
        Thread.sleep(2000);
        sel.click("Click on Configuration",config);
        Thread.sleep(2000);

         }
    public void verifyConfigurationPage() throws InterruptedException {
        String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/incidentConfiguration" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }

    public void editConfiguration() throws InterruptedException {
        incidentconfiguration();
        sel.click("",plus1);
        Thread.sleep(4000);
        sel.click("",txt1);
        sel.enter("",txt1,"9327820470");
        Thread.sleep(3000);
        sel.click("",plus2);
        Thread.sleep(4000);
        sel.click("",txt2);
        sel.enter("",txt2,"9327820470");
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", plus3);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", plus3);
    //    sel.click("",plus3);
        Thread.sleep(4000);
        sel.click("",txt3);
        sel.enter("",txt3,"9327820470");
        Thread.sleep(3000);
        sel.captureScreen();
    }



}
