package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.CreateProject;
import com.Skillsignal.test.web.Skillsignal.pages.EditProject;
import com.Skillsignal.test.web.Skillsignal.pages.LoginPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class EditProjectStepDefinition {
    EditProject epage = new EditProject();
    LoginPage lpage = new LoginPage();

    @Given("EditProject SiteInformation from {string} and rownumber {string}")
    public void editproject_SiteInformation_from_and_rownumber(String EditSite, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", EditSite);
        String address = testData.get(Integer.parseInt(rn)).get("Address");
        epage.EditProject(address);
    }



}
