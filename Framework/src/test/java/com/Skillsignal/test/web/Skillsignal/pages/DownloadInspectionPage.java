package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadInspectionPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Inspections')]")
    WebElement inspection;
    @FindBy(xpath = "//button[contains(text(),' Download ')]")
    WebElement download;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DownloadInspectionPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnDownload() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.click("Executive  :", inspection);
        Thread.sleep(2000);
       // sel.click("Download  :", download);
        Thread.sleep(2000);
        sel.captureScreen();

    }
}
