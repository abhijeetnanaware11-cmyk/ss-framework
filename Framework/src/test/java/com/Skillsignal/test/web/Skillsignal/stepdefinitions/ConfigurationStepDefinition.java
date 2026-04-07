package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.ConfigurationBuildersPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ConfigurationStepDefinition {

    ConfigurationBuildersPage con = new ConfigurationBuildersPage();

    @Given("Enter DocumentType from {string} and rownumber {string}")
    public void enter_DocumentType_from_and_rownumber(String Configuration, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", Configuration);

        String DT = testData.get(Integer.parseInt(rn)).get("Document Type");
        con.configurationBuilders(DT);
    }
}
