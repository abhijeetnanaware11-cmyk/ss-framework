package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CreateUserInPeople;
import io.cucumber.java.en.Given;

public class BroadcaseLocationStepDefinition {
    CreateUserInPeople crate = new CreateUserInPeople();


    @Given("To validate Broadcast location in Project Configuration")
    public void to_validate_Broadcast_location_in_Project_Configuration() throws InterruptedException {
        crate.boardCase();
    }

}
