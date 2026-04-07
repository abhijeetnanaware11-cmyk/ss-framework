package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import com.Skillsignal.automation.util.LogUtil;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class CreateProject {
    public WebDriver driver;
    SeleniumLib sel;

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


    @FindBy(xpath = "(//a[contains(text(),'Next')])[1]")
    WebElement next1;

    @FindBy(xpath = "(//a[contains(text(),'Submit')])[1]")
    WebElement submit;

    @FindBy(id = "search")
    WebElement search;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public CreateProject() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void addsite(String name, String sdate, String edate, String add1, String add2, String cityname, String statename, String zip, String active, String psurface, String pvalue, String searchvalue) throws InterruptedException {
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
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
        sel.click("Click Next : ", next1);
        Thread.sleep(5000);
     /* sel.click("Click Next : ", next1);
      //sel.click("Click Next : ", next1);
      sel.click("Click Next : ", submit);
      Thread.sleep(4000);
      sel.click("",search);
      Thread.sleep(5000);
      sel.enter("Enter project value  :", search,searchvalue);
      sel.captureScreen();
      Thread.sleep(5000);*/
        sel.click("Click Home : ", home);
    }
}




