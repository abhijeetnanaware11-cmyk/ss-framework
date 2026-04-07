package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.CreateProject;
import com.Skillsignal.test.web.Skillsignal.pages.LoginPage;
import com.Skillsignal.test.web.Skillsignal.pages.ReportsPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ReportsStepDefinition {

    ReportsPage rpage = new ReportsPage();

    @Given("Click on Reports page")
    public void click_on_Reports_page() throws InterruptedException {
        rpage.clickReports();
    }
    }




