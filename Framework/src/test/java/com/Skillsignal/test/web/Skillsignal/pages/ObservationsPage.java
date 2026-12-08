package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ObservationsPage {
    public WebDriver driver;
    SeleniumLib sel;
    JavascriptExecutor js;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Observations')]")
    WebElement observationsMenu;
    @FindBy(id = "select2-projectsList-container")
    WebElement projectDropdown;
    @FindBy(xpath = "//a[contains(@href,'observationsettings')]")
    WebElement observationSettings;
    @FindBy(id = "open-line-tab")
    WebElement openTab;
    @FindBy(id = "closed-line-tab")
    WebElement closedTab;
    @FindBy(xpath = "//button[contains(@class,'download_excel')]")
    WebElement downloadReport;
    @FindBy(id = "observation-All")
    WebElement selectAll;
    @FindBy(xpath = "(//a[contains(@class,'viewopen')])[1]")
    WebElement firstView;
    @FindBy(xpath = "//h4[contains(text(),'Observation Settings')]")
    WebElement settingsHeading;
    @FindBy(id = "cancel-btn")
    WebElement cancelBtn;
    @FindBy(id = "update-btn")
    WebElement updateBtn;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ObservationsPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
        js = (JavascriptExecutor) driver;
    }

    public void clickOnObservations() throws InterruptedException {
        js.executeScript("arguments[0].click();", observationsMenu);
        Thread.sleep(4000);
    }

    public void verifyObservationsPage() throws InterruptedException {
        String url = driver.getCurrentUrl();
        if (url == null || !url.contains("/employer/observation")) {
            throw new AssertionError("Observations page URL not opened. Current URL: " + url);
        }
        sel.captureScreen();
    }

    public boolean isLandingPageDisplayed() {
        return projectDropdown.isDisplayed()
                && observationSettings.isDisplayed()
                && openTab.isDisplayed()
                && closedTab.isDisplayed()
                && downloadReport.isDisplayed();
    }

    public void clickOpenTab() throws InterruptedException {
        js.executeScript("arguments[0].click();", openTab);
        Thread.sleep(4000);
        sel.captureScreen();
    }

    public void clickClosedTab() throws InterruptedException {
        js.executeScript("arguments[0].click();", closedTab);
        Thread.sleep(4000);
        sel.captureScreen();
    }

    public void selectProject(String projectName) throws InterruptedException {
        js.executeScript(
                "var name=arguments[0];"
                        + "if(window.jQuery){"
                        + "  var $p=jQuery('#projectsList');"
                        + "  var val=null;"
                        + "  $p.find('option').each(function(){"
                        + "    var t=(this.text||'').replace(/\\s+/g,' ').trim();"
                        + "    if(t.toLowerCase().indexOf(name.toLowerCase())>=0){ val=this.value; return false; }"
                        + "  });"
                        + "  if(val!=null){ $p.val(val).trigger('change'); }"
                        + "}",
                projectName);
        Thread.sleep(1000);

        js.executeScript("arguments[0].click();", projectDropdown);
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

        String nameLower = projectName.toLowerCase();
        java.util.List<WebElement> hits = driver.findElements(By.xpath(
                "//li[contains(@class,'select2-results__option') and contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + nameLower + "')]"));
        if (hits.isEmpty()) {
            hits = driver.findElements(By.xpath(
                    "//li[contains(@class,'select2-results__option') and not(contains(@class,'loading')) and not(contains(@class,'message'))]"));
        }
        if (!hits.isEmpty()) {
            js.executeScript("arguments[0].click();", hits.get(0));
        }
        Thread.sleep(4000);
        sel.captureScreen();
    }

    public void clickDownloadReport() throws InterruptedException {
        js.executeScript("arguments[0].click();", downloadReport);
        Thread.sleep(4000);
        sel.captureScreen();
    }

    public void clickSelectAll() throws InterruptedException {
        js.executeScript("arguments[0].click();", selectAll);
        Thread.sleep(2000);
        sel.captureScreen();
    }

    public void clickObservationSettings() throws InterruptedException {
        js.executeScript("arguments[0].click();", observationSettings);
        Thread.sleep(4000);
        sel.captureScreen();
    }

    public boolean isSettingsPageDisplayed() {
        String url = driver.getCurrentUrl();
        return url != null && url.contains("observationsettings")
                && settingsHeading.isDisplayed()
                && cancelBtn.isDisplayed()
                && updateBtn.isDisplayed();
    }

    public void clickViewFirstObservation() throws InterruptedException {
        js.executeScript("arguments[0].click();", firstView);
        Thread.sleep(4000);
        sel.captureScreen();
    }
}
