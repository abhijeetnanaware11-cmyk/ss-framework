package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.IncidentReportPage;

import io.cucumber.java.en.Given;

public class IncidentReportStepDefinition {
    IncidentReportPage ipage = new IncidentReportPage();


    @Given("Click on IncidentReports page")
    public void click_on_IncidentReports_page() throws InterruptedException {
        ipage.clickOnIncidentReportPage();
    }

    @Given("Verify IncidentReports page")
    public void verify_IncidentReports_page() throws InterruptedException {
        ipage.verifyIncidentReportPage();

    }


}
