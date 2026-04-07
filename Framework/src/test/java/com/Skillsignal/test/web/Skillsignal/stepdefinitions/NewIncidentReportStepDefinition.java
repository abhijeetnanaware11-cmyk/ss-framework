package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.IncidentReportPage;
import com.Skillsignal.test.web.Skillsignal.pages.NewIncidentReportPage;
import io.cucumber.java.en.Given;

import java.awt.*;

public class NewIncidentReportStepDefinition {
    NewIncidentReportPage newre = new NewIncidentReportPage();

    @Given("Click on NewIncidentReport page")
    public void click_on_NewIncidentReport_page() throws InterruptedException {
        newre.newIncidentReport();
    }
    @Given("Verify NewIncidentReport page")
    public void verify_NewIncidentReport_page() throws InterruptedException {
       newre.verifyNewIncidentReportPage();
    }

    @Given("Click on Add Report and confirm")
    public void click_on_Add_Report_and_confirm() throws InterruptedException, AWTException {
       newre.addIncidentReport();
    }

    @Given("Click on Near Miss in optin in new incident report")
    public void click_on_Near_Miss_in_optin_in_new_incident_report() throws InterruptedException, AWTException {
        newre.nearMiss();
    }

}
