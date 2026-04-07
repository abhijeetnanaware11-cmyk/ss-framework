package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DownloadExecutiveSummaryPage;
import io.cucumber.java.en.Given;

public class DownloadExecutiveSumaryStepDefinition {
    DownloadExecutiveSummaryPage sum = new DownloadExecutiveSummaryPage();


    @Given("Click on Download Executive Summary and verify")
    public void click_on_Download_Executive_Summary_and_verify() throws InterruptedException {
        sum.clickOnDownload();
    }

}
