package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PowerUserPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Power')]")
    WebElement Powerusers;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public PowerUserPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void clickOnPowerusers() throws InterruptedException {
        WebElement element = Powerusers;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
      //  sel.click("Power users Page :", Powerusers);
        Thread.sleep(2000);
    }
    public void verifyPowerusersPage() throws InterruptedException {
       /* String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/fielduser" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);*/
    }
}
