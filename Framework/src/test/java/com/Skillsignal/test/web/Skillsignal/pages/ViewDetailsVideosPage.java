package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewDetailsVideosPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Videos')]")
    WebElement Videos;
    @FindBy(xpath = "(//a[contains(@title,'Open in new tab')])[1]")
    WebElement view;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewDetailsVideosPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void ViewDetailsVideo() throws InterruptedException {
        WebElement element = Videos ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Videos Page :", Videos);
        Thread.sleep(2000);
        sel.click("Optional Videos Page :", view);
        Thread.sleep(1000);
    }
}
