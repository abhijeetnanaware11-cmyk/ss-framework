package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.AlertsPage;
import io.cucumber.java.en.Given;

public class AlertsStepDefinition {
    AlertsPage apage = new AlertsPage();


    @Given("Click on Alerts page")
    public void click_on_Alerts_page() throws InterruptedException {
     apage.clickOnAlerts();
    }

    @Given("Verify Alerts page")
    public void verify_Alerts_page() throws InterruptedException {
        apage.verifyAlertsPage();
    }

}
