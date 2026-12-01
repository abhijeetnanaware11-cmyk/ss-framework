package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArchivedTemplatePage {
    public WebDriver driver;
    SeleniumLib sel;
    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Form')]")
    WebElement builder;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;
    @FindBy(xpath = "//span[contains(text(),'Archived Templates')]")
    WebElement archived;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-eye')])[1]")
    WebElement archivedview;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[2]")
    WebElement close;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[2]")
    WebElement poweroff;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[1]")
    WebElement poweroffclose;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[1]")
    WebElement activetemplate;

    public ArchivedTemplatePage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void ArchivedTemplate() throws InterruptedException {
        sel.click("BuilderAndLibrary Page :", builder);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
        WebElement archivedTab = null;
        java.util.List<WebElement> byId = driver.findElements(By.id("archivedtemplate"));
        if (!byId.isEmpty()) {
            archivedTab = byId.get(0);
        } else {
            java.util.List<WebElement> byText = driver.findElements(By.xpath(
                    "//*[@id='archivedtemplate'] | //a[contains(.,'Archived')] | //span[contains(.,'Archived')] | //*[contains(text(),'Archived Template')]"));
            if (!byText.isEmpty()) {
                archivedTab = byText.get(0);
            }
        }
        if (archivedTab != null) {
            js.executeScript("arguments[0].click();", archivedTab);
        } else {
            sel.click("Click on Archived Template  :", archived);
        }
        Thread.sleep(2000);
        /*sel.click("Click on view Arcived Template :", archivedview);
        Thread.sleep(3000);
        sel.click("Click on close button :", close);
        Thread.sleep(2000);
        sel.click("Click on poweroff :", poweroff);
        Thread.sleep(2000);
        sel.click("Click on Close:", poweroffclose);
        Thread.sleep(2000);*/
        java.util.List<WebElement> activateIcons = driver.findElements(By.cssSelector("i.fa-power-off, i.fa.fa-power-off"));
        if (!activateIcons.isEmpty()) {
            js.executeScript("arguments[0].click();", activateIcons.get(0));
            Thread.sleep(1000);
            java.util.List<WebElement> yesBtns = driver.findElements(By.xpath("//button[contains(text(),'Yes')]"));
            if (!yesBtns.isEmpty()) {
                js.executeScript("arguments[0].click();", yesBtns.get(0));
            }
        }
        Thread.sleep(1000);

    }
}
