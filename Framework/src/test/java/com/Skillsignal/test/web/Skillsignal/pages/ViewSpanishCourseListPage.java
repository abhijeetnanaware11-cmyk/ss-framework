package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewSpanishCourseListPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'ClickSafety')]")
    WebElement safety;
    @FindBy(xpath = "//a[contains(text(),'Courses in Spanish')]")
    WebElement spanishcourses;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public ViewSpanishCourseListPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void spanishCourses() throws InterruptedException {
        sel.click("Safety Page :", safety);
        Thread.sleep(2000);
        sel.click("Safety Courses Page :", spanishcourses);
        Thread.sleep(2000);
       //sel.switchToWindow("0","Close before window");
        Thread.sleep(1000);


    }

}
