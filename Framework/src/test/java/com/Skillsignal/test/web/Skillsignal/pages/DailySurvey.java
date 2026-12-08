package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DailySurvey {
    public WebDriver driver;
    SeleniumLib sel;

    // Site to select (edit as needed)
    private final String siteName = "20Testplan";

    // ---- Menu tile ---------------------------------------------------------
    // UNVERIFIED: based on the tile's visible text.
    @FindBy(xpath = "//*[normalize-space(text())='Daily Survey Change Request']")
    WebElement surveyChangeMenu;

    // ---- Project dropdown (verified from DevTools) -------------------------
    @FindBy(id = "select2-projectsList-container")
    WebElement projectDropdown;

    // ---- Question section (verified from DevTools) -------------------------
    @FindBy(xpath = "(//textarea[@name='question'])[1]")
    WebElement questionBox;

    @FindBy(xpath = "(//input[@type='radio' and @value='Yes' and starts-with(@name,'alertTriggersOn')])[1]")
    WebElement yesRadio;

    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Submit']")
    WebElement submitButton;

    // ---- Confirmation popup (verified from DevTools) -----------------------
    @FindBy(xpath = "//button[contains(@onclick,'saveChanges') and normalize-space()='Yes']")
    WebElement popupYes;

    // ---- UNVERIFIED: based on the visible text in screenshots --------------
    private final By existingQuestionsHeading = By.xpath("//*[normalize-space(text())='Existing Questions']");
    private final By newQuestionsHeading = By.xpath("//*[normalize-space(text())='New Questions']");
    private final By successMessage = By.xpath("//*[contains(text(),'successfully submitted')]");

    public DailySurvey() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void openSurveyChangeRequest() throws InterruptedException {
        sel.click("Daily Survey Change Request :", surveyChangeMenu);
        Thread.sleep(4000);
    }

    // UNVERIFIED option locator: the option row is matched by the site name.
    public void selectSite() throws InterruptedException {
        sel.click("Project dropdown :", projectDropdown);
        Thread.sleep(2000);
        WebElement site = driver.findElement(
                By.xpath("//li[@role='option' and normalize-space()='" + siteName + "']"));
        sel.click("Site option :", site);
        Thread.sleep(3000);
    }

    public boolean areQuestionSectionsDisplayed() {
        return !driver.findElements(existingQuestionsHeading).isEmpty()
                && driver.findElement(existingQuestionsHeading).isDisplayed()
                && !driver.findElements(newQuestionsHeading).isEmpty()
                && driver.findElement(newQuestionsHeading).isDisplayed();
    }

    public void enterQuestion(String question) throws InterruptedException {
        sel.click("Question :", questionBox);
        sel.enter("Enter question", questionBox, question);
        Thread.sleep(1000);
    }

    public void selectYesRadio() throws InterruptedException {
        sel.click("Trigger Alert On - Yes :", yesRadio);
        Thread.sleep(1000);
    }

    public void clickSubmit() throws InterruptedException {
        sel.click("Submit :", submitButton);
        Thread.sleep(2000);
    }

    public void clickPopupYes() throws InterruptedException {
        sel.click("Confirmation popup - Yes :", popupYes);
        Thread.sleep(1500);   // the success toast disappears after a few seconds
    }

    public boolean isSuccessMessageDisplayed() {
        return !driver.findElements(successMessage).isEmpty()
                && driver.findElement(successMessage).isDisplayed();
    }
}