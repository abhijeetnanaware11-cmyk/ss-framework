package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ObservationsPage;
import io.cucumber.java.en.Given;

public class ObservationStepDefinition {
    ObservationsPage opage = new ObservationsPage();

    @Given("Click on Observation page")
    public void click_on_Observation_page() throws InterruptedException {
        opage.clickOnObservations();
    }

    @Given("Verify Observation page")
    public void verify_Observation_page() throws InterruptedException {
       opage.verifyObservationsPage();
    }

}
