package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateUserInPeople {
    public WebDriver driver;
    SeleniumLib sel;
    CreateProject cp = new CreateProject();
    AddUserPage adpage = new AddUserPage();

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Projects / Sites')]")
    WebElement projectsite;

    @FindBy(xpath = "//button[contains(text(),'ADD SITE')]")
    WebElement addsite;


    @FindBy(id = "addSiteNameId")
    WebElement sitename;


    @FindBy(id = "addSiteStrtDtId")
    WebElement startdate;


    @FindBy(id = "addSiteEndDtId")
    WebElement enddate;

    @FindBy(xpath = "(//td[contains(text(),'28')])[last()]")
    WebElement end;

    @FindBy(id = "addSiteAdd1Id")
    WebElement address;

    @FindBy(id = "addSiteAdd2Id")
    WebElement address2;

    @FindBy(id = "addSiteCityId")
    WebElement city;

    @FindBy(id = "addSiteStateId")
    WebElement state;

    @FindBy(id = "addSiteZipCodeId")
    WebElement zipcode;

    @FindBy(id = "addSiteIsActId")
    WebElement isactive;

    @FindBy(xpath = "(//option[contains(text(),'Yes')])[1]")
    WebElement is;

    @FindBy(id = "addSiteinternalProjectId")
    WebElement projectid;

    @FindBy(id = "addSiteprojectSurface")
    WebElement surface;

    @FindBy(id = "addSiteprojectValue")
    WebElement value;


    @FindBy(xpath = "//label[contains(@for,'addSitehoistOnSiteFlag-ping')]")
    WebElement hoist;

    @FindBy(xpath = "//input[contains(@placeholder,'Select Name')]")
    WebElement hoisttxt;

    @FindBy(xpath = "//li[contains(text(),'--- Select People ---')]/following-sibling::li")
    WebElement list;

    @FindBy(xpath = "//input[contains(@id,'hoist-start-1')]")
    WebElement hoststart;

    @FindBy(xpath = "//input[contains(@id,'hoist-end-1')]")
    WebElement hostend;

    @FindBy(xpath = "(//i[contains(@class,'fa fa-plus')])[1]")
    WebElement plus;

    @FindBy(xpath = "(//a[contains(text(),'Next')])[1]")
    WebElement next1;

    @FindBy(xpath = "(//a[contains(text(),'Submit')])[1]")
    WebElement submit;

    @FindBy(id = "search")
    WebElement search;

    @FindBy(xpath = "//button[contains(@id,'addSiteKeyPplBtnId')]")
    WebElement add;

    @FindBy(xpath = "//input[contains(@id,'addcompetentpersonmobilenumber')]")
    WebElement mobile;


    @FindBy(xpath = "//button[contains(text(),'OK')]")
    WebElement ok;

    @FindBy(xpath = "//input[contains(@id,'searchCompetantPerson1')]")
    WebElement searchuser;

    @FindBy(xpath = "//span[contains(@id,'select2-addcompetentpersonemployername-container')]")
    WebElement selectemployee;

    @FindBy(xpath = "//li[contains(text(),'--- Select Employer ---')]//following-sibling::li[1]")
    WebElement li;

    @FindBy(xpath = "//select[contains(@id,'addcompetentpersonrole')]")
    WebElement role;

    @FindBy(xpath = "(//select[contains(@id,'addcompetentpersonrole')]//following-sibling::option)[1]")
    WebElement roleli;

    @FindBy(xpath = "(//input[contains(@id,'addcompetentpersonemail')])[1]")
    WebElement email;

    @FindBy(xpath = "(//label[contains(@for,'ssidAccess')])[28]")
    WebElement supervisor;

    @FindBy(xpath = "(//button[contains(text(),'Add')])[8]")
    WebElement adduser;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    @FindBy(xpath = "//input[contains(@id,'AddSiteclkInBroadcast')]")
    WebElement brocast;

    public CreateUserInPeople() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void addsite(String name,String sdate,String edate,String add1, String add2, String cityname,String statename, String zip, String active,String psurface, String pvalue ,String searchvalue) throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(5000);
        sel.click("Add Site", addsite);
        Thread.sleep(5000);
        sel.enter("Enter SiteName  :", sitename, name);
        Thread.sleep(5000);
        sel.enter("Enter StartDate  :", startdate, sdate);
        Thread.sleep(5000);
        sel.click("Click", startdate);
        Thread.sleep(5000);
        Thread.sleep(1000);
        sel.click("Click", enddate);
        Thread.sleep(5000);
        sel.click("Click end date", end);
        Thread.sleep(5000);
        // sel.enter("",enddate,edate);
        Thread.sleep(1000);
        sel.enter("Enter Address1  :", address, add1);
        Thread.sleep(5000);
        sel.enter("Enter Address2  :", address2, add2);
        Thread.sleep(5000);
        sel.click("", city);
        sel.enter("Enter CityName  :", city, cityname);
        Thread.sleep(5000);
        // sel.click("",state);
        //sel.enter("Enter State  :", state ,statename);
        Thread.sleep(1000);
        sel.enter("Enter zipcode  :", zipcode, zip);
        Thread.sleep(5000);
        sel.click("", isactive);
        sel.click(" ", is);
        //sel.enter("Enter Active Status  :", isactive ,active);
        Thread.sleep(1000);
        sel.enter("Enter Project surface  :", surface, psurface);
        Thread.sleep(5000);
        sel.enter("Enter project value  :", value, pvalue);
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
        sel.click("Add :", add);
        Thread.sleep(5000);
        sel.click("Mobile Number :", mobile);
        Thread.sleep(5000);
        sel.enter("Enter Mobile number",mobile,"3489834892");
        Thread.sleep(5000);/*
        sel.click("First Name :", firstname);
        Thread.sleep(5000);
        sel.enter("Enter First name",firstname,"Zam");
        Thread.sleep(5000);
        sel.click("Last Name :", lastname);
        Thread.sleep(5000);
        sel.enter("Enter Last name",lastname,"Zig");
        Thread.sleep(5000);
        sel.click("Select Employee :", selectemployee);
        Thread.sleep(5000);
        sel.click("Select List of :", li);
        Thread.sleep(5000);
        sel.click("Role :", role);
        Thread.sleep(5000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", roleli);
        js.executeScript("arguments[0].click();", roleli);
        // sel.click("Select List of role :", roleli);
        Thread.sleep(5000);
        sel.click("Click on Email :", email);
        Thread.sleep(5000);
        sel.enter("Enter Email ID",email,"zam@gmail.com");
        Thread.sleep(5000);
        //  sel.click("Click on Toggle :", supervisor);
        Thread.sleep(5000);*/
        sel.click("Click on Add Button",adduser);
        Thread.sleep(5000);
        sel.click("Click ok button",ok);
        Thread.sleep(5000);
    }

    public void searchUser() throws InterruptedException {
        sel.click("Click Searc",searchuser);
        Thread.sleep(3000);
        sel.enter("",search,"3489834892");
        Thread.sleep(3000);
    }

    public void boardCase() throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(5000);
        sel.click("Add Site", addsite);
        Thread.sleep(5000);
        sel.enter("Enter SiteName  :", sitename, "KTS LTD ");
        Thread.sleep(5000);
        sel.enter("Enter StartDate  :", startdate, "11/06/2023");
        Thread.sleep(5000);
        sel.click("Click", startdate);
        Thread.sleep(5000);
        Thread.sleep(1000);
        sel.click("Click", enddate);
        Thread.sleep(5000);
        sel.click("Click end date", end);
        Thread.sleep(5000);
        // sel.enter("",enddate,edate);
        Thread.sleep(1000);
        sel.enter("Enter Address1  :", address, "22,North Street");
        Thread.sleep(5000);
        sel.enter("Enter Address2  :", address2, "West US");
        Thread.sleep(5000);
        sel.click("", city);
        sel.enter("Enter CityName  :", city, "california");
        Thread.sleep(5000);
        // sel.click("",state);
        //sel.enter("Enter State  :", state ,statename);
        Thread.sleep(1000);
        sel.enter("Enter zipcode  :", zipcode, "85001");
        Thread.sleep(5000);
        sel.click("", isactive);
        sel.click(" ", is);
        //sel.enter("Enter Active Status  :", isactive ,active);
        Thread.sleep(1000);
        sel.enter("Enter Project surface  :", surface, "10000");
        Thread.sleep(5000);
        sel.enter("Enter project value  :", value, "10000");
        Thread.sleep(4000);
        WebElement element = brocast ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click("Daily survey Change Request :", brocast);
        Thread.sleep(3000);
    }


    public void hoistOnSite() throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(5000);
        sel.click("Add Site", addsite);
        Thread.sleep(5000);
        WebElement element = hoist ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(5000);
        sel.click(" :", hoist);
        Thread.sleep(3000);
        sel.click("", hoisttxt);
        Thread.sleep(3000);
       // sel.enter("",hoisttxt,"Hoist SIte");
       /* sel.click("", list);
        Thread.sleep(3000);*/
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", hoststart);
        js.executeScript("arguments[0].click();", hoststart);
        sel.click("", hoststart);
        Thread.sleep(3000);
        sel.enter("",hoststart,"2");
        Thread.sleep(4000);
        sel.click("", hostend);
        Thread.sleep(3000);
        sel.enter("",hostend,"4");
        Thread.sleep(4000);
        sel.click("", plus);
        Thread.sleep(3000);
    }
}
