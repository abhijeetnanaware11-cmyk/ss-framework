package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import com.Skillsignal.automation.util.LogUtil;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
        Thread.sleep(2000);
        setDateById("addSiteStrtDtId", sdate);
        Thread.sleep(1000);
        setDateById("addSiteEndDtId", edate);
        Thread.sleep(1000);
        sel.enter("Enter Address1  :", address, add1);
        Thread.sleep(1000);
        sel.enter("Enter Address2  :", address2, add2);
        Thread.sleep(1000);
        setInputById("addSiteCityId", cityname);
        Thread.sleep(500);
        setInputById("addSiteZipCodeId", zip);
        Thread.sleep(500);
        setInputById("addSiteIsActId", "Yes");
        Thread.sleep(500);
        setInputById("addSiteprojectSurface", psurface);
        Thread.sleep(500);
        setInputById("addSiteprojectValue", pvalue);
        Thread.sleep(1000);
        jsClick(next1);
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

    private void setDateById(String id, String value) {
        setInputById(id, value == null ? "" : value.replace('.', '/'));
    }

    private void setInputById(String id, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "var e=document.getElementById(arguments[0]);"
                        + "if(!e){return;}"
                        + "e.scrollIntoView({block:'center'});"
                        + "e.removeAttribute('readonly');"
                        + "e.removeAttribute('disabled');"
                        + "if(e.tagName==='SELECT'){"
                        + "  var v=arguments[1]||'';"
                        + "  for(var i=0;i<e.options.length;i++){"
                        + "    if((e.options[i].text||'').indexOf(v)>=0 || e.options[i].value==v){ e.selectedIndex=i; break; }"
                        + "  }"
                        + "} else { e.value=arguments[1]; }"
                        + "e.dispatchEvent(new Event('input',{bubbles:true}));"
                        + "e.dispatchEvent(new Event('change',{bubbles:true}));"
                        + "if(window.jQuery){ jQuery(e).trigger('change'); }",
                id, value);
    }

    private void jsClick(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", el);
    }
}




