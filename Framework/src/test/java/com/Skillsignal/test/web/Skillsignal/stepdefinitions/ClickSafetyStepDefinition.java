package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ClickSafetyPage;
import io.cucumber.java.en.Given;

public class ClickSafetyStepDefinition {
    ClickSafetyPage cpage = new ClickSafetyPage();

    @Given("Click on ClickSafety page")
    public void click_on_ClickSafety_page() throws InterruptedException {
      cpage.clickOnSafetyPage();
    }

    @Given("Verify ClickSafety page")
    public void verify_ClickSafety_page() throws InterruptedException {
     cpage.verifySafetyPage();
    }



}
