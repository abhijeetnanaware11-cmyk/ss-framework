package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewDetailsSite;
import io.cucumber.java.en.Given;

public class ViewDetailsStepDefinition {
    ViewDetailsSite dpage = new ViewDetailsSite();


    @Given("Click on Particular Site")
    public void click_on_Particular_Site() throws InterruptedException {
        dpage.SiteAndInfo();
    }

    @Given("Verify SiteInfoAndSetup")
    public void verify_SiteInfoAndSetup() {

    }



}
