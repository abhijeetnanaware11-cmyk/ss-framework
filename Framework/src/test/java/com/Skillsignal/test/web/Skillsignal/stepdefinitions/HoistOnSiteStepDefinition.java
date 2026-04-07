package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CreateUserInPeople;
import io.cucumber.java.en.Given;

public class HoistOnSiteStepDefinition {

    CreateUserInPeople CUP = new CreateUserInPeople();


    @Given("To validate HoistOnSite in Project Configuration")
    public void to_validate_HoistOnSite_in_Project_Configuration() throws InterruptedException {
       CUP.hoistOnSite();
    }


}
