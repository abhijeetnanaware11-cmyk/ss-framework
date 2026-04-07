package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadCertificationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Certifications')]")
    WebElement certifications;
    @FindBy(xpath = "//i[contains(@class,'fa fa-download nk-hover-cls')]")
    WebElement download;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DownloadCertificationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void downloadCertification() throws InterruptedException {
        WebElement element = certifications;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
       sel.click("Certification Page :", certifications);
        Thread.sleep(2000);
        sel.click("Download Certification :", download);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Home Button :", home);
    }

}
