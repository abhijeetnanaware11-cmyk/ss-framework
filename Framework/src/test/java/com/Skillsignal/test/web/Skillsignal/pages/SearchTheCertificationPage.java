package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchTheCertificationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Certifications')]")
    WebElement certifications;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public SearchTheCertificationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void downloadCertification(String n) throws InterruptedException {
        WebElement element = certifications;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Certification Page :", certifications);
        Thread.sleep(2000);
        sel.click("Search Certification :", search);
        Thread.sleep(2000);
        sel.enter("Enter the Certification",search,n);
        sel.captureScreen();
        sel.click("Home Button :", home);
    }

}
