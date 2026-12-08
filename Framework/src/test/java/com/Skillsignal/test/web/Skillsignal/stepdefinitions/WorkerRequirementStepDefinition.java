package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.WorkerRequirementPage;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class WorkerRequirementStepDefinition {
    WorkerRequirementPage wrpage = new WorkerRequirementPage();

    @Given("Click on Worker Requirements menu and verify")
    public void click_on_worker_requirements_menu_and_verify() throws InterruptedException {
        wrpage.openWorkerRequirements();
    }

    @Given("Click on Save button and verify")
    public void click_on_save_button_and_verify() throws InterruptedException {
        wrpage.clickSave();
    }

    // TODO: depends on what is shown after Save (toast / message). Confirm and update locator.
    @Given("Verify pop up for saving")
    public void verify_pop_up_for_saving() {
        Assert.assertTrue(wrpage.isSaveMessageDisplayed(), "Message after Save is not displayed");
    }

    @Given("Click on Generate Report and verify")
    public void click_on_generate_report_and_verify() throws InterruptedException {
        wrpage.clickGenerateReport();
        Assert.assertTrue(wrpage.isGenerateModalDisplayed(), "Generate Report modal is not displayed");
    }

    @Given("Verify dropdown list and select")
    public void verify_dropdown_list_and_select() throws InterruptedException {
        wrpage.selectProject();
        Assert.assertTrue(wrpage.isDownloadButtonDisplayed(), "Download button not shown after selecting project");
    }

    // Assumption: "project name" = the project dropdown in the modal. Confirm with the team.
    @Given("Click on project name and verify")
    public void click_on_project_name_and_verify() throws InterruptedException {
        wrpage.clickProjectName();
        Assert.assertTrue(wrpage.isProjectListDisplayed(), "Project list is not displayed");
    }

    @Given("Download attendance on download button")
    public void download_attendance_on_download_button() throws InterruptedException {
        wrpage.clickDownload();
    }
}
