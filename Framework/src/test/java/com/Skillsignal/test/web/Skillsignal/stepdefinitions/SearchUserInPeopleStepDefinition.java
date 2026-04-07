package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CreateUserInPeople;
import io.cucumber.java.en.Given;

public class SearchUserInPeopleStepDefinition {
    CreateUserInPeople createUser = new CreateUserInPeople();


    @Given("To Search user in people tab")
    public void to_Search_user_in_people_tab() throws InterruptedException {
        createUser.addsite("KTS LTD","11.06.23","23.03.25","22,North Cross road","West US","California","AZ-Arison","85001","Yes","10000","10000","KTS LTD");
       Thread.sleep(5000);
        createUser.searchUser();
    }
}
