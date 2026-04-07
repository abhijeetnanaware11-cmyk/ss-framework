package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewOptionalVideosPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Videos')]")
    WebElement Videos;
    @FindBy(xpath = "//a[contains(text(),'Optional Videos')]")
    WebElement optional;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewOptionalVideosPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void ViewOptionalVideo() throws InterruptedException {
        WebElement element = Videos ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Videos Page :", Videos);
        Thread.sleep(2000);
        sel.click("Optional Videos Page :", optional);
        Thread.sleep(1000);
        sel.click("Home :", home);

    }
}
