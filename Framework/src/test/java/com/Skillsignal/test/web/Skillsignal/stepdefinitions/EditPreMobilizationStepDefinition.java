package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.EditPreMobilizationPage;
import io.cucumber.java.en.Given;

public class EditPreMobilizationStepDefinition {
    EditPreMobilizationPage edit = new EditPreMobilizationPage();
    @Given("Click on Edit")
    public void click_on_Edit() throws InterruptedException {
        edit.editPreMobilization();
    }
}
