package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.IncidentConfigurationPage;
import io.cucumber.java.en.Given;

public class IncidentConfigurationStepDefinition {
    IncidentConfigurationPage inpage = new IncidentConfigurationPage();
    @Given("Click on Incident Configuration page")
    public void click_on_Incident_Configuration_page() throws InterruptedException {
        inpage.incidentconfiguration();
    }

    @Given("Verify Incident Configuration page")
    public void verify_Incident_Configuration_page() throws InterruptedException {
        inpage.verifyConfigurationPage();
    }
    @Given("Click on Configuration and edit the information")
    public void click_on_Configuration_and_edit_the_information() throws InterruptedException {
       inpage.editConfiguration();
    }


}
