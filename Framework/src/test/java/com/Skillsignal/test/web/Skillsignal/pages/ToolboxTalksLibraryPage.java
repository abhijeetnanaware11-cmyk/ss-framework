package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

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
        openToolboxTalks();
        sel.captureScreen();
        sel.click("Home Page",home);
    }
    public void clickOnCreateNewDoc() throws InterruptedException {
        openToolboxTalks();
        clickCreateNew();
        Thread.sleep(2000);
        setInputById("docName", "Test Document");
        setInputById("docDesc", "Test Document Description");
        setInputById("docProjectName", "Test Project");
        Thread.sleep(1000);
        ((JavascriptExecutor) driver).executeScript(
                "var s=document.getElementById('documentTypeId') || document.querySelector('select[id*=\"documentTypeId\"]');"
                        + "if(!s){return;}"
                        + "for(var i=0;i<s.options.length;i++){"
                        + "  if((s.options[i].text||'').indexOf('Toolbox Talks')>=0){ s.selectedIndex=i; break; }"
                        + "}"
                        + "s.dispatchEvent(new Event('change',{bubbles:true}));");
        Thread.sleep(1000);
        hideOverlay();
        File uploadFile = new File(System.getProperty("user.dir"), "SamplePDF.pdf");
        java.util.List<WebElement> files = driver.findElements(By.cssSelector("input[type='file']"));
        if (!files.isEmpty() && uploadFile.exists()) {
            files.get(0).sendKeys(uploadFile.getAbsolutePath());
            Thread.sleep(3000);
        }
        ((JavascriptExecutor) driver).executeScript(
                "var b=document.querySelector(\"img[src*='submit-button']\") || Array.from(document.querySelectorAll('button,a,img')).find(function(x){return /submit/i.test(x.textContent||x.alt||'');});"
                        + "if(b){ b.click(); }");
        Thread.sleep(4000);
        driver.switchTo().defaultContent();
    }

    private void hideOverlay() {
        ((JavascriptExecutor) driver).executeScript(
                "var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
    }

    private void openToolboxTalks() throws InterruptedException {
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (int i = 0; i < 8; i++) {
            hideOverlay();
            Object clicked = js.executeScript(
                    "var t=Array.from(document.querySelectorAll('h5')).find(function(x){"
                            + "  return /Toolbox Talks/i.test(x.textContent||'');"
                            + "});"
                            + "if(!t){return false;}"
                            + "t.scrollIntoView({block:'center'});"
                            + "(t.closest('a')||t.parentElement||t).click();"
                            + "return true;");
            if (Boolean.TRUE.equals(clicked)) {
                Thread.sleep(3000);
                hideOverlay();
                return;
            }
            Thread.sleep(2000);
        }
    }

    private void clickCreateNew() {
        ((JavascriptExecutor) driver).executeScript(
                "var b=document.getElementById('createtemplate');"
                        + "if(b){ b.scrollIntoView({block:'center'}); b.click(); return; }"
                        + "var t=Array.from(document.querySelectorAll('a,button,span,div')).find(function(x){"
                        + "  return /create\\s*new\\s*document/i.test((x.textContent||'').replace(/\\s+/g,' ').trim());"
                        + "});"
                        + "if(t){ (t.closest('a')||t.closest('button')||t).click(); }");
    }

    private void setInputById(String id, String value) {
        ((JavascriptExecutor) driver).executeScript(
                "var e=document.getElementById(arguments[0]);"
                        + "if(!e){return;}"
                        + "e.scrollIntoView({block:'center'});"
                        + "e.removeAttribute('readonly');"
                        + "e.value=arguments[1];"
                        + "e.dispatchEvent(new Event('input',{bubbles:true}));"
                        + "e.dispatchEvent(new Event('change',{bubbles:true}));",
                id, value);
    }

    public void archivedTemplateTool() throws InterruptedException {
        clickOnCreateNewDoc();
        hideOverlay();
        setInputById("search", "Test Document");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript(
                "var i=document.querySelector('i.fa-ban, i[class*=\"fa-ban\"]');"
                        + "if(i){ (i.closest('a')||i.closest('button')||i.parentElement).click(); }");
        Thread.sleep(1500);
        ((JavascriptExecutor) driver).executeScript(
                "var y=Array.from(document.querySelectorAll('button')).find(function(x){return /^(Yes|OK)$/i.test((x.textContent||'').trim());});"
                        + "if(y){ y.click(); }");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript(
                "var a=document.getElementById('archivedtemplate');"
                        + "if(a){ a.click(); return; }"
                        + "var t=Array.from(document.querySelectorAll('span,a,button')).find(function(x){"
                        + "  return /Archived Template/i.test(x.textContent||'');"
                        + "});"
                        + "if(t){ t.click(); }");
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript(
                "var p=document.querySelector('i.fa-power-off, i[class*=\"fa-power-off\"]');"
                        + "if(p){ (p.closest('a')||p.closest('button')||p).click(); }");
        Thread.sleep(2000);
    }


}
