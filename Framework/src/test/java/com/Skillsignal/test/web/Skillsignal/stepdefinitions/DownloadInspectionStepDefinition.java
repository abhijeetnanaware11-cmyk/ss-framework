package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DownloadInspectionPage;
import io.cucumber.java.en.Given;

public class DownloadInspectionStepDefinition {
    DownloadInspectionPage inspect = new DownloadInspectionPage();

    @Given("Click on Download Inspection and verify")
    public void click_on_Download_Inspection_and_verify() throws InterruptedException {
        inspect.clickOnDownload();
    }
}
