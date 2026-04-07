package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.AddPowerUserPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddPowerUserStepDefinition {
    AddPowerUserPage addpow = new AddPowerUserPage();
    @Given("Enter Power User from {string} and rownumber {string}")
    public void enter_Power_User_from_and_rownumber(String AddPowerUser, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", AddPowerUser);

        String first = testData.get(Integer.parseInt(rn)).get("First Name");
        String last = testData.get(Integer.parseInt(rn)).get("Last Name");
        String phone = testData.get(Integer.parseInt(rn)).get("Mobile Number");
        String email = testData.get(Integer.parseInt(rn)).get("Email ID");
        addpow.addPowerUser(first,last,phone,email);
    }

}
