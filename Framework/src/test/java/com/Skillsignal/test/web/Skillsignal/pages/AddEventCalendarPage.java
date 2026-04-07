package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEventCalendarPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Calendar')]")
    WebElement calendar;
    @FindBy(xpath = "//span[contains(@class,'fc-icon fc-icon-chevron-right')]")
    WebElement nextarrow;
    @FindBy(xpath = "(//td[contains(@class,'fc-day fc')])[1]")
    WebElement may;
    @FindBy(xpath = "//div[contains(@class,'fc-daygrid-event-harness')]//child::a")
    WebElement info;
    @FindBy(xpath = "(//a[contains(text(),'Edit Event')])")
    WebElement edit;
    @FindBy(xpath = "//button[contains(text(),'Delete Event')]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Delete anyway')]")
    WebElement deleteanyway;
    @FindBy(xpath = "(//input[contains(@id,'eventName')])[1]")
    WebElement eventname;
    @FindBy(xpath = "(//input[contains(@id,'eventLocation')])[1]")
    WebElement eventlocation;
    @FindBy(xpath = "(//span[contains(@class,'select2-selection select2-selection--multiple')])[3]")
    WebElement workers;
    @FindBy(xpath = "//li[contains(text(),'Aaron Alcivar')]")
    WebElement workersli;
    @FindBy(xpath = "//button[contains(text(),'Add Event')]")
    WebElement addevent;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public AddEventCalendarPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void createEvent(String en,String el) throws InterruptedException {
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
        sel.click("Click on Date :", may);
        Thread.sleep(1000);
        sel.click("Click on eventname :", eventname);
        Thread.sleep(1000);
        sel.enter("Enter Event Name",eventname,en);
        Thread.sleep(1000);
        sel.click("Enter Event Location :", eventlocation);
        Thread.sleep(1000);
        sel.enter("Enter Event Location",eventlocation,el);
        Thread.sleep(1000);
     /*   sel.click("Click on Workers :", workers);
        Thread.sleep(1000);
        sel.click("Click on Workers List :", workersli);*/
        Thread.sleep(1000);
        sel.click("Click on Add event :", addevent);
        Thread.sleep(5000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(1000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(1000);
        sel.click("Next Month :", nextarrow);
        Thread.sleep(3000);
        sel.click("Click on Info :", info);
        Thread.sleep(3000);
        sel.click("Click on Edit event :", edit);
        Thread.sleep(1000);
        sel.click("Click on Update :", delete);
        Thread.sleep(1000);
        sel.click("Click on Update :", deleteanyway);
        Thread.sleep(1000);
        sel.click("Click on Home :", home);
        Thread.sleep(1000);



    }
}
