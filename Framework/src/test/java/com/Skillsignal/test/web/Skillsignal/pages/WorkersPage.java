package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import com.Skillsignal.automation.util.LogUtil;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class WorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;
    @FindBy(xpath = "//span[contains(text(),'Add more')]")
    WebElement addmore;
    @FindBy(xpath = "(//input[contains(@name,'mobile-num')])[1]")
    WebElement mobile;
    @FindBy(xpath = "//button[contains(@id,'worInfoOKBtn')]")
    WebElement ok;
    @FindBy(xpath = "(//input[contains(@name,'first-name')])[1]")
    WebElement firstname;
    @FindBy(xpath = "(//input[contains(@name,'last-name')])[1]")
    WebElement lastname;
    @FindBy(xpath = "(//input[contains(@name,'email')])[1]")
    WebElement email;
    @FindBy(xpath = "(//select[contains(@class,'form-control')])[4]")
    WebElement gender;
    @FindBy(xpath = "(//option[contains(text(),'Male')])[1]")
    WebElement genderli;
    @FindBy(xpath = "(//input[contains(@class,'form-control onlyNumberCls')])[2]")
    WebElement zipcode;
    @FindBy(xpath = "//span[contains(@id,'select2-wor-site-container')]")
    WebElement assignedsite;
    @FindBy(xpath = "//input[contains(@type,'search')]")
    WebElement siteli;
    @FindBy(xpath = "(//span[contains(text(),'Select trade')])[1]")
    WebElement trade;
    @FindBy(xpath = "(//li[contains(text(),'Boilermaker')])[1]")
    WebElement tradeli;
    @FindBy(xpath = "(//select[contains(@id,'wor-isDisabled')])[1]")
    WebElement isdisabled;
    @FindBy(xpath = "(//select[contains(@id,'wor-isDisabled')]/child::option[contains(text(),'Yes')])[1]")
    WebElement yes;
    @FindBy(xpath = "//span[contains(text(),'--- Select ethnicity ---')][1]")
    WebElement ethnicity;
    @FindBy(xpath = "//li[contains(text(),'Asian')][1]")
    WebElement ethnicityli;
    @FindBy(xpath = "(//span[contains(@class,'select2-selection select2-selection--single')])[8]")
    WebElement classification;
    @FindBy(xpath = "(//li[contains(text(),'Apprentice 1 yr experience')])[1]")
    WebElement classificationli;
    @FindBy(xpath = "(//button[contains(text(),'Next')])[1]")
    WebElement next;



    public WorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickOnWorkers() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);

    }
    public void verifyWorkersPage() throws InterruptedException {
       /* String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/workers" );
        sel.captureScreen();
     //   sel.click("Reports Page :", home);
            Thread.sleep(2000);*/
        }

        public void addWorkers(String mn,String fn,String ln,String em,String zc) throws InterruptedException {
       sel.click("Click on Add Workers",addmore);
       Thread.sleep(1000);
       sel.click("Click on Mobile number",mobile);
       sel.enter("Enter Mobile Number",mobile,mn);
       Thread.sleep(3000);
      // sel.click("",ok);
            sel.click("Click on First name",firstname);
         /*   sel.enter("Enter Mobile Number",firstname,fn);
            Thread.sleep(3000);
            sel.click("Click on Mobile number",lastname);
            sel.enter("Enter Mobile Number",lastname,ln);
            Thread.sleep(3000);
            sel.click("Click on Email",email);
            sel.enter("Enter Mobile Number",email,em);
             Thread.sleep(3000);
            sel.click("Click on Gender",gender);
            Thread.sleep(3000);
            sel.click("Click on Genderlist",genderli);
            Thread.sleep(1000);
            sel.click("Click on zipcode",zipcode);
            Thread.sleep(1000);
            sel.enter("Enter Zip code",zipcode,zc);
            Thread.sleep(1000);
            sel.click("Click on Assigned Code",assignedsite);
            Thread.sleep(1000);
            sel.click("",siteli);
            Thread.sleep(2000);
            sel.enter("Click on Assigned CodeList",siteli,"warner Site");
            Thread.sleep(1000);
            siteli.sendKeys(Keys.ENTER);
            Thread.sleep(1000);
            sel.click("Click on Trade",trade);
            Thread.sleep(1000);
            sel.click("Click on Trade List",tradeli);
            Thread.sleep(1000);
            sel.click("Click on Disabled",isdisabled);
            Thread.sleep(1000);
            sel.click("Click on Disabled list",yes);
            Thread.sleep(1000);
            sel.click("Click on Ethnicity",ethnicity);
            Thread.sleep(1000);
            sel.click("Click on Ethnicity list",ethnicityli);
            Thread.sleep(1000);
            sel.click("Click on Classification",classification);
            Thread.sleep(1000);
            sel.click("Click on Classification List",classificationli);
            Thread.sleep(1000);
            sel.click("Click on Next",next);*/
         }



}



