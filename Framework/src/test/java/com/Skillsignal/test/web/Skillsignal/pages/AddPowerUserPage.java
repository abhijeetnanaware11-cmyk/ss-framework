package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddPowerUserPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Power')]")
    WebElement Powerusers;
    @FindBy(xpath = "//button[contains(@id,'add-employer')]")
    WebElement addpower;
    @FindBy(xpath = "//input[contains(@id,'employerfirstname')]")
    WebElement first;
    @FindBy(xpath = "//input[contains(@id,'employerlastname')]")
    WebElement last;
    @FindBy(xpath = "//input[contains(@id,'employermobilenumber')]")
    WebElement mobile;
    @FindBy(xpath = "//input[contains(@id,'employeremail')]")
    WebElement mail;
    @FindBy(xpath = "//select[contains(@id,'employeraccess')]")
    WebElement access;
    @FindBy(xpath = "//option[contains(text(),'Secondary')]")
    WebElement accessli;
    @FindBy(xpath = "//span[contains(text(),'Select Role')]")
    WebElement role;
    @FindBy(xpath = "//li[contains(text(),'Account Executive')]")
    WebElement roleli;
    @FindBy(xpath = "//input[contains(@id,'all_project')]")
    WebElement allproject;
    @FindBy(xpath = "//button[contains(@id,'employerbutton')]")
    WebElement addpoweruser;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'delete-employer m-1')]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public  AddPowerUserPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
   public void addPowerUser(String fn,String ln,String mn,String ma) throws InterruptedException {
       WebElement element = Powerusers;
       Actions actions = new Actions(driver);
       actions.moveToElement(element);
       actions.perform();
       Thread.sleep(4000);
      sel.click("Power users Page :", Powerusers);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Add Power User",addpower);
       Thread.sleep(4000);
       sel.click("Click on First Name ", first);
       Thread.sleep(4000);
       sel.enter("Enter First name ",first,fn);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Last Name ", last);
       Thread.sleep(4000);
       sel.enter("Enter First name ",last,ln);
       Thread.sleep(2000);
       sel.click("Click on Mobile Number ", mobile);
       Thread.sleep(4000);
       sel.enter("Enter First name ",mobile,mn);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Mail ", mail);
       Thread.sleep(4000);
       sel.enter("Enter First name ",mail,ma);
       Thread.sleep(2000);
       sel.click("",access);
       Thread.sleep(4000);
       Thread.sleep(1000);
       sel.click("",accessli); Thread.sleep(5000);
       sel.click("Click on Role ", role);
       Thread.sleep(4000);
       sel.click("Click on Role list ", roleli);
       Thread.sleep(2000);
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("arguments[0].scrollIntoView();", allproject);
       js.executeScript("arguments[0].click();", allproject);
       Thread.sleep(4000);
       js.executeScript("arguments[0].scrollIntoView();", addpoweruser);
       Thread.sleep(4000);
       js.executeScript("arguments[0].click();", addpoweruser);
       sel.captureScreen();
      // sel.click("",addpoweruser);
       Thread.sleep(4000);
       sel.click("Search the Power User Name",search);
       Thread.sleep(5000);
       sel.enter("Enter First name ",search,fn);
       Thread.sleep(5000);
       search.sendKeys(Keys.ENTER);
       Thread.sleep(4000);
       sel.click("Click on Delete Icon",delete);
       Thread.sleep(4000);
       sel.click("Click on Delete Icon",yes);
       Thread.sleep(5000);
       sel.click("Home",home);
   }

}
