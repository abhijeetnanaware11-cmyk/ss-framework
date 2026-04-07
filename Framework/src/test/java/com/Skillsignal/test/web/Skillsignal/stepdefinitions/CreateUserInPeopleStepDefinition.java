package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CreateUserInPeople;
import io.cucumber.java.en.Given;

public class CreateUserInPeopleStepDefinition {

    CreateUserInPeople create = new CreateUserInPeople();
    @Given("To create add user in people tab")
    public void to_create_add_user_in_people_tab() throws InterruptedException {
        create.addsite("KTS LTD","11.06.23","23.03.25","22,North Cross road","West US","California","AZ-Arison","85001","Yes","10000","10000","KTS LTD");

    }
}
