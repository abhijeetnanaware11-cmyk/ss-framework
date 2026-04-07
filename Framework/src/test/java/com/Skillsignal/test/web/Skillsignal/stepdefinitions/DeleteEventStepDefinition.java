package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DeleteEventPage;
import io.cucumber.java.en.Given;

public class DeleteEventStepDefinition {
    DeleteEventPage delete = new DeleteEventPage();

    @Given("Click on Delete Event and verify")
    public void click_on_Delete_Event_and_verify() throws InterruptedException {
        delete.deleteEvent();
    }
}
