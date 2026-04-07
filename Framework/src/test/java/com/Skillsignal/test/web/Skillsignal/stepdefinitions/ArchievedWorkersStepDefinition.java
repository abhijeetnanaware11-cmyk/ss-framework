package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ArchievedWorkersPage;
import io.cucumber.java.en.Given;

public class ArchievedWorkersStepDefinition {
    ArchievedWorkersPage arch = new ArchievedWorkersPage();

    @Given("Click on Archieved Workers")
    public void click_on_Archieved_Workers() throws InterruptedException {
       arch.clickOnArchievedWorkers();

    }
    @Given("Click on certification and verify")
    public void click_on_certification_and_verify() throws InterruptedException {
    arch.clickCertification();
    }
}
