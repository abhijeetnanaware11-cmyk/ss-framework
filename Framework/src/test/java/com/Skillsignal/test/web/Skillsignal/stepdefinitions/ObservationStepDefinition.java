package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ObservationsPage;
import io.cucumber.java.en.Given;
import org.junit.Assert;

public class ObservationStepDefinition {
    ObservationsPage opage = new ObservationsPage();

    @Given("Click on Observation page")
    public void click_on_Observation_page() throws InterruptedException {
        opage.clickOnObservations();
    }

    @Given("Click on Observations menu and verify")
    public void click_on_Observations_menu_and_verify() throws InterruptedException {
        opage.clickOnObservations();
        opage.verifyObservationsPage();
    }

    @Given("Verify Observation page")
    public void verify_Observation_page() throws InterruptedException {
        opage.verifyObservationsPage();
    }

    @Given("Verify Observations landing page is displayed")
    public void verify_Observations_landing_page_is_displayed() {
        Assert.assertTrue("Observations landing page is not displayed", opage.isLandingPageDisplayed());
    }

    @Given("Click on Open tab")
    public void click_on_Open_tab() throws InterruptedException {
        opage.clickOpenTab();
    }

    @Given("Click on Closed tab")
    public void click_on_Closed_tab() throws InterruptedException {
        opage.clickClosedTab();
    }

    @Given("Select Observations project {string}")
    public void select_Observations_project(String projectName) throws InterruptedException {
        opage.selectProject(projectName);
    }

    @Given("Click on Download Report")
    public void click_on_Download_Report() throws InterruptedException {
        opage.clickDownloadReport();
    }

    @Given("Click on Select All observations checkbox")
    public void click_on_Select_All_observations_checkbox() throws InterruptedException {
        opage.clickSelectAll();
    }

    @Given("Click on Observation Settings")
    public void click_on_Observation_Settings() throws InterruptedException {
        opage.clickObservationSettings();
    }

    @Given("Verify Observation Settings page is displayed")
    public void verify_Observation_Settings_page_is_displayed() {
        Assert.assertTrue("Observation Settings page is not displayed", opage.isSettingsPageDisplayed());
    }

    @Given("Click on View for first observation")
    public void click_on_View_for_first_observation() throws InterruptedException {
        opage.clickViewFirstObservation();
    }
}
