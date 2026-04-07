package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditPreMobilizationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Pre-mobilization Admin')]")
    WebElement premobilize;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-edit')])[1]")
    WebElement edit;
    @FindBy(xpath = "(//button[contains(text(),'Save & Close')])[1]")
    WebElement save;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public EditPreMobilizationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void editPreMobilization() throws InterruptedException {
        sel.click("Click on PreMobilization Menu",premobilize);
        Thread.sleep(2000);
        sel.click("Click on Edit",edit);
        Thread.sleep(1000);
        sel.captureScreen();
        Thread.sleep(1000);
        sel.click("Click Save & Close",save);
        Thread.sleep(2000);
        sel.click("Reports Page :", home);
        Thread.sleep(2000);
    }
}
