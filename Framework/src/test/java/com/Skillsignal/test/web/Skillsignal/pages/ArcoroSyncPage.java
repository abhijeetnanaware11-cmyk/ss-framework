package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArcoroSyncPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Arcoro Sync')]")
    WebElement arcoro;
    @FindBy(xpath = "//a[contains(@class,'editConfiguration button')]")
    WebElement editconfig;
    @FindBy(xpath = "//input[contains(@id,'username')]")
    WebElement username;
    @FindBy(xpath = "//input[contains(@id,'password')]")
    WebElement password;
    @FindBy(xpath = "//input[contains(@id,'apikey')]")
    WebElement api;
    @FindBy(xpath = "//button[contains(text(),' PROCEED ')]")
    WebElement proceed;
    @FindBy(xpath = "(//button[contains(text(),'SAVE')])[2]")
    WebElement save;
    @FindBy(xpath = "//span[contains(text(),'Select Location*')]")
    WebElement location;
    @FindBy(xpath = "//input[contains(@type,'search')]")
    WebElement loctiontxt;
    @FindBy(xpath = "(//li[contains(@role,'treeitem')])[1]")
    WebElement loctiontxtli;
    @FindBy(xpath = "//span[contains(text(),'Select Employer*')]")
    WebElement select;
    @FindBy(xpath = "//input[contains(@type,'search')]")
    WebElement selecttxt;
    @FindBy(xpath = "(//li[contains(@role,'treeitem')])[1]")
    WebElement selecttxt1;
    @FindBy(xpath = "//button[contains(text(),' SAVE ')]")
    WebElement save2;
    @FindBy(xpath = "//input[contains(@placeholder,'Search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ArcoroSyncPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnArcoroSync() throws InterruptedException {
        WebElement element = arcoro ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click("Daily survey Change Request :", arcoro);
        Thread.sleep(5000);
        sel.captureScreen();
        sel.click("Home",home);
    }

    public void Arcorologin() throws InterruptedException {
        WebElement element = arcoro ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click(":", arcoro);
        Thread.sleep(5000);
        sel.click(":", editconfig);
        Thread.sleep(5000);
        sel.click("Enter Username :", username);
        Thread.sleep(5000);
        sel.enter("Enter the User Name",username,"TALPartnerAPIUSER");
        Thread.sleep(3000);
        sel.click("Enter password :", password);
        Thread.sleep(3000);
        sel.enter("Enter the User Passworkd",password,"2ERqn6GsUE1H");
        Thread.sleep(3000);
        sel.click("Enter API KEY :", api);
        Thread.sleep(5000);
        sel.enter("Enter the API KEY",api,"f584115d-f83f-4e2e-9204-941343199e6e");
        Thread.sleep(3000);
        sel.click("Enter Username :", proceed);
        Thread.sleep(5000);
    }

    public void saveConfiguration() throws InterruptedException {
        Arcorologin();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", save);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", save);
        //sel.click("",save);
        Thread.sleep(5000);
        //sel.click("",save);
    }

    public void syncWorkers() throws InterruptedException {
        Arcorologin();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", save);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", save);
        //sel.click("",save);
        Thread.sleep(5000);
        Thread.sleep(5000);
      /*  sel.click("",location);
        Thread.sleep(5000);
        sel.click("",loctiontxt);
        Thread.sleep(5000);
        sel.click("",loctiontxtli);
        Thread.sleep(5000);
        sel.click("",select);
        Thread.sleep(5000);
        sel.click("",selecttxt);
        Thread.sleep(5000);
        sel.click("",selecttxt1);
        Thread.sleep(5000);
        sel.click("",save2);*/
    }

    public void Searchvalue() throws InterruptedException {
        WebElement element = arcoro ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click(":", arcoro);
        Thread.sleep(5000);
        sel.click(":", search);
        Thread.sleep(5000);
        sel.enter("",search,"TALPartnerAPIUSER");
        Thread.sleep(2000);
    }
}
