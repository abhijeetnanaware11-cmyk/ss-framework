package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddPowerUserPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Power')]")
    WebElement Powerusers;
    @FindBy(xpath = "//button[contains(@id,'add-employer')]")
    WebElement addpower;
    @FindBy(xpath = "//input[contains(@id,'employerfirstname')]")
    WebElement first;
    @FindBy(xpath = "//input[contains(@id,'employerlastname')]")
    WebElement last;
    @FindBy(xpath = "//input[contains(@id,'employermobilenumber')]")
    WebElement mobile;
    @FindBy(xpath = "//input[contains(@id,'employeremail')]")
    WebElement mail;
    @FindBy(xpath = "//select[contains(@id,'employeraccess')]")
    WebElement access;
    @FindBy(xpath = "//option[contains(text(),'Secondary')]")
    WebElement accessli;
    @FindBy(xpath = "//span[contains(text(),'Select Role')]")
    WebElement role;
    @FindBy(xpath = "//li[contains(text(),'Account Executive')]")
    WebElement roleli;
    @FindBy(xpath = "//input[contains(@id,'all_project')]")
    WebElement allproject;
    @FindBy(xpath = "//button[contains(@id,'employerbutton')]")
    WebElement addpoweruser;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "//a[contains(@class,'delete-employer m-1')]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public  AddPowerUserPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
   public void addPowerUser(String fn,String ln,String mn,String ma) throws InterruptedException {
       WebElement element = Powerusers;
       Actions actions = new Actions(driver);
       actions.moveToElement(element);
       actions.perform();
       Thread.sleep(4000);
      sel.click("Power users Page :", Powerusers);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Add Power User",addpower);
       Thread.sleep(4000);
       sel.click("Click on First Name ", first);
       Thread.sleep(4000);
       sel.enter("Enter First name ",first,fn);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Last Name ", last);
       Thread.sleep(4000);
       sel.enter("Enter First name ",last,ln);
       Thread.sleep(2000);
       String uniqueMobile = String.format("9%09d", System.currentTimeMillis() % 1_000_000_000L);
       String uniqueMail = "pu" + System.currentTimeMillis() + "@gmail.com";
       sel.click("Click on Mobile Number ", mobile);
       Thread.sleep(4000);
       sel.enter("Enter First name ",mobile, uniqueMobile);
       Thread.sleep(4000);
       Thread.sleep(2000);
       sel.click("Click on Mail ", mail);
       Thread.sleep(4000);
       sel.enter("Enter First name ",mail, uniqueMail);
       Thread.sleep(2000);
       sel.click("",access);
       Thread.sleep(4000);
       Thread.sleep(1000);
       sel.click("",accessli); Thread.sleep(5000);
       sel.click("Click on Role ", role);
       Thread.sleep(4000);
       sel.click("Click on Role list ", roleli);
       Thread.sleep(2000);
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript(
               "var emp = document.getElementById('employeremployername');"
                       + "if (emp && emp.options.length > 0) {"
                       + "  emp.selectedIndex = 0;"
                       + "  if (window.jQuery) { jQuery(emp).val(emp.options[0].value).trigger('change'); }"
                       + "  else { emp.dispatchEvent(new Event('change', {bubbles:true})); }"
                       + "}"
                       + "var full = document.getElementById('fssidAccess');"
                       + "if (full) { full.checked = true; full.click(); }"
                       + "var all = document.getElementById('all_project');"
                       + "if (all) { all.checked = true; all.dispatchEvent(new Event('change', {bubbles:true})); }"
                       + "var role = document.getElementById('employerrole');"
                       + "if (role) {"
                       + "  for (var i = 0; i < role.options.length; i++) {"
                       + "    if ((role.options[i].text || '').indexOf('Account Executive') >= 0) { role.selectedIndex = i; break; }"
                       + "  }"
                       + "  if (window.jQuery) { jQuery(role).val(role.value).trigger('change'); }"
                       + "}"
                       + "var btn = document.getElementById('employerbutton');"
                       + "if (btn) { btn.scrollIntoView({block:'center'}); btn.click(); }");
       sel.captureScreen();
       Thread.sleep(4000);
       Thread.sleep(2000);
       WebElement listSearch = new WebDriverWait(driver, Duration.ofSeconds(20)).until(d -> {
           for (WebElement el : d.findElements(By.cssSelector("input#search, input[id*='search']"))) {
               if (el.isDisplayed() && el.isEnabled()) {
                   return el;
               }
           }
           return null;
       });
       js.executeScript(
               "arguments[0].scrollIntoView({block:'center'});"
                       + "arguments[0].focus();"
                       + "arguments[0].value=arguments[1];"
                       + "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));"
                       + "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
               listSearch, fn);
       listSearch.sendKeys(Keys.ENTER);
       Thread.sleep(4000);
       sel.click("Click on Delete Icon",delete);
       Thread.sleep(4000);
       sel.click("Click on Delete Icon",yes);
       Thread.sleep(5000);
       sel.click("Home",home);
   }

}
