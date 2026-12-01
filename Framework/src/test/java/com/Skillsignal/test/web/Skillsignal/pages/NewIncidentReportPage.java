
package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import gherkin.lexer.Th;
import org.apache.poi.ss.formula.functions.T;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;

public class NewIncidentReportPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Incident')]")
    WebElement incident;
    @FindBy(xpath = "//a[contains(@class,'button')][1]")
    WebElement newincident;
    @FindBy(xpath = "//input[contains(@name,'newincidentreport')][1]")
    WebElement injury;

    //near miss
    @FindBy(xpath = "//label[contains(text(),'NEAR MISS')]")
    WebElement near;
    @FindBy(xpath = "//button[contains(text(),'Next')][1]")
    WebElement next;
    @FindBy(xpath = "//div[contains(text(),' NEAR MISS DETAILS ')]")
    WebElement neardetails;
    @FindBy(xpath = "//textarea[contains(@placeholder,'Near Miss Description*')]")
    WebElement descrip;
    @FindBy(xpath = "//input[contains(@placeholder,'Report Completed By*')]")
    WebElement reports;
    @FindBy(xpath = "(//input[contains(@placeholder,'Mobile Number*')])[1]")
    WebElement mb1;
    @FindBy(xpath = "(//input[contains(@placeholder,'Mobile Number*')])[2]")
    WebElement mb2;
    @FindBy(xpath = "//input[contains(@id,'incidentoccurred')]")


    WebElement occured;
    @FindBy(xpath = "//input[contains(@id,'workermobilenumber')]")
    WebElement workmobile;
    @FindBy(xpath = "//input[contains(@placeholder,'Time Worker Begin Work*')]")
    WebElement tm;
    @FindBy(xpath = "(//button[contains(@aria-controls,'documentattachment')])")
    WebElement attacheddoc;
    @FindBy(xpath = "(//button[contains(@class,'ms-3 button4 documentattachment')])")
    WebElement upload;
    @FindBy(xpath = "(//textarea[contains(@placeholder,'Description*')])[2]")
    WebElement docdescript;
    @FindBy(xpath = "(//a[contains(@class,'ms-3 button4 uploaddocument-document-attachment')])")
    WebElement upload2;



    //injury
    @FindBy(xpath = "//div[contains(text(),' FIELD INFORMATION ')]")
    WebElement field;
    @FindBy(xpath = "//span[contains(text(),'Entity*')]")
    WebElement entity;
    @FindBy(xpath = "//input[contains(@type,'search')]")
    WebElement search;
    @FindBy(xpath = "(//li[contains(@role,'treeitem')])[1]")
    WebElement searchli;
    @FindBy(xpath = "//span[contains(text(),'Project Name*')]")
    WebElement projectname;
    @FindBy(xpath = "//li[contains(@role,'treeitem')][1]")
    WebElement projectli;
    @FindBy(id = "incidentlocation")
    WebElement location;
    @FindBy(id = "incidentdescription")
    WebElement description;
    @FindBy(xpath = "//input[contains(@id,'incidentdate')]")
    WebElement date;
    @FindBy(xpath = "//td[contains(text(),'13')]")
    WebElement dateli;
    @FindBy(id = "incidenttime")
    WebElement time;
    @FindBy(xpath = "(//li[contains(@class,'ui-menu-item')])[1]")
    WebElement timeli;
    @FindBy(xpath = "(//select[contains(@id,'timezone')])[1]")
    WebElement timezone;
    @FindBy(xpath = "(//option[contains(text(),' CST ')])[1]")
    WebElement timezoneli;
    @FindBy(xpath = "(//select[contains(@id,'indooroutdoor')])[1]")
    WebElement indoor;
    @FindBy(xpath = "//option[contains(text(),'Indoor ')]")
    WebElement indoorli;
    @FindBy(xpath = "//input[contains(@id,'reportcompletedby')]")
    WebElement report;
    @FindBy(xpath = "//input[contains(@id,'reportmobilenumber')]")
    WebElement mobile;
    @FindBy(xpath = "//input[contains(@id,'reportemailid')]")
    WebElement mail;
    @FindBy(xpath = "//input[contains(@id,'superintendentmobilenumber')]")
    WebElement supermobile;
    @FindBy(xpath = "//input[contains(@id,'superintendentemailid')]")
    WebElement supermail;
    @FindBy(xpath = "//input[contains(@id,'superintendentforeman')]")
    WebElement superintendent;
    @FindBy(xpath = "//input[contains(@id,'datereported')]")
    WebElement datereported;
    @FindBy(xpath = "//button[contains(text(),'SUBMIT FOR VERIFICATION')]")
    WebElement submit;


    //Workers

    @FindBy(xpath = "//div[contains(text(),' WORKER DETAILS ')]")
    WebElement workerdetails;


    @FindBy(id = "workertype")
    WebElement workertype;
    @FindBy(xpath = "//input[contains(@id,'workername')]")
    WebElement workername;
    @FindBy(xpath = "//input[contains(@id,'employer')]")
    WebElement employee;
    @FindBy(xpath = "//input[contains(@id,'workermobilenumber')]")
    WebElement workermobile;
    @FindBy(xpath = "//input[contains(@id,'workeremailid')]")
    WebElement workermail;
    @FindBy(xpath = "//select[contains(@id,'gender')]")
    WebElement gender;
    @FindBy(xpath = "//option[contains(text(),' Female ')]")
    WebElement genderli;
    @FindBy(xpath = "//input[contains(@id,'dateofbirth')]")
    WebElement dateworker;
    @FindBy(xpath = "//input[contains(@id,'dateofhire')]")
    WebElement dateofhire;
    @FindBy(xpath = "//input[contains(@id,'workertime')]")
    WebElement worktime;
    @FindBy(xpath = "//a[contains(@class,'ui-corner-all')][1]")
    WebElement worktmeli;
    @FindBy(xpath = "//input[contains(@placeholder,'Time*')]")
    WebElement ndate;
    @FindBy(xpath = "//input[contains(@id,'incidentoccurred')][1]")
    WebElement incidentoccured;
    @FindBy(xpath = "//textarea[contains(@id,'shiftdetails')][1]")
    WebElement shiftdetails;

    //INJURY
    @FindBy(xpath = "//div[contains(text(),' INJURY/ILLNESS DETAILS ')]")
    WebElement injurydropdown;
    @FindBy(xpath = "//span[contains(text(),'Classification*')][1]")
    WebElement classification;
    @FindBy(xpath = "(//ul[contains(@id,'select2-classification-results')]//following-sibling::li[1])[1]")
    WebElement classificationli;
    @FindBy(xpath = "//span[contains(text(),'Injury Type*')]")
    WebElement injurytype;
    @FindBy(xpath = "//li[contains(@role,'treeitem')][1]")
    WebElement injurytypeli;
    @FindBy(xpath = "//span[contains(text(),'Source of Injury/Illness')][1]")
    WebElement sourceinjury;
    @FindBy(xpath = "//li[contains(text(),' Environmental factors/weather ')][1]")
    WebElement sourceinjuryli;
    @FindBy(xpath = "//button[contains(@aria-controls,'injurylocations')]")
    WebElement injuryheader;
    @FindBy(xpath = "//*[@id=\"Ellipse_764\"]")
    WebElement injurylocation;
    @FindBy(xpath = "//select[contains(@class,'form-select frontinjury')]")
    WebElement injurylocationdd;
    @FindBy(xpath = "//select[contains(@class,'form-select frontinjury')]/option[2]")
    WebElement injurylocationddli;
    @FindBy(xpath = "//button[contains(@aria-controls,'medicaltreatment')]")
    WebElement medicaltreatment;

    //Attachement
    @FindBy(xpath = "(//button[contains(text(),'ATTACHED DOCUMENTS AND PHOTOS')])[1]")
    WebElement attach;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-upload')])[1]")
    WebElement finalupload;
    @FindBy(xpath = "(//textarea[contains(@placeholder,'Description*')])")
    WebElement finaldesc;
    @FindBy(xpath = "//a[contains(@class,'ms-3 button4 uploaddocument-document-attachment')]")
    WebElement descupload;
    @FindBy(xpath = "(//button[contains(text(),' Save ')])[6]")
    WebElement finalsave;
    @FindBy(xpath = "//select[contains(@id,'treatmentreceived')]")
    WebElement wasmedical;
    @FindBy(xpath = "//select[contains(@name,'treatmentreceived')]/option[contains(text(),'Yes')]")
    WebElement wasmedicaloption;

    //
    @FindBy(xpath = "//div[contains(text(),' RECORDABLE DETAILS ')]")
    WebElement recordable;
    @FindBy(xpath = "//select[contains(@id,'recordable')]")
    WebElement recodropdown;
    @FindBy(xpath = "//input[contains(@id,'backtowork')]")
    WebElement checkbox;




    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public NewIncidentReportPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    private void openAllSections() {
        ((JavascriptExecutor) driver).executeScript(
                "Array.from(document.querySelectorAll('button')).forEach(function(b){"
                        + "  var t=(b.textContent||'');"
                        + "  if(/OPEN ALL|FIELD INFORMATION|NEAR MISS DETAILS/i.test(t)){ b.click(); }"
                        + "});");
    }

    private void setInput(String id, String value) {
        WebElement el = driver.findElement(org.openqa.selenium.By.id(id));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});"
                        + "arguments[0].removeAttribute('readonly');"
                        + "arguments[0].value=arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));"
                        + "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                el, value);
    }

    private void selectContaining(String id, String text) {
        ((JavascriptExecutor) driver).executeScript(
                "var s=document.getElementById(arguments[0]);"
                        + "if(!s){return;}"
                        + "s.scrollIntoView({block:'center'});"
                        + "for(var i=0;i<s.options.length;i++){"
                        + "  if((s.options[i].text||'').indexOf(arguments[1])>=0){ s.selectedIndex=i; break; }"
                        + "}"
                        + "s.dispatchEvent(new Event('change',{bubbles:true}));",
                id, text);
    }

    private void jsClickById(String id) {
        ((JavascriptExecutor) driver).executeScript(
                "var e=document.getElementById(arguments[0]);"
                        + "if(e){ e.scrollIntoView({block:'center'}); e.click(); }",
                id);
    }

    private void selectFirstSelect2(WebElement dropdown) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", dropdown);
        Thread.sleep(1000);
        for (WebElement f : driver.findElements(By.cssSelector("input.select2-search__field"))) {
            if (f.isDisplayed()) {
                f.click();
                f.sendKeys(Keys.ENTER);
                Thread.sleep(800);
                break;
            }
        }
        for (WebElement o : driver.findElements(By.xpath(
                "//li[contains(@class,'select2-results__option') and not(contains(@class,'loading')) and not(contains(@class,'message'))]"))) {
            if (o.isDisplayed()) {
                js.executeScript("arguments[0].click();", o);
                Thread.sleep(500);
                return;
            }
        }
    }

    public void newIncidentReport() throws InterruptedException {
        sel.click("IncidentReportPage :", incident);
        Thread.sleep(2000);
        sel.click("Click on NewIncident Report :", newincident);
        Thread.sleep(2000);
        sel.click("Click on Injury :", injury);
        Thread.sleep(2000);
        sel.click("Click on Next :", next);
        Thread.sleep(2000);

    }
    public void verifyNewIncidentReportPage() throws InterruptedException {
        String URL = driver.getCurrentUrl();
        Assert.assertTrue("Incident injury URL: " + URL, URL.contains("/incidentInjury"));
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }

    public void addIncidentReport() throws InterruptedException, AWTException {
        newIncidentReport();
        Thread.sleep(4000);
        sel.click("",field);
        Thread.sleep(2000);
        selectFirstSelect2(entity);
        Thread.sleep(1000);
        selectFirstSelect2(projectname);
        Thread.sleep(2000);
        openAllSections();
        setInput("incidentlocation", "North");
        setInput("incidentdescription", "West bengal");
        setInput("incidentdate", java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy")));
        setInput("incidenttime", "10:00 AM");
        selectContaining("timezone", "CST");
        selectContaining("indooroutdoor", "Indoor");
        setInput("reportcompletedby", "TEST DATA");
        setInput("reportmobilenumber", "9876543210");
        setInput("reportemailid", "test123@gmail.com");
        setInput("superintendentforeman", "TEST SUPERINTENDENT");
        setInput("superintendentmobilenumber", "9876543210");
        setInput("superintendentemailid", "test123@gmail.com");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return (x.textContent||'').indexOf('SUBMIT FOR VERIFICATION')>=0;});"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(8000);
        //Worker
        WebElement element = workerdetails ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        Thread.sleep(3000);
        Thread.sleep(2000);
        sel.click("",workertype);
        Thread.sleep(2000);
        sel.enter("",workertype,"TEST TYPE");
        Thread.sleep(2000);
        sel.click("",workername);
        Thread.sleep(2000);
        sel.enter("",workername,"TEST Name");
        Thread.sleep(2000);
        sel.click("",employee);
        Thread.sleep(2000);
        sel.enter("",employee,"TEST Employee");
        Thread.sleep(2000);
        sel.click("",workermobile);
        Thread.sleep(2000);
        sel.enter("",workermobile,"9876543210");
        Thread.sleep(2000);
        sel.click("",workermail);
        Thread.sleep(2000);
        sel.enter("",workermail,"worker@gmail.com");
        Thread.sleep(2000);
        selectContaining("gender", "Female");
        setInput("dateofbirth", "03/29/1995");
        setInput("dateofhire", "10/29/2020");
        setInput("workertime", "08:00 AM");
        setInput("incidentoccurred", "To validate the field");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return (x.textContent||'').indexOf('SUBMIT FOR VERIFICATION')>=0;});"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(5000);
        //Injury
        Thread.sleep(3000);
        openAllSections();
        ((JavascriptExecutor) driver).executeScript(
                "var pick = function(id) {"
                        + "  var s = document.getElementById(id);"
                        + "  if (!s || s.options.length < 2) { return; }"
                        + "  s.selectedIndex = 1;"
                        + "  if (window.jQuery) { jQuery(s).val(s.options[1].value).trigger('change'); }"
                        + "  else { s.dispatchEvent(new Event('change', {bubbles:true})); }"
                        + "};"
                        + "pick('classification');"
                        + "pick('injurytype');"
                        + "pick('sourceofinjury');"
                        + "pick('treatmentreceived');");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return (x.textContent||'').indexOf('SUBMIT FOR VERIFICATION')>=0;});"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(3000);
        sel.captureScreen();
    }


    public void nearMiss() throws InterruptedException, AWTException {
        sel.click("IncidentReportPage :", incident);
        Thread.sleep(2000);
        sel.click("Click on NewIncident Report :", newincident);
        Thread.sleep(2000);
        sel.click("Click on Injury :", near);
        Thread.sleep(2000);
        sel.click("Click on Next :", next);
        Thread.sleep(5000);
        sel.click("",neardetails);
        Thread.sleep(2000);
        selectFirstSelect2(entity);
        Thread.sleep(1000);
        selectFirstSelect2(projectname);
        Thread.sleep(2000);
        openAllSections();
        setInput("incidentdate", java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("MM/dd/yyyy")));
        setInput("incidenttime", "10:00 AM");
        setInput("incidentlocation", "North");
        setInput("incidentdescription", "test description");
        setInput("reportcompletedby", "REPORTS");
        setInput("reportmobilenumber", "8967452310");
        setInput("superintendentforeman", "Test Data");
        setInput("superintendentmobilenumber", "9876543219");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return (x.textContent||'').indexOf('SUBMIT FOR VERIFICATION')>=0;});"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(5000);
//Worker Details
        sel.click("",workertype);
        Thread.sleep(2000);
        sel.enter("",workertype,"Testing Worker Type");
        Thread.sleep(2000);
        sel.click("",workername);
        Thread.sleep(2000);
        sel.enter("",workername,"Worker Name 1");
        Thread.sleep(2000);
        sel.click("",employee);
        Thread.sleep(2000);
        sel.enter("",employee,"Employee Name 1");
        Thread.sleep(2000);
        sel.click("",workermobile);
        Thread.sleep(2000);
        sel.enter("",workermobile,"9876543289");
        Thread.sleep(2000);
        selectContaining("gender", "Female");
        setInput("dateofbirth", "03/02/1995");
        setInput("workertime", "08:00 AM");
        setInput("incidentoccurred", "Testing");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return (x.textContent||'').indexOf('SUBMIT FOR VERIFICATION')>=0;});"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); }");
        Thread.sleep(5000);
        sel.captureScreen();
    }

}
