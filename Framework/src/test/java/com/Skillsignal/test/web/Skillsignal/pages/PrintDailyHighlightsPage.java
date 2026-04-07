package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PrintDailyHighlightsPage {

    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Daily Highlights')]")
    WebElement daily;
    @FindBy(xpath = "//span[contains(text(),' All Project ')]")
    WebElement project;
    @FindBy(xpath = "//input[contains(@role,'textbox')]")
    WebElement textfield;
    @FindBy(xpath = "(//li[contains(text(),' All Project ')])[1]")
    WebElement li;
    @FindBy(xpath = "//button[contains(text(),'VIEW')]")
    WebElement view;
    @FindBy(xpath = "//button[contains(text(),' PRINT ')]")
    WebElement print;

    public PrintDailyHighlightsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void PrintRecord() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.click("Daily Highlights  :", daily);
        Thread.sleep(2000);
        sel.click("Click on Project  :", project);
        Thread.sleep(2000);
        sel.click("Click on Option  :", li);
        Thread.sleep(2000);
        sel.click("View  :", view);
        Thread.sleep(5000);
      //  sel.click("PRINT  :", print);
        Thread.sleep(5000);
    }
}
