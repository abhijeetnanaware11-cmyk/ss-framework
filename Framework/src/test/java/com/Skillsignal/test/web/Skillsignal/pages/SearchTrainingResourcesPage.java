package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchTrainingResourcesPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Training')]")
    WebElement training;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public SearchTrainingResourcesPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void searchTheTrainingResources(String s) throws InterruptedException {
        WebElement element = training;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("TrainingResource Page :", training);
        Thread.sleep(5000);
       /* sel.click("Search the TrainingResource:", search);
        Thread.sleep(1000);
        sel.enter("Enter the Training Resource",search,s);*/
        Thread.sleep(2000);
        sel.captureScreen();

    }
}
