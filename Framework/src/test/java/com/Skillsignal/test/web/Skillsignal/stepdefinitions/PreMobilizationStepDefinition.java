package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PreMobilizationAdminPage;
import io.cucumber.java.en.Given;

public class PreMobilizationStepDefinition {
    PreMobilizationAdminPage mobile = new PreMobilizationAdminPage();

    @Given("Click on PreMobilization Admin Menu")
    public void click_on_PreMobilization_Admin_Menu() throws InterruptedException {
       mobile.verifyPreMobilizationMenu();
    }
}
