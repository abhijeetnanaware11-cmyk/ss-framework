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
        Assert.assertTrue("Incident configuration URL: " + URL, URL.contains("/incidentConfiguration"));
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }

    public void editConfiguration() throws InterruptedException {
        incidentconfiguration();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var fill = function(id, val) {"
                        + "  var el = document.getElementById(id);"
                        + "  if (!el) { return; }"
                        + "  el.scrollIntoView({block:'center'});"
                        + "  el.value = val;"
                        + "  el.dispatchEvent(new Event('input', {bubbles:true}));"
                        + "  el.dispatchEvent(new Event('change', {bubbles:true}));"
                        + "};"
                        + "fill('verification-1-1-number', '9327820470');"
                        + "fill('approve-1-1-number', '9327820470');");
        Thread.sleep(1000);
        WebElement update = driver.findElement(org.openqa.selenium.By.id("update-btn"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", update);
        Thread.sleep(3000);
        sel.captureScreen();
    }



}