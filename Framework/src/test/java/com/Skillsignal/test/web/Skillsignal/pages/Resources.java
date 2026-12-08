package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Resources {
    public WebDriver driver;
    SeleniumLib sel;

    // ---- Menu tile ---------------------------------------------------------
    // UNVERIFIED: guessed from the other menu tiles. The tile label HTML was not provided yet.
    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Training Resources')]")
    WebElement trainingResourcesMenu;

    // ---- Search (verified from DevTools) -----------------------------------
    @FindBy(id = "search")
    WebElement searchBox;

    // From the <button class="btn searchBtn"> next to the search input.
    @FindBy(xpath = "//button[contains(@class,'searchBtn')]")
    WebElement searchButton;

    // ---- Results message (UNVERIFIED: based on the visible text only) ------
    private final By noDataFound = By.xpath("//*[contains(text(),'NO DATA FOUND')]");

    public Resources() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void openTrainingResources() throws InterruptedException {
        sel.click("Training Resources :", trainingResourcesMenu);
        Thread.sleep(4000);
    }

    public boolean isSearchBoxDisplayed() {
        return searchBox.isDisplayed();
    }

    public void enterSearchKeyword(String keyword) throws InterruptedException {
        sel.click("Search box :", searchBox);
        sel.enter("Enter search keyword", searchBox, keyword);
        Thread.sleep(2000);
    }

    public void clickSearch() throws InterruptedException {
        sel.click("Search button :", searchButton);
        Thread.sleep(4000);
    }

    // True when the "NO DATA FOUND" message is on screen.
    public boolean isNoDataFoundDisplayed() {
        return !driver.findElements(noDataFound).isEmpty()
                && driver.findElement(noDataFound).isDisplayed();
    }
}