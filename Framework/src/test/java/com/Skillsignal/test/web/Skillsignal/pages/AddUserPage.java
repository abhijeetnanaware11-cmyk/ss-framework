package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddUserPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Projects / Sites')]")
    WebElement projectsite;

    @FindBy(xpath = "//a[contains(@class,'site_info')][1]")
    WebElement particularsite;

    @FindBy(xpath = "//i[contains(@class,'fa fa-edit')][1]")
    WebElement edit;

    @FindBy(xpath = "(//a[contains(text(),'Next')])[last()]")
    WebElement next1;

    @FindBy(xpath = "//button[contains(@id,'editSiteKeyPplBtnId')]/child::i")
    WebElement add;

    @FindBy(xpath = "//input[contains(@id,'addcompetentpersonmobilenumber')]")
    WebElement mobile;

    @FindBy(xpath = "//input[contains(@id,'addcompetentpersonfirstname')]")
    WebElement firstname;

    @FindBy(xpath = "//input[contains(@id,'addcompetentpersonlastname')]")
    WebElement lastname;

    @FindBy(xpath = "//span[contains(@id,'select2-addcompetentpersonemployername-container')]")
    WebElement selectemployee;

    @FindBy(xpath = "//li[contains(text(),'All County Solutions (Alias)')]")
    WebElement li;

    @FindBy(xpath = "//select[contains(@id,'addcompetentpersonrole')]")
    WebElement role;

    @FindBy(xpath = "(//option[contains(text(),'Account Executive')])[1]")
    WebElement roleli;

    @FindBy(xpath = "(//input[contains(@id,'addcompetentpersonemail')])[1]")
    WebElement email;

    @FindBy(xpath = "(//label[contains(@for,'ssidAccess')])[28]")
    WebElement supervisor;

    @FindBy(xpath = "(//button[contains(text(),'Add')])[8]")
    WebElement adduser;

    public AddUserPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void addUser(String mn,String fn,String ln,String mail) throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(3000);
        sel.click("Particular Site :", particularsite);
        Thread.sleep(2000);
        sel.click("Edit :", edit);
        Thread.sleep(2000);
        sel.click("Next :", next1);
        Thread.sleep(2000);
        sel.click("Next :", next1);
        Thread.sleep(3000);
        sel.click("Add :", add);
        Thread.sleep(3000);
        sel.click("Mobile Number :", mobile);
        Thread.sleep(3000);
        sel.enter("Enter Mobile number",mobile,mn);
        Thread.sleep(3000);
        /*sel.click("First Name :", firstname);
        Thread.sleep(3000);
        sel.enter("Enter First name",firstname,fn);
        Thread.sleep(3000);
        sel.click("Last Name :", lastname);
        Thread.sleep(1000);
        sel.enter("Enter Last name",lastname,ln);
        Thread.sleep(3000);*/
       /* sel.click("Select Employee :", selectemployee);
        Thread.sleep(3000);
        sel.click("Select List of :", li);
        Thread.sleep(3000);
        sel.click("Role :", role);
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", roleli);
        js.executeScript("arguments[0].click();", roleli);
       // sel.click("Select List of role :", roleli);
        Thread.sleep(1000);
        sel.click("Click on Email :", email);
        Thread.sleep(1000);
        sel.enter("Enter Email ID",email,mail);
        Thread.sleep(1000);
        sel.click("Click on Toggle :", supervisor);
        Thread.sleep(1000);
        sel.click("Click on Add Button",adduser);*/
        Thread.sleep(1000);
        sel.click("Click on Add Button",adduser);
    }
}
