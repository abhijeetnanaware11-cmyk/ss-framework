package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewEventInfoPage {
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
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[2]")
    WebElement close;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewEventInfoPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void viewEvent() throws InterruptedException {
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
       /* sel.click("Click on Date :", may);
        Thread.sleep(1000);
        sel.click("Click on Info :", info);
        Thread.sleep(1000);
        sel.click("click on cancle:", close);
        Thread.sleep(1000);
        sel.captureScreen();*/
        sel.click("Click on Home :", home);
        Thread.sleep(1000);
    }
}
