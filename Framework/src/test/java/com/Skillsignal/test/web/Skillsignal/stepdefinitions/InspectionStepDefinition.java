package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.InspectionsPage;
import io.cucumber.java.en.Given;

public class InspectionStepDefinition {

    InspectionsPage inspect = new InspectionsPage();

    @Given("Click on Inspection submenu and verify")
    public void click_on_Inspection_submenu_and_verify() throws InterruptedException {
    inspect.clickOnInspections();
    }
}
