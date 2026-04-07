package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.EditEventPage;
import io.cucumber.java.en.Given;

public class EditEventStepDefinition {
    EditEventPage editevent = new EditEventPage();

    @Given("Click on Edit Event and verify")
    public void click_on_Edit_Event_and_verify() throws InterruptedException {
        editevent.EditEvent();
    }

}
