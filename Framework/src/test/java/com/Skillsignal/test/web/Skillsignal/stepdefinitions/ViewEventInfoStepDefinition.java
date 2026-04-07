package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewEventInfoPage;
import io.cucumber.java.en.Given;

public class ViewEventInfoStepDefinition {
    ViewEventInfoPage info = new ViewEventInfoPage();

    @Given("Click on Event and verify")
    public void click_on_Event_and_verify() throws InterruptedException {
        info.viewEvent();
    }
}
