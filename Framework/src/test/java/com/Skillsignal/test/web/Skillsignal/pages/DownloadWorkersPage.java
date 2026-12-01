package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DownloadWorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//input[contains(@id,'workerAttChkAllId')]")
    WebElement checkbox;
    @FindBy(xpath = "//span[contains(@onclick,'modal_download()')]")
    WebElement download;
    @FindBy(xpath = "(//input[contains(@id,'startdate')])[1]")
    WebElement startdate;
    @FindBy(xpath = "(//td[contains(text(),'28')])[2]")
    WebElement date;
    @FindBy(xpath = "(//button[contains(text(),'Submit')])[1]")
    WebElement submit;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DownloadWorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void clickOnDownload() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
        sel.click("Click All Workers checkbox:", checkbox);
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }"
                        + "var d=document.querySelector('[onclick*=\"modal_download\"]');"
                        + "if(d){ d.click(); return; }"
                        + "var t=Array.from(document.querySelectorAll('a,span,button')).find(function(x){"
                        + "  return /download/i.test(x.textContent||'') || /download/i.test(x.getAttribute('onclick')||'');"
                        + "});"
                        + "if(t){ t.click(); }");
        Thread.sleep(2000);
        js.executeScript(
                "var e=document.getElementById('startdate') || document.querySelector('input[id*=\"startdate\"]');"
                        + "if(e){ e.removeAttribute('readonly'); e.value='11/01/2026';"
                        + " e.dispatchEvent(new Event('change',{bubbles:true})); }");
        Thread.sleep(1000);
        js.executeScript(
                "var b=Array.from(document.querySelectorAll('button')).find(function(x){return /submit/i.test(x.textContent||'');});"
                        + "if(b){ b.click(); }");
        Thread.sleep(2000);
        sel.captureScreen();
        sel.click("Home",home);
    }
}
