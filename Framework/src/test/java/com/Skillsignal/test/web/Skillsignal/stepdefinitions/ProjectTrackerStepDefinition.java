package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ProjectTrackerPage;
import io.cucumber.java.en.Given;

public class ProjectTrackerStepDefinition {
    ProjectTrackerPage project = new ProjectTrackerPage();

    @Given("Click on Project Tracker submenu and verify")
    public void click_on_Project_Tracker_submenu_and_verify() throws InterruptedException {
        project.clickOnProjectTracker();
    }
}
