package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadWorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//input[contains(@id,'workerAttChkAllId')]")
    WebElement checkbox;
    @FindBy(xpath = "//span[contains(@onclick,'modal_download()')]")
    WebElement download;
    @FindBy(xpath = "(//input[contains(@id,'startdate')])[1]")
    WebElement startdate;
    @FindBy(xpath = "(//td[contains(text(),'28')])[2]")
    WebElement date;
    @FindBy(xpath = "(//button[contains(text(),'Submit')])[1]")
    WebElement submit;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DownloadWorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickOnDownload() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
        sel.click("Click All Workers checkbox:", checkbox);
        Thread.sleep(1000);
        sel.click("Certification:", download);
        Thread.sleep(2000);
        sel.click("Start Date:", startdate);
        Thread.sleep(2000);
        sel.click("Click on Date:", date);
        Thread.sleep(2000);
        sel.click("Submit:", submit);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Home",home);
    }
}
