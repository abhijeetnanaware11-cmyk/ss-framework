package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PermitsPages {
    public WebDriver driver;
    SeleniumLib sel;

    // ---- Test data for "Add new permit" (edit as needed) ------------------
    // Permit number is made unique per run so repeated runs don't clash.
    private final String permitNumberValue = String.valueOf(System.currentTimeMillis()).substring(5);
    private final String permitHolderValue = "Test Holder";
    private final String permitNameValue = "Test Permit";
    private final String issueDateValue = "12/01/2026";        // format assumed MM/DD/YYYY
    private final String expirationDateValue = "12/31/2027";    // format assumed MM/DD/YYYY
    private final String uploadFilePath = "";                   // TODO: full path of a test file; empty = skip Upload

    // ---- Menu tile ---------------------------------------------------------
    // UNVERIFIED: guessed from the other menu tiles (Message, Worker Requirements).
    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Permits')]")
    WebElement permitsMenu;

    // ---- Landing page (verified from DevTools) ----------------------------
    @FindBy(xpath = "//button[contains(@class,'add_permit')]")
    WebElement addNewPermit;

    @FindBy(xpath = "//button[contains(@class,'createReport')]")
    WebElement createReport;

    @FindBy(xpath = "//label[@for='exclude-expired-permits']")   // click the label, the input is hidden
    WebElement excludeExpiredToggle;

    @FindBy(xpath = "//label[@for='select_all']")                 // label of #select_all, works even if the checkbox is styled
    WebElement selectAllLabel;

    // UNVERIFIED stop-gap: only the funnel <svg> was provided. Replace with the parent element's locator.
    @FindBy(xpath = "//*[local-name()='svg' and @width='22.622']/ancestor::*[self::button or self::a or self::div][1]")
    WebElement filterIcon;

    // UNVERIFIED: from the "Filter by" heading in the screenshot.
    @FindBy(xpath = "//*[normalize-space(text())='Filter by']")
    WebElement filterPanelHeading;

    // ---- Add New Permit popup (verified from DevTools) --------------------
    @FindBy(id = "select2-projects-name-container")
    WebElement project;

    @FindBy(id = "select2-authority-container")
    WebElement authority;

    @FindBy(id = "permit-number")
    WebElement permitNumber;

    @FindBy(id = "permit-holder")
    WebElement permitHolder;

    @FindBy(id = "permit-name")
    WebElement permitName;

    @FindBy(id = "issue-date")
    WebElement issueDate;

    @FindBy(id = "expiration-date")
    WebElement expirationDate;

    @FindBy(xpath = "//button[contains(@class,'submit-permit')]")
    WebElement addPermit;

    // UNVERIFIED: option of the open Select2 list. [2] assumes the 1st li is a placeholder,
    // as on the Message page. If it selects the wrong item, change [2] to [1].
    @FindBy(xpath = "(//span[contains(@class,'select2-container--open')]//li[@role='option'])[2]")
    WebElement select2Option;

    public PermitsPages() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    // ---------------------------------------------------------------------
    public void openPermits() throws InterruptedException {
        sel.click("Permits :", permitsMenu);
        Thread.sleep(3000);
    }

    public boolean isLandingPageDisplayed() {
        return addNewPermit.isDisplayed() && createReport.isDisplayed()
                && filterIcon.isDisplayed() && excludeExpiredToggle.isDisplayed();
    }

    // ---- Add New Permit ---------------------------------------------------
    public void clickAddNewPermit() throws InterruptedException {
        sel.click("Add New Permit :", addNewPermit);
        Thread.sleep(3000);
    }

    public boolean isAddPermitPopupDisplayed() {
        return project.isDisplayed() && authority.isDisplayed()
                && permitNumber.isDisplayed() && permitHolder.isDisplayed()
                && permitName.isDisplayed() && issueDate.isDisplayed()
                && expirationDate.isDisplayed() && addPermit.isDisplayed();
    }

    public void addNewPermitDetails() throws InterruptedException {
        sel.click("Project :", project);
        Thread.sleep(2000);
        sel.click("Project option :", select2Option);
        Thread.sleep(2000);

        sel.click("Authority :", authority);
        Thread.sleep(2000);
        sel.click("Authority option :", select2Option);
        Thread.sleep(2000);

        sel.click("Permit Number :", permitNumber);
        sel.enter("Enter Permit Number", permitNumber, permitNumberValue);
        Thread.sleep(1000);

        sel.click("Permit Holder :", permitHolder);
        sel.enter("Enter Permit Holder", permitHolder, permitHolderValue);
        Thread.sleep(1000);

        sel.click("Permit Name :", permitName);
        sel.enter("Enter Permit Name", permitName, permitNameValue);
        Thread.sleep(1000);

        sel.click("Issue Date :", issueDate);
        sel.enter("Enter Issue Date", issueDate, issueDateValue);
        Thread.sleep(1000);

        sel.click("Expiration Date :", expirationDate);
        sel.enter("Enter Expiration Date", expirationDate, expirationDateValue);
        Thread.sleep(1000);

        if (!uploadFilePath.isEmpty()) {
            // UNVERIFIED: hidden file input; the UPLOAD button itself is not clicked.
            driver.findElement(By.xpath("//input[@type='file']")).sendKeys(uploadFilePath);
            Thread.sleep(2000);
        }

        sel.click("Add :", addPermit);
        Thread.sleep(4000);
    }

    // ---- Filter -----------------------------------------------------------
    public void clickFilter() throws InterruptedException {
        sel.click("Filter :", filterIcon);
        Thread.sleep(2000);
    }

    public boolean isFilterPanelDisplayed() {
        return filterPanelHeading.isDisplayed();
    }

    // ---- Toggle / Select All / Create Report -----------------------------
    public void clickExcludeExpiredToggle() throws InterruptedException {
        sel.click("Exclude Expired Permits :", excludeExpiredToggle);
        Thread.sleep(3000);
    }

    public void clickSelectAll() throws InterruptedException {
        sel.click("Select All :", selectAllLabel);
        Thread.sleep(2000);
    }

    public void clickCreateReport() throws InterruptedException {
        sel.click("Create Report :", createReport);
        Thread.sleep(3000);
    }
}
