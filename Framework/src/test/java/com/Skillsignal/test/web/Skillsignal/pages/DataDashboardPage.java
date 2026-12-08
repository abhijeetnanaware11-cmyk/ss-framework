package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DataDashboardPage {
    public WebDriver driver;
    SeleniumLib sel;
    JavascriptExecutor js;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement dataDashboardTile;
    @FindBy(xpath = "//span[contains(text(),'Executive Summary')]")
    WebElement executiveSummary;
    @FindBy(xpath = "//span[contains(text(),'Executive Projects')]")
    WebElement executiveProjects;
    @FindBy(xpath = "//span[contains(text(),'Executive Subs')]")
    WebElement executiveSubs;
    @FindBy(xpath = "//span[contains(text(),'Daily Highlights')]")
    WebElement dailyHighlights;
    @FindBy(xpath = "//span[contains(text(),'Project Tracker')]")
    WebElement projectTracker;
    @FindBy(xpath = "//span[contains(text(),'Inspections')]")
    WebElement inspections;
    @FindBy(xpath = "//span[contains(text(),'Observations')]")
    WebElement observations;
    @FindBy(xpath = "//button[contains(normalize-space(.),'Download')]")
    WebElement download;
    @FindBy(xpath = "//button[contains(normalize-space(.),'VIEW')]")
    WebElement view;
    @FindBy(xpath = "//span[contains(normalize-space(.),'All Project')]")
    WebElement allProject;
    @FindBy(xpath = "(//li[contains(normalize-space(.),'All Project')])[1]")
    WebElement allProjectOption;
    @FindBy(xpath = "//span[contains(normalize-space(.),'Select Project')]")
    WebElement selectProject;
    @FindBy(xpath = "(//li[contains(normalize-space(.),'All')])[1]")
    WebElement allOption;
    @FindBy(xpath = "//span[contains(normalize-space(.),'Custom')]")
    WebElement customRange;
    @FindBy(xpath = "//input[contains(@placeholder,'Start Date')]")
    WebElement startDate;
    @FindBy(xpath = "//input[contains(@placeholder,'End Date')]")
    WebElement endDate;

    public DataDashboardPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
        js = (JavascriptExecutor) driver;
    }

    public void clickOnDataDashboard() throws InterruptedException {
        js.executeScript("arguments[0].click();", dataDashboardTile);
        waitUntilDashboardLoaded();
        sel.captureScreen();
    }

    public void openExecutiveSummaryAndDownload() throws InterruptedException {
        js.executeScript("arguments[0].click();", executiveSummary);
        waitUntilDashboardLoaded();
        try {
            js.executeScript("arguments[0].click();", download);
        } catch (Exception ignored) {
        }
        Thread.sleep(1500);
        sel.captureScreen();
    }

    public void openExecutiveProjectsAndDownload() throws InterruptedException {
        js.executeScript("arguments[0].click();", executiveProjects);
        waitUntilDashboardLoaded();
        try {
            js.executeScript("arguments[0].click();", download);
        } catch (Exception ignored) {
        }
        Thread.sleep(1500);
        sel.captureScreen();
    }

    public void openExecutiveSubsAndDownload() throws InterruptedException {
        js.executeScript("arguments[0].click();", executiveSubs);
        waitUntilDashboardLoaded();
        try {
            js.executeScript("arguments[0].click();", download);
        } catch (Exception ignored) {
        }
        Thread.sleep(1500);
        sel.captureScreen();
    }

    public void openDailyHighlightsAndView() throws InterruptedException {
        js.executeScript("arguments[0].click();", dailyHighlights);
        waitUntilDashboardLoaded();
        try {
            js.executeScript("arguments[0].click();", allProject);
            Thread.sleep(1000);
            js.executeScript("arguments[0].click();", allProjectOption);
            Thread.sleep(1000);
        } catch (Exception ignored) {
        }
        String fromDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        String toDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        List<WebElement> boxes = driver.findElements(By.xpath("//input[@type='text' or @type='date']"));
        int filled = 0;
        for (WebElement box : boxes) {
            if (box.isDisplayed()) {
                js.executeScript(
                        "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                        box, filled == 0 ? fromDate : toDate);
                filled++;
                if (filled == 2) {
                    break;
                }
            }
        }
        Thread.sleep(1000);
        js.executeScript("arguments[0].click();", view);
        waitUntilDashboardLoaded();
        sel.captureScreen();
    }

    public void openProjectTrackerAndView() throws InterruptedException {
        js.executeScript("arguments[0].click();", projectTracker);
        waitUntilDashboardLoaded();
        String fromDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        String toDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        List<WebElement> boxes = driver.findElements(By.xpath("//input[@type='text' or @type='date']"));
        int filled = 0;
        for (WebElement box : boxes) {
            if (box.isDisplayed()) {
                js.executeScript(
                        "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                        box, filled == 0 ? fromDate : toDate);
                filled++;
                if (filled == 2) {
                    break;
                }
            }
        }
        Thread.sleep(1000);
        js.executeScript("arguments[0].click();", view);
        waitUntilDashboardLoaded();
        sel.captureScreen();
    }

    public void openInspectionsAndView() throws InterruptedException {
        js.executeScript("arguments[0].click();", inspections);
        waitUntilDashboardLoaded();

        String projectName = "20Testplan";
        js.executeScript(
                "var name=arguments[0];"
                        + "var selects=document.querySelectorAll('select');"
                        + "if(selects.length>0 && window.jQuery){"
                        + "  var $p=jQuery(selects[0]);"
                        + "  var val=null;"
                        + "  $p.find('option').each(function(){"
                        + "    var t=(this.text||'').replace(/\\s+/g,' ').trim();"
                        + "    if(t.toLowerCase().indexOf(name.toLowerCase())>=0){ val=this.value; return false; }"
                        + "  });"
                        + "  if(val!=null){ $p.val(val).trigger('change'); }"
                        + "}",
                projectName);
        Thread.sleep(1000);
        WebElement projectBox = driver.findElement(By.xpath(
                "(//span[contains(@class,'select2-selection')])[1]"));
        js.executeScript("arguments[0].click();", projectBox);
        Thread.sleep(1500);
        for (WebElement search : driver.findElements(By.cssSelector("input.select2-search__field"))) {
            if (search.isDisplayed()) {
                search.click();
                search.clear();
                search.sendKeys(projectName);
                Thread.sleep(1200);
                break;
            }
        }
        java.util.List<WebElement> hits = driver.findElements(By.xpath(
                "//li[contains(@class,'select2-results__option') and contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'20testplan')]"));
        if (hits.isEmpty()) {
            hits = driver.findElements(By.xpath(
                    "//li[contains(@class,'select2-results__option') and not(contains(@class,'loading')) and not(contains(@class,'message'))]"));
        }
        if (!hits.isEmpty()) {
            js.executeScript("arguments[0].click();", hits.get(0));
        }
        Thread.sleep(1500);

        js.executeScript(
                "if(window.jQuery){"
                        + "  var selects=document.querySelectorAll('select');"
                        + "  if(selects.length>1){"
                        + "    var $r=jQuery(selects[1]);"
                        + "    var val=null;"
                        + "    $r.find('option').each(function(){"
                        + "      if((this.text||'').toLowerCase().indexOf('custom')>=0){ val=this.value; return false; }"
                        + "    });"
                        + "    if(val!=null){ $r.val(val).trigger('change'); }"
                        + "  }"
                        + "}");
        try {
            js.executeScript("arguments[0].click();", customRange);
            Thread.sleep(800);
            for (WebElement option : driver.findElements(By.xpath("//li[contains(@class,'select2-results__option')]"))) {
                String text = option.getText() == null ? "" : option.getText().trim();
                if (option.isDisplayed() && text.equalsIgnoreCase("Custom")) {
                    js.executeScript("arguments[0].click();", option);
                    break;
                }
            }
        } catch (Exception ignored) {
        }
        Thread.sleep(2500);

        for (int i = 0; i < 8; i++) {
            java.util.List<WebElement> startBoxes = driver.findElements(By.xpath("//input[contains(@placeholder,'Start')]"));
            if (!startBoxes.isEmpty()) {
                break;
            }
            Thread.sleep(500);
        }

        String fromDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        String toDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        js.executeScript(
                "var from=arguments[0]; var to=arguments[1];"
                        + "function fill(el, v){"
                        + "  if(!el){ return; }"
                        + "  el.removeAttribute('readonly');"
                        + "  el.removeAttribute('disabled');"
                        + "  el.readOnly=false;"
                        + "  el.disabled=false;"
                        + "  el.value=v;"
                        + "  el.setAttribute('value', v);"
                        + "  el.dispatchEvent(new Event('input',{bubbles:true}));"
                        + "  el.dispatchEvent(new Event('change',{bubbles:true}));"
                        + "  el.dispatchEvent(new Event('blur',{bubbles:true}));"
                        + "  if(window.jQuery){"
                        + "    var $e=jQuery(el);"
                        + "    $e.val(v).trigger('input').trigger('change').trigger('blur');"
                        + "    try{ $e.datepicker('setDate', v); }catch(e){}"
                        + "    try{ $e.datepicker('update', v); }catch(e){}"
                        + "    try{ $e.datetimepicker('date', v); }catch(e){}"
                        + "  }"
                        + "}"
                        + "var start=document.querySelector(\"input[placeholder*='Start']\");"
                        + "var end=document.querySelector(\"input[placeholder*='End']\");"
                        + "fill(start, from);"
                        + "fill(end, to);",
                fromDate, toDate);
        Thread.sleep(1500);

        js.executeScript("arguments[0].click();", view);
        waitUntilDashboardLoaded();
        sel.captureScreen();
    }

    public void openObservationsAndDownload() throws InterruptedException {
        js.executeScript("arguments[0].click();", observations);
        waitUntilDashboardLoaded();
        try {
            js.executeScript("arguments[0].click();", download);
        } catch (Exception ignored) {
        }
        Thread.sleep(1500);
        sel.captureScreen();
    }

    private void waitUntilDashboardLoaded() throws InterruptedException {
        Thread.sleep(2000);
        long stopAt = System.currentTimeMillis() + 90000;
        while (System.currentTimeMillis() < stopAt) {
            boolean overlayOn = false;
            try {
                overlayOn = Boolean.TRUE.equals(js.executeScript(
                        "var o=document.querySelector('.loadingoverlay, .loading, [class*=\"loadingoverlay\"]');"
                                + "if(!o){ return false; }"
                                + "var s=window.getComputedStyle(o);"
                                + "return s.display!=='none' && s.visibility!=='hidden';"));
            } catch (Exception ignored) {
            }
            boolean stillEmpty = false;
            try {
                String pageText = driver.findElement(By.tagName("body")).getText();
                stillEmpty = pageText != null && pageText.contains("Click on view button to generate dashboard");
            } catch (Exception ignored) {
            }
            if (!overlayOn && !stillEmpty) {
                Thread.sleep(3000);
                return;
            }
            Thread.sleep(1000);
        }
        Thread.sleep(5000);
    }
}
