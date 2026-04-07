package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PrintDailyHighlightsPage;
import io.cucumber.java.en.Given;

public class PrintDailyHighlightsStepDefinition {
    PrintDailyHighlightsPage php = new PrintDailyHighlightsPage();


    @Given("Click on Print button and verify")
    public void click_on_Print_button_and_verify() throws InterruptedException {
        php.PrintRecord();
    }
}
