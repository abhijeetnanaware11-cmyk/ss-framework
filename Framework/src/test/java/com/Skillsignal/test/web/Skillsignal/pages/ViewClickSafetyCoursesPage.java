package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewClickSafetyCoursesPage {

    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'ClickSafety')]")
    WebElement safety;
    @FindBy(xpath = "//a[contains(text(),'View ClickSafety courses')]")
    WebElement viewcourses;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewClickSafetyCoursesPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void viewCourses() throws InterruptedException {
        sel.click("Safety Page :", safety);
        Thread.sleep(2000);
        sel.click("Safety Courses Page :", viewcourses);
        Thread.sleep(2000);

    }


}
