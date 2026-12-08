package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PermitsPages;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class PermitsStepDefinition {
    PermitsPages permitspage = new PermitsPages();

    @Given("Click on Permits menu and verify")
    public void click_on_permits_menu_and_verify() throws InterruptedException {
        permitspage.openPermits();
    }

    @Given("Verify Permits landing page buttons are displayed")
    public void verify_permits_landing_page_buttons_are_displayed() {
        Assert.assertTrue(permitspage.isLandingPageDisplayed(), "Permits landing page buttons are not displayed");
    }

    @Given("Click on Add New Permit button")
    public void click_on_add_new_permit_button() throws InterruptedException {
        permitspage.clickAddNewPermit();
    }

    @Given("Verify Add New Permit popup fields")
    public void verify_add_new_permit_popup_fields() {
        Assert.assertTrue(permitspage.isAddPermitPopupDisplayed(), "Add New Permit popup fields are not displayed");
    }

    @Given("Enter new permit details and click on Add")
    public void enter_new_permit_details_and_click_on_add() throws InterruptedException {
        permitspage.addNewPermitDetails();
    }

    @Given("Click on Filter icon")
    public void click_on_filter_icon() throws InterruptedException {
        permitspage.clickFilter();
    }

    @Given("Verify filter panel is displayed")
    public void verify_filter_panel_is_displayed() {
        Assert.assertTrue(permitspage.isFilterPanelDisplayed(), "Filter panel is not displayed");
    }

    @Given("Click on Exclude Expired Permits toggle")
    public void click_on_exclude_expired_permits_toggle() throws InterruptedException {
        permitspage.clickExcludeExpiredToggle();
    }

    @Given("Click on Select All checkbox")
    public void click_on_select_all_checkbox() throws InterruptedException {
        permitspage.clickSelectAll();
    }

    @Given("Click on Create Report button")
    public void click_on_create_report_button() throws InterruptedException {
        permitspage.clickCreateReport();
    }
}