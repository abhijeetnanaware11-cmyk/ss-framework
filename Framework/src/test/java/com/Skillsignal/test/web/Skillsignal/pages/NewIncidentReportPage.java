package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import gherkin.lexer.Th;
import org.apache.poi.ss.formula.functions.T;
import org.junit.Assert;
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
    @FindBy(xpath = "//input[contains(@placeholder,'Incident Location')]")
    WebElement location;
    @FindBy(xpath = "//input[contains(@placeholder,'Incident Description*')]")
    WebElement description;
    @FindBy(xpath = "//input[contains(@id,'incidentdate')]")
    WebElement date;
    @FindBy(xpath = "//td[contains(text(),'13')]")
    WebElement dateli;
    @FindBy(xpath = "//input[contains(@placeholder,'Incident Time*')]")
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
    @FindBy(xpath = "//input[contains(@id,'workertype')]")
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
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/incidentInjury" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }

    public void addIncidentReport() throws InterruptedException, AWTException {
        newIncidentReport();
        Thread.sleep(4000);
        sel.click("",field);
        Thread.sleep(2000);
        sel.click("",entity);
        Thread.sleep(2000);
        Thread.sleep(2000);
        sel.click("",search);
        Thread.sleep(2000);
        sel.click("",searchli);
        Thread.sleep(2000);
        sel.click("",projectname);
        Thread.sleep(2000);
        sel.click("",projectli);
        Thread.sleep(2000);
        sel.click("",location);
        Thread.sleep(2000);
        sel.enter("",location,"North");
        Thread.sleep(2000);
        sel.click("",description);
        Thread.sleep(2000);
        sel.enter("",description,"West bengal");
        Thread.sleep(2000);
        sel.click("",date);
        Thread.sleep(2000);
        sel.click("",dateli);
        Thread.sleep(2000);
        sel.click("",time);
        Thread.sleep(2000);
        sel.click("",timeli);
        Thread.sleep(2000);
        sel.click("",timezone);
        Thread.sleep(2000);
        sel.click("",timezoneli);
        Thread.sleep(2000);
        sel.click("",indoor);
        Thread.sleep(2000);
        sel.click("",indoorli);
        Thread.sleep(2000);
        sel.click("",report);
        Thread.sleep(2000);
        sel.enter("",report,"TEST DATA");
        Thread.sleep(2000);
        sel.click("",mobile);
        Thread.sleep(2000);
        sel.enter("",mobile,"9876543210");
        Thread.sleep(2000);
        sel.click("",mail);
        Thread.sleep(2000);
        sel.enter("",mail,"test123@gmail.com");
        Thread.sleep(2000);
        sel.click("",superintendent);
        Thread.sleep(2000);
        sel.enter("",superintendent,"TEST SUPERINTENDENT");
        Thread.sleep(2000);
        sel.click("",supermobile);
        Thread.sleep(2000);
        sel.enter("",supermobile,"9876543210");
        Thread.sleep(2000);
        sel.click("",supermail);
        Thread.sleep(2000);
        sel.enter("",supermail,"test123@gmail.com");
        Thread.sleep(2000);
        Thread.sleep(5000);
        sel.click("",submit);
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
        sel.click("",gender);
        Thread.sleep(2000);
        sel.click("",genderli);
        Thread.sleep(2000);
        sel.click("",dateworker);
        Thread.sleep(2000);
        sel.enter("",dateworker,"29-03-2025");
        Thread.sleep(2000);
        dateworker.sendKeys(Keys.ENTER);
        sel.click("",dateofhire);
        Thread.sleep(2000);
        sel.enter("",dateofhire,"29-10-2025");
        Thread.sleep(2000);
        dateworker.sendKeys(Keys.ENTER);
        sel.click("",worktime);
        Thread.sleep(2000);
        sel.click("",worktmeli);
        Thread.sleep(2000);
        sel.click("",incidentoccured);
        Thread.sleep(2000);
        sel.enter("",incidentoccured,"To validate the field");
        Thread.sleep(3000);
        sel.click("",submit);
        Thread.sleep(4000);
       Thread.sleep(5000);
       //Injury
        Thread.sleep(3000);
        JavascriptExecutor executor = (JavascriptExecutor) driver;
        executor.executeScript("arguments[0].scrollIntoView(true);", injurydropdown);
        executor.executeScript("arguments[0].click()", injurydropdown);
       Thread.sleep(3000);
        sel.click("",classification);
        Thread.sleep(3000);
        sel.click("",classificationli);
        Thread.sleep(3000);
        sel.click("",injurytype);
        Thread.sleep(3000);
        sel.click("",injurytypeli);
        Thread.sleep(3000);
        sel.click("",sourceinjury);
        Thread.sleep(3000);
        sel.click("",sourceinjuryli);
        Thread.sleep(3000);
       /* WebElement element1 = injurylocation  ;
        Actions actions1 = new Actions(driver);
        actions1.moveToElement(element1);
        actions1.perform();*/
        sel.click("",injuryheader);
        Thread.sleep(2000);
        sel.click("",injurylocation);
        Thread.sleep(3000);
        sel.click("",injurylocationdd);
        Thread.sleep(5000);
        sel.click("",injurylocationddli);
        Thread.sleep(3000);
        WebElement element1 = medicaltreatment  ;
        Actions actions1 = new Actions(driver);
        actions1.moveToElement(element1);
        actions1.perform();
        sel.click("",medicaltreatment);
        Thread.sleep(3000);
        sel.click("",wasmedical);
        Thread.sleep(3000);
        sel.click("",wasmedicaloption);

        //Attachment
        sel.click("",attach);
        Thread.sleep(3000);
        sel.click("",finalupload);
        Thread.sleep(3000);
        sel.click("",finaldesc);
        Thread.sleep(2000);
        sel.enter("",finaldesc,"Testing upload file");
        Thread.sleep(2000);
        sel.click("",descupload);
        StringSelection strSelection = new StringSelection("C:\\Users\\dell\\Desktop\\24032025\\SS Framework\\Framework\\SamplePDF.pdf");
        Clipboard clipboard = Toolkit.getDefaultToolkit()
                .getSystemClipboard();
        clipboard.setContents(strSelection, null);
        Robot robot = new Robot();
        robot.delay(2000);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.delay(4000);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(5000);
       sel.click("",finalsave);
        Thread.sleep(5000);
        sel.click("",recordable);
        Thread.sleep(5000);
        sel.click("",checkbox);
        Thread.sleep(5000);
       sel.click("",submit);
        Thread.sleep(5000);
        Thread.sleep(5000);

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
        sel.click("",entity);
        Thread.sleep(2000);
        Thread.sleep(2000);
        sel.click("",search);
        Thread.sleep(2000);
        sel.click("",searchli);
        Thread.sleep(2000);
        sel.click("",projectname);
        Thread.sleep(2000);
        sel.click("",projectli);
        sel.click("",date);
        Thread.sleep(2000);
        sel.click("",dateli);
        Thread.sleep(2000);
        sel.click("",ndate);
        Thread.sleep(2000);
        sel.click("",timeli);
        Thread.sleep(2000);
        sel.click("",descrip);
        Thread.sleep(2000);
        sel.enter("",descrip,"test description");
        Thread.sleep(2000);
        sel.click("",reports);
        Thread.sleep(2000);
        sel.enter("",reports,"REPORTS");
        sel.click("",mb1);
        Thread.sleep(2000);
        sel.enter("",mb1,"8967452310");
        Thread.sleep(2000);
        sel.click("",superintendent);
        Thread.sleep(3000);
        sel.enter("",superintendent,"Test Data");
        sel.click("",mb2);
        Thread.sleep(2000);
        sel.enter("",mb2,"9876543219");
        Thread.sleep(2000);
        sel.click("",submit);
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
        sel.click("",gender);
        Thread.sleep(2000);
        sel.click("",genderli);
        Thread.sleep(2000);
        sel.click("",dateworker);
        Thread.sleep(7000);
        sel.enter("",dateworker,"02-03-2015");
        Thread.sleep(4000);
        sel.click("",tm);
        Thread.sleep(2000);
        sel.click("",timeli);
        Thread.sleep(5000);
        sel.click("",occured);
        Thread.sleep(2000);
        sel.enter("",occured,"Testing");
        Thread.sleep(2000);
        sel.click("",submit);
        Thread.sleep(5000);
        Thread.sleep(2000);
        sel.click("",attacheddoc);
        Thread.sleep(2000);
        sel.click("",upload);
        Thread.sleep(2000);
        sel.click("",docdescript);
        Thread.sleep(2000);
        sel.enter("",docdescript,"Testing upload file");
        Thread.sleep(2000);
        Thread.sleep(4000);
        sel.click("",descupload);
        Thread.sleep(2000);
        StringSelection strSelection = new StringSelection("C:\\Users\\dell\\Desktop\\24032025\\SS Framework\\Framework\\SamplePDF.pdf");
        Clipboard clipboard = Toolkit.getDefaultToolkit()
                .getSystemClipboard();
        clipboard.setContents(strSelection, null);
        Robot robot = new Robot();
        robot.delay(2000);
        robot.keyPress(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.delay(4000);
        robot.keyRelease(KeyEvent.VK_ENTER);
        Thread.sleep(5000);
        sel.click("",finalsave);
        Thread.sleep(5000);
        sel.click("",submit);
        Thread.sleep(5000);
        Thread.sleep(5000);


    }

}
