package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewWorkersAlertPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Alerts')]")
    WebElement alerts;
    @FindBy(xpath = "(//h5[contains(@class,'widget-user-username mn-color-blue wor-profileName')])[1]")
    WebElement view;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[2]")
    WebElement cancle;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewWorkersAlertPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickOnViewPage() throws InterruptedException {
        WebElement element = alerts;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Alerts Page :", alerts);
        Thread.sleep(2000);
        sel.click("Details Page :", view);
        Thread.sleep(1000);
        sel.captureScreen();
        sel.click("cancle :", cancle);
        Thread.sleep(1000);
        sel.click("Home Page",home);
    }

}
