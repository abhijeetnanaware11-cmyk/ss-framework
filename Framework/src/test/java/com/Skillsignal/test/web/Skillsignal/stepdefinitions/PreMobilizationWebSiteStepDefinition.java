package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PreMobilizationWebsitePage;
import io.cucumber.java.en.Given;

public class PreMobilizationWebSiteStepDefinition {
    PreMobilizationWebsitePage web = new PreMobilizationWebsitePage();

    @Given("Click on Web Page and verify")
    public void click_on_Web_Page_and_verify() throws InterruptedException {
       web.verifyWeb();
    }


    @Given("Click on Edit button in list page")
    public void click_on_Edit_button_in_list_page() throws InterruptedException {
        web.editPremobilization();
    }


    @Given("Click on accept button")
    public void click_on_accept_button() throws InterruptedException {
        web.VerifyacceptButton();
    }
    @Given("Click on Reject button")
    public void click_on_Reject_button() throws InterruptedException {
       web.VerifyReject();
    }


}
