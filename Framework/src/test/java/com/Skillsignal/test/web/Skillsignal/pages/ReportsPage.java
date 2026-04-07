package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ReportsPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Reports')]")
    WebElement reportspage;

    @FindBy(xpath = "//span[contains(text(),'- Select Report Type -')]")
    WebElement selectreports;

    @FindBy(xpath = "//span//li[contains(text(),'All Projects Report')]")
    WebElement allreports;


    @FindBy(xpath = "//button[contains(@id,'genReportBtnId')]")
    WebElement generate;

    @FindBy(xpath = "//span[contains(text(),' View Reports ')]")
    WebElement viewreports;

    @FindBy(xpath = "//button[contains(text(),'Download')]")
    WebElement download;

    @FindBy(xpath = "(//div//p[contains(text(),'Download Excel')])[last()]")
    WebElement dexcel;

    @FindBy(xpath = "//a[contains(text(),'Go to generated reports history')]")
    WebElement back;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ReportsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickReports() throws InterruptedException {
        sel.click("Reports Page :" ,reportspage);
        Thread.sleep(2000);
        sel.click("Reports Page :" ,selectreports);
        Thread.sleep(2000);
        sel.click("Report Type", allreports);
        Thread.sleep(2000);
        sel.click("Report Type", generate);
        Thread.sleep(3000);
        sel.captureScreen();
        sel.click("Report Type", viewreports);
        Thread.sleep(2000);
        sel.click("Report Type", download);
        Thread.sleep(6000);
        /*sel.click("Report Type", dexcel);
        Thread.sleep(2000);
        sel.click("Report Type", back);
        Thread.sleep(2000);*/
        sel.captureScreen();
        sel.click("Report Type", home);
    }

}
