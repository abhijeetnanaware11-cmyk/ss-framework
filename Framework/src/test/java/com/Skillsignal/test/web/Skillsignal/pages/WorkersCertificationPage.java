package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WorkersCertificationPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "(//span[contains(@role,'combobox')])[2]")
    WebElement certi;
    @FindBy(xpath = "//li[contains(@class,'select2-results__option')][1]")
    WebElement all;
    @FindBy(xpath = "//input[contains(@id,'wor-subs-checkb-id')]")
    WebElement subs;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public WorkersCertificationPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickCertification() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(5000);
        sel.click("Certification:", certi);
        Thread.sleep(5000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", all);
        js.executeScript("arguments[0].click();", all);
      //sel.click("Click on Option :", all);
        Thread.sleep(5000);
        sel.click("Certification:", subs);
        Thread.sleep(5000);
        sel.click("Certification:", subs);
        Thread.sleep(5000);
        sel.click("Home",home);
    }
}
