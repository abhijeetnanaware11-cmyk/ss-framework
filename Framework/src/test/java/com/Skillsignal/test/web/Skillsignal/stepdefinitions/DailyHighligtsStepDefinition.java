package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DailyHighlightsPage;
import io.cucumber.java.en.Given;

public class DailyHighligtsStepDefinition {

    DailyHighlightsPage daily = new DailyHighlightsPage();


    @Given("Click on Daily Highlights submenu and verify")
    public void click_on_Daily_Highlights_submenu_and_verify() throws InterruptedException {
       daily.clickOnDailyHighlights();
    }
}
