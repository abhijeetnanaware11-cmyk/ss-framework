package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubContractorsPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Subcontractors')]")
    WebElement subcontractpage;

        @FindBy(xpath = "//span[contains(text(),'--- Select Project ---')]")
    WebElement selectreports;

    @FindBy(xpath = "//input[@type='search']")
    WebElement search;

    @FindBy(xpath = "(//i[contains(@aria-label,'Archive')])[1]")
    WebElement archive;

    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;

    @FindBy(xpath = "//ul[contains(@class,'select2-results__options')]//li[1]")
    WebElement list;

    @FindBy(xpath = "//button[contains(@id,'SubsBtnId')]")
    WebElement add;

    @FindBy(xpath = "//span[contains(text(),'Select sub')]")
    WebElement selectsub;

    @FindBy(xpath = "//button[contains(text(),'Create New Subcontractor')]")
    WebElement createsub;

    @FindBy(xpath = "//input[contains(@id,'addsubsemployernamee')]")
    WebElement companyname;

    @FindBy(xpath = "//input[contains(@id,'addsubsdoblicence')]")
    WebElement doblicence;

    @FindBy(xpath = "//input[contains(@id,'addsubsissueddate')]")
    WebElement issueddate;

    @FindBy(xpath = "//input[contains(@id,'addsubsexpirydate')]")
    WebElement expirtydate;

    @FindBy(xpath = "//input[contains(@id,'addsubsaddress1')]")
    WebElement address1;

    @FindBy(xpath = "//input[contains(@id,'addsubsaddress2')]")
    WebElement address2;

    @FindBy(xpath = "//input[contains(@id,'addsubscity')]")
    WebElement city;

    @FindBy(xpath = "//select[contains(@id,'addsubsstate')]")
    WebElement state;

    @FindBy(xpath = "//input[@type='search']")
    WebElement statesearch;

    @FindBy(xpath = "//option[contains(@value,'AL')]")
    WebElement li;

    @FindBy(xpath = "//input[contains(@id,'addsubszipCode')]")
    WebElement zip;

    @FindBy(xpath = "//input[contains(@id,'addsusbsWomMinor')]")
    WebElement checkbox;

    @FindBy(xpath = "//button[contains(@id,'addsubsbutton')]")
    WebElement addsub;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;


    public SubContractorsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void createSubContract(String site, String cname, String dol, String issue, String expd, String add1, String add2, String cit, String stat,String z) throws InterruptedException {
        sel.click("Reports Page :", subcontractpage);
        Thread.sleep(5000);
        sel.click("Reports Page :", selectreports);
        Thread.sleep(5000);
        //sel.enter("Enter Site", search, site);
        sel.click("",search);
        Thread.sleep(5000);
        sel.enter("Enter Site", search, "Warner Site");
        Thread.sleep(4000);
        search.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
      //  sel.click("Reports Page :", list);
        Thread.sleep(2000);
        sel.click(" :", add);
        Thread.sleep(5000);
        sel.click(" :", createsub);
        Thread.sleep(2000);
        sel.click("Company :", companyname);
        Thread.sleep(2000);
        sel.enter("Enter Company", companyname, cname);
        Thread.sleep(2000);
        sel.click("DOB Licence :", doblicence);
        sel.enter("Enter DOB Licence", doblicence, dol);
        Thread.sleep(2000);
        sel.click("Issued Date :", issueddate);
        sel.enter("Enter Issued Date", issueddate, issue);
        Thread.sleep(2000);
        sel.click("Expiry Date :", expirtydate);
        sel.enter("Enter DOB Licence", expirtydate, expd);
        Thread.sleep(2000);
        sel.click("Address 1 :", address1);
        sel.enter("Address 1 :", address1, add1);
        Thread.sleep(2000);
        sel.click("Address 2 :", address2);
        sel.enter("Address 2 :", address2, add2);
        Thread.sleep(2000);
        sel.click("City :", city);
        sel.enter("City :", city, cit);
        Thread.sleep(2000);
        sel.click("State :", state);
       // sel.click("Search",statesearch);
       // sel.enter("State :", statesearch, stat);
        sel.click("state",li);
        Thread.sleep(2000);
        sel.click("Zip Code :", zip);
        sel.enter("Zip Code :", zip, z);
        Thread.sleep(2000);
        sel.click("Check on",checkbox);
        Thread.sleep(2000);
        sel.click("Add Sub",addsub);
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Report Type", home);
    }


    public void archiveSubclients() throws InterruptedException {
        sel.click("Reports Page :", subcontractpage);
        Thread.sleep(5000);
        sel.click("Reports Page :", selectreports);
        Thread.sleep(5000);
        // sel.enter("Enter Site", search, site);
        sel.click("",search);
        Thread.sleep(5000);
        sel.enter("Enter Site", search, "Warner Site");
        Thread.sleep(4000);
        search.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
        sel.click("",archive);

    }
    public void addMore() throws InterruptedException {
        sel.click("Reports Page :", subcontractpage);
        Thread.sleep(5000);
        sel.click("Reports Page :", selectreports);
        Thread.sleep(5000);
        /*sel.enter("",selectreports,"Warner Site");
        // sel.enter("Enter Site", search, site);
        sel.click("",search);
        Thread.sleep(5000);
        sel.enter("Enter Site", search, "KTS LTD");
        Thread.sleep(4000);
        search.sendKeys(Keys.ENTER);
        sel.click("",add);*/
    }

}
