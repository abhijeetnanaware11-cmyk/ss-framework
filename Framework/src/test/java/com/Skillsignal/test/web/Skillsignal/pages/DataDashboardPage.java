package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DataDashboardPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Data Dashboard')]")
    WebElement data;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public DataDashboardPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnDataDashboard() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(2000);
        sel.captureScreen();
    }

    public void openEachMenuAndDownload() throws InterruptedException {
        sel.click("Data Dashboard Page :", data);
        Thread.sleep(4000);
        hideOverlay();
        String[] menus = {
                "Executive Summary",
                "Executive Projects",
                "Executive Subs",
                "Daily Highlights",
                "Project Tracker",
                "Inspections",
                "Observations"
        };
        for (String menu : menus) {
            hideOverlay();
            clickSideMenu(menu);
            Thread.sleep(4000);
            hideOverlay();
            clickDownloadIfPresent();
            Thread.sleep(1500);
            sel.captureScreen();
        }
    }

    private void hideOverlay() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                    "document.querySelectorAll('.loadingoverlay').forEach(function(o){"
                            + "o.style.display='none'; o.remove();});");
        } catch (Exception ignored) {
        }
    }

    private void clickSideMenu(String name) {
        By loc = By.xpath("(//span[contains(text(),'" + name + "')])[1]");
        WebElement el = driver.findElement(loc);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    private void clickDownloadIfPresent() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(normalize-space(.),'Download')] | //a[contains(normalize-space(.),'Download')]"));
        if (buttons.isEmpty()) {
            return;
        }
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", buttons.get(0));
    }
}
