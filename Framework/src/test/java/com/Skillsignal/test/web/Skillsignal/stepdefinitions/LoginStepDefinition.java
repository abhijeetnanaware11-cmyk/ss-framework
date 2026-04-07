package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.automation.util.LogUtil;
import com.Skillsignal.test.web.Skillsignal.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;


public class LoginStepDefinition {
    LoginPage lpage = new LoginPage();

    @Given("Open SkillSignal application")
    public void open_SkillSignal_application() {
        lpage.openSkillsignalApplication();
    }

    @Given("Enter Email and Password from given sheetname {string} and rownumber {string}")
    public void enterEmailAndPasswordFromGivenSheetnameAndRownumber(String Login, String rowNumber) throws IOException, InvalidFormatException {

        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", Login);

         {
            String run = testData.get(Integer.parseInt(rowNumber)).get("Run");
            String Email = testData.get(Integer.parseInt(rowNumber)).get("Email");
            String Password = testData.get(Integer.parseInt(rowNumber)).get("Password");
            String Scenario = testData.get(Integer.parseInt(rowNumber)).get("Scenario");

            lpage.username(Email);
            System.out.println(Email);
            lpage.password(Password);
            System.out.println(Password);
        }
    }

    @When("Click on Login button")
    public void clickOnLoginButton() {
        lpage.clickbutton();
    }

    @Then("verify the Login")
    public void verifyTheLogin() throws InterruptedException {
        lpage.verifyLogin();


    }

    @Given("login into the Skillsignal Application")
    public void loginIntoTheSkillsignalApplication() throws InterruptedException {
        lpage.login();
    }


}

