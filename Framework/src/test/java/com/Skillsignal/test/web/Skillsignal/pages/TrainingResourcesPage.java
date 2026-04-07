package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainingResourcesPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Training')]")
    WebElement training;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public TrainingResourcesPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnTrainingResource() throws InterruptedException {
        WebElement element = training;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("TrainingResource Page :", training);
        Thread.sleep(5000);


    }
    public void verifyTrainingResourcePage() throws InterruptedException {
        /*String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/trainers" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);*/
    }
}
