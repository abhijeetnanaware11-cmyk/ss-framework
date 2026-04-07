package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewDailyHighlightsPage;
import io.cucumber.java.en.Given;

public class ViewDailyHighlightsStepDefinition {

    ViewDailyHighlightsPage daily = new ViewDailyHighlightsPage();

    @Given("Click on View button and verify")
    public void click_on_View_button_and_verify() throws InterruptedException {
        daily.viewRecords();
    }
}
