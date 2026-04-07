package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DeactivateWorkersPage;
import io.cucumber.java.en.Given;

public class DeactivateWorkersStepDefinition {
    DeactivateWorkersPage re = new DeactivateWorkersPage();

    @Given("Click on Deactivate Workers")
    public void click_on_Deactivate_Workers() throws InterruptedException {
        re.deactivateWorkers();
    }
}
