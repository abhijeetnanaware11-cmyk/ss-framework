package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.AddNewVideoPage;
import io.cucumber.java.en.Given;

public class AddNewVideoStepDefinition {
    AddNewVideoPage adnew = new AddNewVideoPage();

    @Given("Click on Add New Video Button and Confirm")
    public void click_on_Add_New_Video_Button_and_Confirm() throws InterruptedException {
       adnew.addNewVideo();
    }

}
