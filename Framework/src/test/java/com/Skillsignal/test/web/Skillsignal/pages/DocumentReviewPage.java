package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DocumentReviewPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Documents Review')]")
    WebElement documents;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-eye')])[1]")
    WebElement viewdocuments;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[1]")
    WebElement close;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-edit')])[1]")
    WebElement edit;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DocumentReviewPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnDocuments() throws InterruptedException {
        sel.click("Repots Page :", documents);
        Thread.sleep(2000);
        verifyDocumentsReviewPage();
       /* sel.click("View Documents Page :", viewdocuments);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Close :", close);
        Thread.sleep(2000);
        sel.click("Edit Documents :", edit);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Close Edit Documents popup :", close);
        Thread.sleep(2000);*/
        sel.click("Click on Home",home);

    }

    public void verifyDocumentsReviewPage() throws InterruptedException {
      /*  String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/documentsReview" );
        sel.captureScreen();*/
    }
}
