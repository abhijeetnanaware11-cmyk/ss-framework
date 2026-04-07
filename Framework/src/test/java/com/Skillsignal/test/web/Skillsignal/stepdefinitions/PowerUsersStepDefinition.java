package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.PowerUserPage;
import io.cucumber.java.en.Given;

public class PowerUsersStepDefinition {
   PowerUserPage ppage = new PowerUserPage();


   @Given("Click on PowerUsers page")
   public void click_on_PowerUsers_page() throws InterruptedException {
      ppage.clickOnPowerusers();
   }

   @Given("Verify PowerUsers page")
   public void verify_PowerUsers_page() throws InterruptedException {
      ppage.verifyPowerusersPage();
   }



}
