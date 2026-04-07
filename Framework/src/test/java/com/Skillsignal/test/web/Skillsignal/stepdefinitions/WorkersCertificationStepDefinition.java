package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.WorkersCertificationPage;
import io.cucumber.java.en.Given;

public class WorkersCertificationStepDefinition {
    WorkersCertificationPage certi = new WorkersCertificationPage();

    @Given("Click on Certification dropdown and verify")
    public void click_on_Certification_dropdown_and_verify() throws InterruptedException {
       certi.clickCertification();
    }
}
