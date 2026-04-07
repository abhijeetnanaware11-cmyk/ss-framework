package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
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
        sel.click("Configuration :", configuration);
        Thread.sleep(2000);
        sel.click("Click on Document Type :", documenttype);
        Thread.sleep(2000);
        sel.enter("Enter Document type :", documenttype,dt);
        Thread.sleep(2000);
        sel.click("Click on search :", search);
        Thread.sleep(1000);
        sel.captureScreen();
        sel.click("Click on more option :", moreoption);
        Thread.sleep(2000);
        sel.click("Click on Edit option :", edit);
        Thread.sleep(2000);
        sel.click("Click on update option :", update);
        Thread.sleep(2000);
        sel.click("Click on Logo :", logo);
        Thread.sleep(2000);

    }
}
