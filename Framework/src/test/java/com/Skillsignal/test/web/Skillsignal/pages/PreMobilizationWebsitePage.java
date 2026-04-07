package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PreMobilizationWebsitePage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Pre-mobilization Admin')]")
    WebElement premobilize;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-edit')])[1]")
    WebElement edit;
    @FindBy(xpath = "//button[contains(text(),'Next')][1]")
    WebElement nxt1;
    @FindBy(xpath = "(//button[contains(text(),'Next')])[2]")
    WebElement nxt2;
    @FindBy(xpath = "(//button[contains(text(),'Next')])[3]")
    WebElement nxt3;
    @FindBy(xpath = "(//button[contains(text(),'Next')])[4]")
    WebElement nxt4;
    @FindBy(xpath = "(//button[contains(text(),'Next')])[5]")
    WebElement nxt5;
    @FindBy(xpath = "(//img[contains(@src,'/SkillSignal/resources/dist/img/website.png')])[1]")
    WebElement web;
    @FindBy(xpath = "(//button[contains(text(),'Save & Close')])[1]")
    WebElement save;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public PreMobilizationWebsitePage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void verifyWeb() throws InterruptedException {
        WebElement element = premobilize;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        sel.click("Click on web",web);
        Thread.sleep(2000);
        sel.captureScreen();
        Thread.sleep(1000);
        driver.getWindowHandle();
        sel.click("Home:", home);
        Thread.sleep(2000);
    }

    public void editPremobilization() throws InterruptedException {
        WebElement element = premobilize;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(5000);
        sel.click("",edit);
        Thread.sleep(2000);
        sel.click("",nxt1);
        Thread.sleep(2000);
        sel.click("",nxt2);
        Thread.sleep(2000);
        sel.click("",nxt3);
        Thread.sleep(2000);
        sel.click("",nxt4);
        Thread.sleep(2000);
        sel.click("",nxt5);
        Thread.sleep(2000);
    }

    public void VerifyacceptButton() throws InterruptedException {
        WebElement element = premobilize;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        sel.click("",edit);
        Thread.sleep(2000);
        sel.click("",save);
    }

    public void VerifyReject() throws InterruptedException {
        WebElement element = premobilize;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        sel.click("",edit);
        Thread.sleep(2000);
        sel.click("",save);

    }

}
