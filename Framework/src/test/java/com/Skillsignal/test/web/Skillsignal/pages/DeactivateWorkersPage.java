package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DeactivateWorkersPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Workers')]")
    WebElement workers;
    @FindBy(xpath = "//a[contains(text(),'Workers')]")
    WebElement archivedworkers;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-ban')])[1]")
    WebElement deactivate;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[1]")
    WebElement activate;
    @FindBy(xpath = "(//button[contains(text(),'Yes')])")
    WebElement yes;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DeactivateWorkersPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void deactivateWorkers() throws InterruptedException {
        sel.click("Workers Page :", workers);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }"
                        + "var i=document.querySelector('i.fa-ban, i[class*=\"fa-ban\"]');"
                        + "if(i){ (i.closest('a')||i.closest('button')||i).click(); }");
        Thread.sleep(1500);
        js.executeScript(
                "var y=Array.from(document.querySelectorAll('button')).find(function(x){return /^(Yes|OK)$/i.test((x.textContent||'').trim());});"
                        + "if(y){ y.click(); }");
        Thread.sleep(2000);
        js.executeScript(
                "var t=Array.from(document.querySelectorAll('a,span,button,li')).find(function(x){"
                        + "  return /archiv/i.test((x.textContent||'').replace(/\\s+/g,' ').trim());"
                        + "});"
                        + "if(t){ t.click(); }");
        Thread.sleep(2000);
        js.executeScript(
                "var p=document.querySelector('i.fa-power-off, i[class*=\"fa-power-off\"]');"
                        + "if(p){ (p.closest('a')||p.closest('button')||p).click(); }");
        Thread.sleep(1500);
        js.executeScript(
                "var y=Array.from(document.querySelectorAll('button')).find(function(x){return /^(Yes|OK)$/i.test((x.textContent||'').trim());});"
                        + "if(y){ y.click(); }");
        Thread.sleep(2000);

    }
}
