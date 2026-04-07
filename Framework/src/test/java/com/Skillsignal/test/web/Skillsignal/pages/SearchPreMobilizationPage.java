package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPreMobilizationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Pre-mobilization Admin')]")
    WebElement premobilize;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public SearchPreMobilizationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void searchPreMobilization(String site) throws InterruptedException {
        WebElement element = premobilize;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        sel.click("Click on Search",search);
        Thread.sleep(2000);
        sel.enter("Search the Site Name/Code",search,site);
        sel.captureScreen();
        sel.click("Reports Page :", home);
        Thread.sleep(2000);
    }
}
