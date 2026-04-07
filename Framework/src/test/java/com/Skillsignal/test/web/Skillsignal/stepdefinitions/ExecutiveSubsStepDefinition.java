package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ExecutiveSubsPage;
import io.cucumber.java.en.Given;

public class ExecutiveSubsStepDefinition {

    ExecutiveSubsPage sub = new ExecutiveSubsPage();

    @Given("Click on View Executive Subs submenu and verify")
    public void click_on_View_Executive_Subs_submenu_and_verify() throws InterruptedException {
       sub.clickOnExecutiveSubsPage();
    }
}
