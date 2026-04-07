package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.io.File;

public class ToolboxTalksLibraryPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Toolbox Talks')]")
    WebElement tool;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;
    @FindBy(xpath = "//span[contains(text(),'Create new Document')]")
    WebElement create;
    @FindBy(xpath = "//input[contains(@id,'docName')]")
    WebElement docname;
    @FindBy(xpath = "//textarea[contains(@id,'docDesc')]")
    WebElement dicdes;
    @FindBy(xpath = "//textarea[contains(@id,'docProjectName')]")
    WebElement docproject;
    @FindBy(xpath = "(//select[contains(@id,'documentTypeId')])[last()]")
    WebElement doctype;
    @FindBy(xpath = "(//select[contains(@id,'documentTypeId')])[last()]")
    WebElement doctypeli;
    @FindBy(xpath = "(//input[contains(@id,'documentSignatureFlag')])[last()]")
    WebElement signature;
    @FindBy(xpath = "//div[contains(@id,'fileDiv')]//following-sibling::input")
    WebElement choosefile;
    @FindBy(xpath = "(//img[contains(@src,'/SkillSignal/resources/dist/img/others/submit-button.png')])[1]")
    WebElement submit;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-ban')])[last()]")
    WebElement delete;
    @FindBy(xpath = "//span[contains(text(),'Archived Templates')]")
    WebElement archived;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-eye')])[1]")
    WebElement archivedview;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[2]")
    WebElement close;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[2]")
    WebElement poweroff;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[1]")
    WebElement poweroffclose;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[1]")
    WebElement activetemplate;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;


    public ToolboxTalksLibraryPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnToolboxTalksLibrary() throws InterruptedException {
        sel.click("ToolboxTalks Library Menu :", tool);
        Thread.sleep(5000);
        sel.captureScreen();
        sel.click("Home Page",home);
    }
    public void clickOnCreateNewDoc() throws InterruptedException {
        sel.click("ToolboxTalks Library Menu :", tool);
        Thread.sleep(5000);
        sel.click("Click on Create :", create);
        Thread.sleep(2000);
        sel.click("Click on Create :", docname);
        Thread.sleep(2000);
        sel.enter("Enter Document name",docname,"Test Document");
        Thread.sleep(2000);
        sel.click("Click on Document Description :", dicdes);
        Thread.sleep(2000);
        sel.enter("Enter Document name",dicdes,"Test Document Description");
        Thread.sleep(2000);
        sel.click("Click on Project Name :", docproject);
        Thread.sleep(2000);
        sel.enter("Enter Document Project",docproject,"Test Project");
        Thread.sleep(2000);
        sel.click("Click on Document type :", doctype);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(4000);
        WebElement selectElement = doctypeli;
        Select select = new Select(selectElement);
        select.selectByVisibleText("Toolbox Talks");
        Thread.sleep(2000);
        sel.click("Click on Signature :", signature);
        driver.switchTo().frame("pdfFrame");
        Thread.sleep(2000);
        File uploadFile = new File("C:\\Users\\dell\\Desktop\\24032025\\SS Framework\\Framework\\SamplePDF.pdf");
        WebElement fileInput = choosefile;
        Thread.sleep(2000);
        sel.click("",choosefile);
        Thread.sleep(2000);
        fileInput.sendKeys(uploadFile.getAbsolutePath());
        Thread.sleep(5000);
        Thread.sleep(10000);
        Thread.sleep(20000);
        driver.switchTo().frame("webviewer-1");
        Thread.sleep(4000);
        js.executeScript("arguments[0].click();", submit);
        Thread.sleep(10000);
        driver.switchTo().defaultContent();
    }

    public void archivedTemplateTool() throws InterruptedException {
        clickOnCreateNewDoc();
        sel.click("",search);
        Thread.sleep(2000);
        sel.enter("",search,"Test Document");
        Thread.sleep(4000);
        sel.click("",delete);
        Thread.sleep(5000);
        sel.click("",yes);
        Thread.sleep(5000);
        sel.click("Click on Archived Template  :", archived);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", activetemplate);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", activetemplate);
        //    sel.click("Click on Active Templates", activetemplate);
        Thread.sleep(2000);
    }


}
