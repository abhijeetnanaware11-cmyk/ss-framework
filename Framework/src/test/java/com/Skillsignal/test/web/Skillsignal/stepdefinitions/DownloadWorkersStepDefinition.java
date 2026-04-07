package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DownloadWorkersPage;
import io.cucumber.java.en.Given;

public class DownloadWorkersStepDefinition {
    DownloadWorkersPage download = new DownloadWorkersPage();

    @Given("Click on Download Attendance and verify")
    public void click_on_Download_Attendance_and_verify() throws InterruptedException {
        download.clickOnDownload();
    }
}
