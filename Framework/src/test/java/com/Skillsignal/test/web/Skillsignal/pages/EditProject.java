package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EditProject {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Projects / Sites')]")
    WebElement projectsite;

    @FindBy(id = "addSiteNameId")
    WebElement sitename;
    @FindBy(id = "search")
    WebElement search;

    @FindBy(xpath = "(//i[contains(@class,'fa fa-ellipsis-v')])[last()]")
    WebElement moreoption;
    @FindBy(xpath = "(//p[contains(text(),'Edit Site')])[last()]")
    WebElement editsite;

    @FindBy(id = "editSiteAdd1Id")
    WebElement editsiteadd;

    @FindBy(xpath = "(//a[contains(text(),'Save & Close')])")
    WebElement saveclose;

    @FindBy(xpath = "(//button[contains(text(),'Yes')])")
    WebElement yes;

    public EditProject() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void EditProject(String addres) throws InterruptedException {
        sel.click("Project Site :" ,projectsite);
        Thread.sleep(2000);
       /* JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", moreoption);
        sel.click("",moreoption);
        Thread.sleep(3000);
       js.executeScript("arguments[0].scrollIntoView();", editsite);
       Thread.sleep(3000);
        sel.click("", editsite);
       // sel.click("", editsite);
        Thread.sleep(2000);
        sel.click("",editsiteadd);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[contains(@id,'editSiteAdd1Id')]")).clear();
        sel.enter("",editsiteadd,addres);
        Thread.sleep(2000);
        sel.click("save and close",saveclose);
        Thread.sleep(2000);
        sel.captureScreen();
        js.executeScript("arguments[0].click();", yes        );*/

        //sel.click("Yes",yes);

    }
}
