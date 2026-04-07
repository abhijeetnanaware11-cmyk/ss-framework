package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeactivateWorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//a[contains(text(),'Workers')]")
    WebElement archivedworkers;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-ban')])[1]")
    WebElement deactivate;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[1]")
    WebElement activate;
    @FindBy(xpath = "(//button[contains(text(),'Yes')])")
    WebElement yes;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DeactivateWorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void deactivateWorkers() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
       /* sel.click("Archieved Workers Page :", archivedworkers);
        Thread.sleep(2000);*/
        sel.click("Reactivate Workers :", deactivate);
        Thread.sleep(2000);
        sel.click("Click on Yes :", yes);
        Thread.sleep(5000);
        Thread.sleep(5000);
        sel.click("Archieved Workers Page :", archivedworkers);
        Thread.sleep(5000);
        Thread.sleep(5000);
        Thread.sleep(5000);
        sel.click("Reactivate Workers :", activate);
        Thread.sleep(2000);
        sel.click("Reactivate Workers :", yes);
        Thread.sleep(5000);

    }
}
