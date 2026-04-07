package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BuilderAndLibraryPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Form')]")
    WebElement builder;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public BuilderAndLibraryPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void builderAndLibraryPage() throws InterruptedException {
        sel.click("BuilderAndLibrary Page :", builder);
        Thread.sleep(5000);
    }

    public void verifyBuilderAndLibraryPage() throws InterruptedException {
       /* String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/library_module" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(5000);*/
    }


    public void search() throws InterruptedException {
        builderAndLibraryPage();
        sel.click("",search);
        Thread.sleep(5000);
        sel.enter("",search,"CTV");

    }
}

