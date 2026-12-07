package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DataDashboardPage;
import io.cucumber.java.en.Given;

public class DataDashboardStepDefinition {
    DataDashboardPage data = new DataDashboardPage();

    @Given("Click on Data Dashboard menu and verify")
    public void click_on_Data_Dashboard_menu_and_verify() throws InterruptedException {
        data.clickOnDataDashboard();
    }

    @Given("Click Executive Summary and Download")
    public void click_Executive_Summary_and_Download() throws InterruptedException {
        data.openExecutiveSummaryAndDownload();
    }

    @Given("Click Executive Projects and Download")
    public void click_Executive_Projects_and_Download() throws InterruptedException {
        data.openExecutiveProjectsAndDownload();
    }

    @Given("Click Executive Subs and Download")
    public void click_Executive_Subs_and_Download() throws InterruptedException {
        data.openExecutiveSubsAndDownload();
    }

    @Given("Click Daily Highlights select All Project dates and VIEW")
    public void click_Daily_Highlights_select_All_Project_dates_and_VIEW() throws InterruptedException {
        data.openDailyHighlightsAndView();
    }

    @Given("Click Project Tracker select dates and VIEW")
    public void click_Project_Tracker_select_dates_and_VIEW() throws InterruptedException {
        data.openProjectTrackerAndView();
    }

    @Given("Click Inspections select All dates and VIEW")
    public void click_Inspections_select_All_dates_and_VIEW() throws InterruptedException {
        data.openInspectionsAndView();
    }

    @Given("Click Observations and Download")
    public void click_Observations_and_Download() throws InterruptedException {
        data.openObservationsAndDownload();
    }
}
