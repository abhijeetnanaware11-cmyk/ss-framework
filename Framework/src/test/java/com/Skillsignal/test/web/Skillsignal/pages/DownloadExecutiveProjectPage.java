package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadExecutiveProjectPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//span[contains(text(),'Executive Projects')]")
    WebElement projects;
    @FindBy(xpath = "//button[contains(text(),'Download')]")
    WebElement download;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DownloadExecutiveProjectPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnExDownload() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.click("Executive  :", projects);
        Thread.sleep(2000);
        //sel.click("Executive  :", download);
        Thread.sleep(2000);
        sel.captureScreen();

    }

}
