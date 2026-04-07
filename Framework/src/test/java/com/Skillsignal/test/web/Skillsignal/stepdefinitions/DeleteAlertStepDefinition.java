package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DeleteAlertPage;
import io.cucumber.java.en.Given;

public class DeleteAlertStepDefinition {
    DeleteAlertPage dele = new DeleteAlertPage();
    @Given("Click on Delete")
    public void click_on_Delete() throws InterruptedException {
        dele.DeleteWorker();
    }
}
