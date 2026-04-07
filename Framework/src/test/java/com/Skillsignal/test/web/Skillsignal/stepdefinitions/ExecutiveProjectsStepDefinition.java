package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ExecutiveProjectsListPage;
import io.cucumber.java.en.Given;

public class ExecutiveProjectsStepDefinition {
    ExecutiveProjectsListPage exe = new ExecutiveProjectsListPage();

    @Given("Click on View Executive Projects submenu and verify")
    public void click_on_View_Executive_Projects_submenu_and_verify() throws InterruptedException {
        exe.clickOnExecutiveProject();
    }
}
