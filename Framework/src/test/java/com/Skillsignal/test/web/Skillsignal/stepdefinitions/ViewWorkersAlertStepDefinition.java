package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewWorkersAlertPage;
import io.cucumber.java.en.Given;

public class ViewWorkersAlertStepDefinition {
    ViewWorkersAlertPage vwap = new ViewWorkersAlertPage();

    @Given("Click on View Details")
    public void click_on_View_Details() throws InterruptedException {
        vwap.clickOnViewPage();
    }
}
