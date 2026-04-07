package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CertificationPage;
import io.cucumber.java.en.Given;

public class CertificationStepDefinition {
    CertificationPage cerpage = new CertificationPage();


    @Given("Click on Certifications page")
    public void click_on_Certifications_page() throws InterruptedException {
           cerpage.clickOnCertification();
    }

    @Given("Verify Certifications page")
    public void verify_Certifications_page() throws InterruptedException {
          cerpage.verifyCertificationPage();
    }
}
