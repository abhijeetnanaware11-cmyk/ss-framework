package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.AddUserPage;
import com.Skillsignal.test.web.Skillsignal.pages.CreateProject;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddUserStepDefinition {
    AddUserPage appage = new AddUserPage();

    @Given("Enter UserInformation from {string} and rownumber {string}")
    public void enter_UserInformation_from_and_rownumber(String AddUser, String rn) throws IOException, InvalidFormatException, InterruptedException {

        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", AddUser);

        String mn = testData.get(Integer.parseInt(rn)).get("Mobile Number");
        String fn = testData.get(Integer.parseInt(rn)).get("First Name");
        String ln = testData.get(Integer.parseInt(rn)).get("Last Name");
        String mail = testData.get(Integer.parseInt(rn)).get("Email");
       appage.addUser(mn,fn,ln,mail);
    }
}
