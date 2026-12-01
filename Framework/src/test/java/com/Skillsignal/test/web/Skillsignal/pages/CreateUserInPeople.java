package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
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
        openAddKeyPeople();
        Thread.sleep(2000);
        setInputById("addcompetentpersonmobilenumber", "3489834892");
        setInputById("addcompetentpersonfirstname", "Zam");
        setInputById("addcompetentpersonlastname", "Zig");
        setInputById("addcompetentpersonemail", "zam@gmail.com");
        Thread.sleep(1000);
        clickIfPresent("//button[contains(text(),'Add')]");
        Thread.sleep(1500);
        clickIfPresent("//button[contains(text(),'OK') or contains(text(),'Ok') or contains(text(),'Yes')]");
        Thread.sleep(1000);
    }

    private void openAddKeyPeople() throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < 8; i++) {
            Object visible = js.executeScript(
                    "var b=document.getElementById('addSiteKeyPplBtnId');"
                            + "if(!b){return false;}"
                            + "var r=b.getBoundingClientRect();"
                            + "var s=window.getComputedStyle(b);"
                            + "return s.display!=='none' && s.visibility!=='hidden' && r.width>0 && r.height>0;");
            if (Boolean.TRUE.equals(visible)) {
                js.executeScript(
                        "var b=document.getElementById('addSiteKeyPplBtnId');"
                                + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
                Thread.sleep(2000);
                return;
            }
            jsClick(next1);
            Thread.sleep(2000);
        }
        js.executeScript(
                "var b=document.getElementById('addSiteKeyPplBtnId');"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(2000);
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

    private void clickIfPresent(String xpath) {
        for (WebElement e : driver.findElements(By.xpath(xpath))) {
            try {
                if (e.isDisplayed()) {
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", e);
                    return;
                }
            } catch (Exception ignore) {
            }
        }
    }

    public void searchUser() throws InterruptedException {
        setInputById("searchCompetantPerson1", "3489834892");
        Thread.sleep(2000);
        setInputById("search", "3489834892");
        Thread.sleep(2000);
    }

    public void boardCase() throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(5000);
        sel.click("Add Site", addsite);
        Thread.sleep(5000);
        sel.enter("Enter SiteName  :", sitename, "KTS LTD ");
        Thread.sleep(2000);
        setDateById("addSiteStrtDtId", "11/06/2023");
        Thread.sleep(1000);
        setDateById("addSiteEndDtId", "11/28/2023");
        Thread.sleep(1000);
        sel.enter("Enter Address1  :", address, "22,North Street");
        Thread.sleep(1000);
        sel.enter("Enter Address2  :", address2, "West US");
        Thread.sleep(1000);
        setInputById("addSiteCityId", "california");
        Thread.sleep(500);
        setInputById("addSiteZipCodeId", "85001");
        Thread.sleep(500);
        setInputById("addSiteIsActId", "Yes");
        Thread.sleep(500);
        setInputById("addSiteprojectSurface", "10000");
        Thread.sleep(500);
        setInputById("addSiteprojectValue", "10000");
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
