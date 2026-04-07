package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArchievedWorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//a[contains(text(),'Workers')]")
    WebElement archivedworkers;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ArchievedWorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickOnArchievedWorkers() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
        sel.click("Archieved Workers Page :", archivedworkers);
        Thread.sleep(2000);
        sel.captureScreen();

    }

    public void clickCertification() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
        sel.click("Archieved Workers Page :", archivedworkers);
        Thread.sleep(2000);

    }
}
