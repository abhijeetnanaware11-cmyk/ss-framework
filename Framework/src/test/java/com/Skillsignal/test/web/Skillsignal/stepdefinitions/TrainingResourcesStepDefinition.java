package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.Resources;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class TrainingResourcesStepDefinition {
    Resources trpage = new Resources();

    @Given("Click on Training Resources menu and verify")
    public void click_on_training_resources_menu_and_verify() throws InterruptedException {
        trpage.openTrainingResources();
    }

    @Given("Verify Training Resources search box is displayed")
    public void verify_training_resources_search_box_is_displayed() {
        Assert.assertTrue(trpage.isSearchBoxDisplayed(), "Search box is not displayed");
    }

    @Given("Enter search keyword {string}")
    public void enter_search_keyword(String keyword) throws InterruptedException {
        trpage.enterSearchKeyword(keyword);
    }

    @Given("Click on search button")
    public void click_on_search_button() throws InterruptedException {
        trpage.clickSearch();
    }

    // Weaker check: a valid search shows results, so "NO DATA FOUND" must not be shown.
    // Replace with a Results-count check once that locator is available.
    @Given("Verify search results are displayed")
    public void verify_search_results_are_displayed() {
        Assert.assertFalse(trpage.isNoDataFoundDisplayed(), "NO DATA FOUND is shown for a valid keyword");
    }

    @Given("Verify No Data Found message is displayed")
    public void verify_no_data_found_message_is_displayed() {
        Assert.assertTrue(trpage.isNoDataFoundDisplayed(), "NO DATA FOUND message is not displayed");
    }
}