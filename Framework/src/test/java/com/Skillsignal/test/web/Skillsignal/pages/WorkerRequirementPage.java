package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WorkerRequirementPage {
    public WebDriver driver;
    SeleniumLib sel;

    // ---- Menu tile -------------------------------------------------------
    // UNVERIFIED: guessed from the other menu tiles (Message, Projects / Sites).
    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Worker Requirements')]")
    WebElement workerRequirementsMenu;

    // ---- Main page (verified from DevTools screenshots) ------------------
    @FindBy(id = "workersRulesSubmitId")
    WebElement saveButton;

    @FindBy(xpath = "//button[contains(text(),'Generate Report')]")
    WebElement generateReportButton;

    // ---- Generate Report modal -------------------------------------------
    @FindBy(id = "modal-generate")                      // verified
            WebElement generateModal;

    // UNVERIFIED (Select2 inside the modal): confirm opener and options in DevTools.
    @FindBy(xpath = "//div[@id='modal-generate']//span[contains(@class,'select2-selection')]")
    WebElement reportDropdown;

    // UNVERIFIED: 2nd option, because the 1st is the "--- Select Project ---" placeholder.
    @FindBy(xpath = "(//span[contains(@class,'select2-container--open')]//li[@role='option'])[2]")
    WebElement reportOption;

    // UNVERIFIED: the Download button appears only after a project is selected.
    @FindBy(xpath = "//div[@id='modal-generate']//button[contains(.,'Download')]")
    WebElement downloadButton;

    // TODO: toast / message shown after Save (wr02). Locator not provided yet.
    @FindBy(xpath = "TODO")
    WebElement saveMessage;

    public WorkerRequirementPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void openWorkerRequirements() throws InterruptedException {
        sel.click("Worker Requirements :", workerRequirementsMenu);
        Thread.sleep(3000);
    }

    public void clickSave() throws InterruptedException {
        sel.click("Save :", saveButton);
        Thread.sleep(2000);
    }

    public boolean isSaveMessageDisplayed() {
        return saveMessage.isDisplayed();
    }

    public void clickGenerateReport() throws InterruptedException {
        sel.click("Generate Report :", generateReportButton);
        Thread.sleep(2000);
    }

    public boolean isGenerateModalDisplayed() {
        return generateModal.isDisplayed();
    }

    // Opens the project dropdown in the modal (wr04). Assumption: "project name" = this dropdown.
    public void clickProjectName() throws InterruptedException {
        sel.click("Project dropdown :", reportDropdown);
        Thread.sleep(2000);
    }

    public boolean isProjectListDisplayed() {
        return reportOption.isDisplayed();
    }

    // Opens the dropdown and picks a project (wr03, wr05).
    public void selectProject() throws InterruptedException {
        sel.click("Project dropdown :", reportDropdown);
        Thread.sleep(2000);
        sel.click("Project option :", reportOption);
        Thread.sleep(3000);
    }

    public boolean isDownloadButtonDisplayed() {
        return downloadButton.isDisplayed();
    }

    public void clickDownload() throws InterruptedException {
        sel.click("Download :", downloadButton);
        Thread.sleep(3000);
    }
}

