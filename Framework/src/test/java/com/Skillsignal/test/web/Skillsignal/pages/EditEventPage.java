package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditEventPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Calendar')]")
    WebElement calendar;
    @FindBy(xpath = "//span[contains(@class,'fc-icon fc-icon-chevron-right')]")
    WebElement nextarrow;
    @FindBy(xpath = "(//td[contains(@class,'fc-day fc')])[1]")
    WebElement may;
    @FindBy(xpath = "(//div[contains(@class,'fc-content')])[2]")
    WebElement info;
    @FindBy(xpath = "(//a[contains(text(),'Edit Event')])")
    WebElement edit;
    @FindBy(xpath = "(//input[contains(@id,'recEvtCBUId')])")
    WebElement recurring;
    @FindBy(xpath = "//button[contains(text(),'Update Event')]")
    WebElement update;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public EditEventPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void EditEvent() throws InterruptedException {
        WebElement element = calendar;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("calendar Page :", calendar);
        Thread.sleep(2000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(1000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(1000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(1000);
     //   sel.click("Click on Date :", may);
      //  Thread.sleep(1000);
       /* sel.click("Click on Info :", info);
        Thread.sleep(1000);
        sel.click("Click on Edit event :", edit);
        Thread.sleep(1000);
        sel.click("Click on Recurring :", recurring);
        Thread.sleep(1000);
        sel.click("Click on Update :", update);
        Thread.sleep(1000);*/
        sel.click("Click on Home :", home);
        Thread.sleep(1000);

    }
}