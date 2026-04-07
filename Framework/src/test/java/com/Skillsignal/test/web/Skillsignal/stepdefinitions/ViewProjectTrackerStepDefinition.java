package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewProjectTrackerPage;
import io.cucumber.java.en.Given;

public class ViewProjectTrackerStepDefinition {
    ViewProjectTrackerPage vpt = new ViewProjectTrackerPage();


    @Given("Click on View button in Project Tracker and verify")
    public void click_on_View_button_in_Project_Tracker_and_verify() throws InterruptedException {
       vpt.toViewProjectTracker();
    }
}
