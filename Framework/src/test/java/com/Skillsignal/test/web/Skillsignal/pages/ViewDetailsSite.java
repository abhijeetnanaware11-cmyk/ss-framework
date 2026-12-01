package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import com.Skillsignal.automation.util.LogUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewDetailsSite {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Projects / Sites')]")
    WebElement projectsite;

    @FindBy(xpath = "//a[contains(@class,'site_info')][1]")
    WebElement particularsite;

    @FindBy(xpath = "//i[contains(@class,'fa fa-edit')][1]")
    WebElement edit;

    @FindBy(xpath = "(//input[contains(@class,'select2-search__field allowedCharactersToPaste')]/parent::li[contains(@class,'select2-search select2-search--inline')])[1]")
    WebElement fieldsuperior;

    @FindBy(xpath = "//span[contains(text(),'All County Solutions')]/parent::span")
    WebElement selectemployee;

    @FindBy(xpath = "//li[contains(@class,'select2-results__option')][1]")
    WebElement fieldsuperiorli;

    @FindBy(xpath = "//label[contains(@for,'editSitegeoMisMatchFlag-ping')]")
    WebElement workersclockin;

    @FindBy(xpath = "//label[contains(@for,'editSitegpsTrackingFlag-ping')]")
    WebElement gpstracking;

    @FindBy(xpath = "//input[contains(@id,'editSitegpsTrackingFlag-All')]")
    WebElement selctallcheck1;

    @FindBy(xpath = "//label[contains(@for,'editSitedailyHighlightFlag-ping')]")
    WebElement dailyhighlights;

    @FindBy(xpath = "//input[contains(@id,'editSitedailyHighlightsFlag-All')]")
    WebElement selectallcheck2;

    @FindBy(xpath = "//label[contains(@for,'editSitesubsInspectionFlag-ping')]")
    WebElement inspections;

    @FindBy(xpath = "//input[contains(@id,'editSitesubsinspectionsFlag-All')]")
    WebElement selectallcheck3;

    @FindBy(xpath = "//label[contains(@for,'editSiteinstantmessagesFlag-ping')]")
    WebElement instantmessage;

    @FindBy(xpath = "//input[contains(@id,'editSitesubsinspectionsFlag-All')]")
    WebElement selectallcheck4;

    @FindBy(xpath = "//label[contains(@for,'editSitehoistOnSiteFlag-ping')]")
    WebElement hoistonsite;

    @FindBy(xpath = "//label[contains(@for,'editSiteforemenCountNotificationFlag-ping')]")
    WebElement dailypush;

    @FindBy(xpath = "//label[contains(@for,'editSiteunfulfillReqFlag-ping')]")
    WebElement unfulfilled;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInSelfie')]")
    WebElement selfiecheck;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInBroadcast')]")
    WebElement broadcastcheck;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInWorkingLocation')]")
    WebElement workinglocation;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkIneSignature')]")
    WebElement esignature;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInMentalState')]")
    WebElement mentalstate;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInSummary')]")
    WebElement summary;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkInSiteOrientation')]")
    WebElement Siteoriantation;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkOutSelfie')]")
    WebElement selfieclockout;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkOutCertNReport')]")
    WebElement endofday;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkOuteSignature')]")
    WebElement esignatureclockout;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkOutMentalState')]")
    WebElement mentalstateclockout;

    @FindBy(xpath = "//input[contains(@id,'editSiteclkOutSummary')]")
    WebElement summaryclockout;

    @FindBy(xpath = "//a[contains(text(),'Save & Close')]")
    WebElement saveclose;

    public ViewDetailsSite() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void SiteAndInfo() throws InterruptedException {
        sel.click("Project Site :", projectsite);
        Thread.sleep(3000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", particularsite);
        Thread.sleep(4000);
        js.executeScript("var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
        WebElement editBtn = driver.findElement(By.xpath(
                "//a[contains(@title,'Edit')] | //*[contains(@class,'fa-edit')]/ancestor::*[self::a or self::button][1] | //*[contains(@class,'fa-edit')]"));
        js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", editBtn);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", fieldsuperior);
        sel.click("",fieldsuperior);
        Thread.sleep(2000);
        sel.click("",fieldsuperiorli);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", workersclockin);
        Thread.sleep(2000);
        sel.click("",workersclockin);
        Thread.sleep(2000);
        sel.click("",selctallcheck1);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", dailyhighlights);
        Thread.sleep(2000);
        sel.click("",dailyhighlights);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", selectallcheck2);
        Thread.sleep(2000);
        sel.click("",selectallcheck2);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", inspections);
        Thread.sleep(2000);
        sel.click("",inspections);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", selectallcheck3);
        Thread.sleep(2000);
       /* sel.click("",selectallcheck3);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", instantmessage);
        Thread.sleep(2000);
        sel.click("",instantmessage);
        Thread.sleep(2000);
        sel.click("Click on select all",selectallcheck4);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", hoistonsite);
        Thread.sleep(2000);
        sel.click("",hoistonsite);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", dailypush);
        Thread.sleep(2000);
        sel.click("",dailypush);
        Thread.sleep(2000);
        js.executeScript("arguments[0].scrollIntoView();", selfiecheck);
        sel.click("",selfiecheck);
        Thread.sleep(2000);
        sel.click("",broadcastcheck);
        Thread.sleep(2000);
        sel.click("",workinglocation);
        Thread.sleep(2000);*/
        sel.click("",esignature);
        Thread.sleep(2000);
        sel.click("",mentalstate);
        Thread.sleep(2000);
        sel.click("",summary);
        Thread.sleep(2000);
        sel.click("",selfieclockout);
        Thread.sleep(2000);
        sel.click("",endofday);
        Thread.sleep(2000);
        sel.click("",esignatureclockout);
        Thread.sleep(2000);
        sel.click("",mentalstateclockout);
        Thread.sleep(2000);
        sel.click("",summary);
        Thread.sleep(2000);
        sel.click("",saveclose);
    }

    public boolean Editbutton() throws InterruptedException {
        boolean title = true;
        if (sel.isDisplayed("Edit", edit)) {
            String text = edit.getText();
            Thread.sleep(5000);
            title = text.contains("Edit");
            Thread.sleep(5000);
            LogUtil.info("Verified Edit Button : " + text);
        }
        return title;
    }



















}
