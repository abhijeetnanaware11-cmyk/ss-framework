package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewInspectionsPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Inspections')]")
    WebElement inspection;
    @FindBy(xpath = "//span[contains(text(),'Select Project')]")
    WebElement selectproject;
    @FindBy(xpath = "//input[contains(@role,'textbox')]")
    WebElement selectprojectli;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewInspectionsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnInspections() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.click("Executive  :", inspection);
        Thread.sleep(2000);
        sel.captureScreen();

    }
}
