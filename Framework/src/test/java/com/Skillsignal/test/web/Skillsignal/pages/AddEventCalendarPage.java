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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AddEventCalendarPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Calendar')]")
    WebElement calendar;
    @FindBy(xpath = "//span[contains(@class,'fc-icon fc-icon-chevron-right')]")
    WebElement nextarrow;
    @FindBy(css = "td.fc-day-future.fc-daygrid-day")
    WebElement may;
    @FindBy(xpath = "//div[contains(@class,'fc-daygrid-event-harness')]//child::a")
    WebElement info;
    @FindBy(xpath = "(//a[contains(text(),'Edit Event')])")
    WebElement edit;
    @FindBy(xpath = "//button[contains(text(),'Delete Event')]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Delete anyway')]")
    WebElement deleteanyway;
    @FindBy(id = "event-name")
    WebElement eventname;
    @FindBy(id = "event-location")
    WebElement eventlocation;
    @FindBy(xpath = "(//span[contains(@class,'select2-selection select2-selection--multiple')])[3]")
    WebElement workers;
    @FindBy(xpath = "//li[contains(text(),'Aaron Alcivar')]")
    WebElement workersli;
    @FindBy(id = "create-event")
    WebElement addevent;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public AddEventCalendarPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void createEvent(String en, String el) throws InterruptedException {
        WebElement element = calendar;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("calendar Page :", calendar);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("td.fc-daygrid-day")));
        hideLoadingOverlay();

        String eventDate = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        if (!openModalByDayClick()) {
            openModalWithBootstrap(eventDate);
        }

        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("event-name")));
        nameField.clear();
        nameField.sendKeys(en == null ? "Auto Event" : en);
        Thread.sleep(500);
        WebElement locationField = driver.findElement(By.id("event-location"));
        locationField.clear();
        locationField.sendKeys(el == null ? "Auto Location" : el);
        Thread.sleep(500);

        ((JavascriptExecutor) driver).executeScript(
                "var date = arguments[0];"
                        + "if (window.jQuery) {"
                        + "  jQuery('#start-date').val(date).trigger('change');"
                        + "  jQuery('#end-date').val(date).trigger('change');"
                        + "  jQuery('#start-time').val('10:00 AM').trigger('change');"
                        + "  jQuery('#end-time').val('11:00 AM').trigger('change');"
                        + "} else {"
                        + "  ['start-date','end-date'].forEach(function(id){ var e=document.getElementById(id); if(e){ e.value=date; e.dispatchEvent(new Event('change',{bubbles:true})); }});"
                        + "  var st=document.getElementById('start-time'); if(st){ st.value='10:00 AM'; st.dispatchEvent(new Event('change',{bubbles:true})); }"
                        + "  var et=document.getElementById('end-time'); if(et){ et.value='11:00 AM'; et.dispatchEvent(new Event('change',{bubbles:true})); }"
                        + "}",
                eventDate);
        Thread.sleep(500);

        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("create-event")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addButton);

        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#createEventModal.show")));
        sel.click("Click on Home :", home);
        Thread.sleep(1000);
    }

    private void hideLoadingOverlay() {
        ((JavascriptExecutor) driver).executeScript(
                "var o = document.querySelector('.loadingoverlay'); if (o) { o.style.display = 'none'; }");
    }

    private boolean openModalByDayClick() {
        try {
            hideLoadingOverlay();
            java.util.List<WebElement> frames = driver.findElements(
                    By.cssSelector("td.fc-day-today .fc-daygrid-day-frame"));
            if (frames.isEmpty()) {
                frames = driver.findElements(By.cssSelector("td.fc-day-future .fc-daygrid-day-frame"));
            }
            if (frames.isEmpty()) {
                return false;
            }
            new Actions(driver).moveToElement(frames.get(0)).pause(Duration.ofMillis(200)).click().perform();
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.visibilityOfElementLocated(By.id("event-name")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void openModalWithBootstrap(String eventDate) {
        ((JavascriptExecutor) driver).executeScript(
                "var date = arguments[0];"
                        + "var start = document.getElementById('start-date');"
                        + "if (start) { start.value = date; }"
                        + "var modalEl = document.getElementById('createEventModal');"
                        + "bootstrap.Modal.getOrCreateInstance(modalEl, {keyboard:false, backdrop:'static', focus:false}).show();",
                eventDate);
    }
}
