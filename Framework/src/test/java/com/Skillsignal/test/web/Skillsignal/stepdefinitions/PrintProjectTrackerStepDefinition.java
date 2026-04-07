package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PrintProjectTrackerPage;
import io.cucumber.java.en.Given;

public class PrintProjectTrackerStepDefinition {
    PrintProjectTrackerPage ppt = new PrintProjectTrackerPage();

    @Given("Print button in Project Tracker and verify")
    public void print_button_in_Project_Tracker_and_verify() throws InterruptedException {
        ppt.printProjectRecord();
    }
}
