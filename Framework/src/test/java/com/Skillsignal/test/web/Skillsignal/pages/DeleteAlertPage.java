package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeleteAlertPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Alerts')]")
    WebElement alerts;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-trash')])[1]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Delete anyway')]")
    WebElement deleteanyway;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DeleteAlertPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void DeleteWorker() throws InterruptedException {
        WebElement element = alerts;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Alerts Page :", alerts);
        Thread.sleep(5000);
        sel.click("Delete :", delete);
        Thread.sleep(5000);
        sel.click("Delete :", deleteanyway);
        Thread.sleep(5000);
    }
}
