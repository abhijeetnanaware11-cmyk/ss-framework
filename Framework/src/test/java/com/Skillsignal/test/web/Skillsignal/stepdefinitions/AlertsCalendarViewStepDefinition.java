package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.AlertsCalendarViewPage;
import io.cucumber.java.en.Given;

public class AlertsCalendarViewStepDefinition {
    AlertsCalendarViewPage acv = new AlertsCalendarViewPage();
    @Given("Click on Calendar View tab")

    public void click_on_Calendar_View_tab() throws InterruptedException {
  acv.clickCalendarView();
    }
}
