package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DataDashboardPage;
import io.cucumber.java.en.Given;

public class DataDashboardStepDefinition {
    DataDashboardPage data = new DataDashboardPage();

    @Given("Click on Data Dashboard menu and verify")
    public void click_on_Data_Dashboard_menu_and_verify() throws InterruptedException {
        data.clickOnDataDashboard();
    }

    @Given("Open each Data Dashboard menu and click Download")
    public void open_each_Data_Dashboard_menu_and_click_Download() throws InterruptedException {
        data.openEachMenuAndDownload();
    }
}
