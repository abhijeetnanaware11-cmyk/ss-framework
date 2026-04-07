package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.TrainingResourcesPage;
import io.cucumber.java.en.Given;

public class TrainingStepDefinition {
    TrainingResourcesPage tpage = new TrainingResourcesPage();


    @Given("Click on TrainingResource page")
    public void click_on_TrainingResource_page() throws InterruptedException {
     tpage.clickOnTrainingResource();
    }

    @Given("Verify TrainingResource page")
    public void verify_TrainingResource_page() throws InterruptedException {
     tpage.verifyTrainingResourcePage();
    }
}
