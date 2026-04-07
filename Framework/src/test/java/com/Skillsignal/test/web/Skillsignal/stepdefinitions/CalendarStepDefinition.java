package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CalendersPage;
import io.cucumber.java.en.Given;

public class CalendarStepDefinition {
    CalendersPage calenpage = new CalendersPage();

    @Given("Click on Calendar page")
    public void click_on_Calendar_page() throws InterruptedException {
        calenpage.clickOncalendar();
    }

    @Given("Verify Calendar page")
    public void verify_Calendar_page() throws InterruptedException {
        calenpage.verifycalendarPage();
    }

}
