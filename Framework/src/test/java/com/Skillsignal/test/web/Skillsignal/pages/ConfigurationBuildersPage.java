package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfigurationBuildersPage {
    public WebDriver driver;
    SeleniumLib sel;
    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Form')]")
    WebElement builder;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;
    @FindBy(xpath = "(//span[contains(text(),'Configuration')])[last()]")
    WebElement configuration;
    @FindBy(xpath = "(//input[contains(@id,'doc-type')])[1]")
    WebElement documenttype;
    @FindBy(xpath = "(//button[contains(@id,'adddoctypebutton')])[1]")
    WebElement search;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-ellipsis-v')])[1]")
    WebElement moreoption;
    @FindBy(xpath = "(//p[contains(text(),'Edit')])[1]")
    WebElement edit;
    @FindBy(xpath = "(//button[contains(text(),'Update')])[1]")
    WebElement update;
    @FindBy(xpath = "//img[contains(@class,'skillsignal-logo')]")
    WebElement logo;

    public ConfigurationBuildersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void configurationBuilders(String dt) throws InterruptedException {
        sel.click("BuilderAndLibrary Page :", builder);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
        String[] cfgIds = {"configuration", "configtemplate", "documentconfiguration", "docconfiguration"};
        boolean cfgClicked = false;
        for (String id : cfgIds) {
            java.util.List<WebElement> byId = driver.findElements(By.id(id));
            if (!byId.isEmpty()) {
                js.executeScript("arguments[0].click();", byId.get(0));
                cfgClicked = true;
                break;
            }
        }
        if (!cfgClicked) {
            java.util.List<WebElement> cfg = driver.findElements(By.xpath(
                    "//a[contains(@href,'configuration') or contains(@href,'Configuration')] | //*[@id='configuration'] | //button[contains(.,'Configuration')]"));
            if (!cfg.isEmpty()) {
                js.executeScript("arguments[0].click();", cfg.get(0));
            }
        }
        WebElement typeField = null;
        long until = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < until && typeField == null) {
            java.util.List<WebElement> typeFields = driver.findElements(By.cssSelector(
                    "input#doc-type, input[id*='doc-type'], input[id*='doctype'], input[placeholder*='Document']"));
            for (WebElement el : typeFields) {
                try {
                    if (el.isDisplayed()) {
                        typeField = el;
                        break;
                    }
                } catch (Exception ignore) {
                }
            }
            if (typeField == null) {
                Thread.sleep(500);
            }
        }
        if (typeField != null) {
            js.executeScript(
                    "arguments[0].scrollIntoView({block:'center'}); arguments[0].focus(); arguments[0].value=arguments[1];"
                            + "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));"
                            + "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                    typeField, dt);
            Thread.sleep(1000);
            java.util.List<WebElement> addBtns = driver.findElements(By.cssSelector(
                    "button#adddoctypebutton, button[id*='adddoctype'], button[id*='doctype']"));
            if (!addBtns.isEmpty()) {
                js.executeScript("arguments[0].click();", addBtns.get(0));
            }
            Thread.sleep(1000);
            java.util.List<WebElement> more = driver.findElements(By.cssSelector("i.fa-ellipsis-v"));
            if (!more.isEmpty()) {
                js.executeScript("arguments[0].click();", more.get(0));
                Thread.sleep(1000);
                java.util.List<WebElement> editBtns = driver.findElements(By.xpath("//p[contains(text(),'Edit')] | //a[contains(text(),'Edit')]"));
                if (!editBtns.isEmpty()) {
                    js.executeScript("arguments[0].click();", editBtns.get(0));
                    Thread.sleep(1000);
                }
                java.util.List<WebElement> updateBtns = driver.findElements(By.xpath("//button[contains(text(),'Update')]"));
                if (!updateBtns.isEmpty()) {
                    js.executeScript("arguments[0].click();", updateBtns.get(0));
                }
            }
        }
        sel.captureScreen();
        Thread.sleep(1000);

    }
}
