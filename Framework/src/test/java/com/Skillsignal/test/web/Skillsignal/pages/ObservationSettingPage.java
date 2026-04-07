package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ObservationSettingPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Observations')]")
    WebElement Observations;
    @FindBy(xpath = "//a[contains(@class,'button')]")
    WebElement setting;
    @FindBy(xpath = "(//input[contains(@name,'observation_type-text')])[2]")
    WebElement observetype;
    @FindBy(xpath = "(//input[contains(@name,'observation_category-text')])[2]")
    WebElement observecate;
    @FindBy(xpath = "(//input[contains(@name,'severity_scale-text')])[2]")
    WebElement scale;
    @FindBy(xpath = "(//input[contains(@name,'safety_rules-text')])[2]")
    WebElement severity;
    @FindBy(xpath = "(//button[contains(@class,'btn btn-add')])[1]")
    WebElement btn1;
    @FindBy(xpath = "(//button[contains(@class,'btn btn-add')])[2]")
    WebElement btn2;
    @FindBy(xpath = "(//button[contains(@class,'btn btn-add')])[3]")
    WebElement btn3;
    @FindBy(xpath = "(//button[contains(@class,'btn btn-add')])[4]")
    WebElement btn4;
    @FindBy(xpath = "(//button[contains(@class,'btn ms-2')])")
    WebElement update;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ObservationSettingPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void ObservationSetting(String ot,String oc,String s,String severe) throws InterruptedException {
        WebElement element = Observations ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click("Click on Observations :", Observations);
        Thread.sleep(2000);
       /* sel.click("Click on setting :", setting);
        Thread.sleep(2000);
        sel.click("Click on btn1 :", btn1);
        Thread.sleep(2000);
        sel.click("Click on observetype :", observetype);
        sel.enter("Enter Observe Type",observetype,ot);
        Thread.sleep(2000);
        sel.click("Click on btn2 :", btn2);
        Thread.sleep(2000);
        sel.click("Click on observecate :", observecate);
        sel.enter("Enter observe category",observecate,oc);
        Thread.sleep(2000);
        sel.click("Click on btn3 :", btn3);
        Thread.sleep(2000);
        sel.click("Click on scale :", scale);
        sel.enter("Enter scale",scale,s);
        Thread.sleep(2000);
        sel.click("Click on btn4 :", btn4);
        Thread.sleep(2000);
        sel.click("Click on severity :", severity);
        sel.enter("Enter severity",severity,severe);
        Thread.sleep(2000);
        sel.click("update :", update);
        sel.captureScreen();
        Thread.sleep(2000);*/
        sel.click("Home :",home);
    }
}
