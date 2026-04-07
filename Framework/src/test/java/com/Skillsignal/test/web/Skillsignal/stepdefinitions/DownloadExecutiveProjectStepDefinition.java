package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DownloadExecutiveProjectPage;
import io.cucumber.java.en.Given;

public class DownloadExecutiveProjectStepDefinition {
    DownloadExecutiveProjectPage exproject = new DownloadExecutiveProjectPage();

    @Given("Click on Download Executive Project and verify")
    public void click_on_Download_Executive_Project_and_verify() throws InterruptedException {
       exproject.clickOnExDownload();
    }
}
