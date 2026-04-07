package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SilkSignalVideosPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Videos')]")
    WebElement Videos;
    @FindBy(xpath = "//a[contains(@id,'skillsignal_video-line-tab')]")
    WebElement ss;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public SilkSignalVideosPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void clickonSilkSignalTab() throws InterruptedException {
        WebElement element = Videos ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Videos Page :", Videos);
        Thread.sleep(2000);
        sel.click("Silk Signal Videos Page :", ss);
        Thread.sleep(2000);
        sel.captureScreen();

    }
}
