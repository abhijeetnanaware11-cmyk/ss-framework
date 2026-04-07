package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DownloadExecutiveSubsPage;
import io.cucumber.java.en.Given;

public class DownloadExecutiveSubsStepDefinition {
    DownloadExecutiveSubsPage subs = new DownloadExecutiveSubsPage();

    @Given("Click on Download Executive Subs and verify")
    public void click_on_Download_Executive_Subs_and_verify() throws InterruptedException {
        subs.clickOnSubsDownload();
    }
}
