package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.SearchPreMobilizationPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SearchPreMobilizationStepDefinition {
    SearchPreMobilizationPage sea = new SearchPreMobilizationPage();

    @Given("Get the data from {string} and rownumber {string}")
    public void get_the_data_from_and_rownumber(String SearchPreMobilization, String rn) throws IOException, InvalidFormatException, InterruptedException {

        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", SearchPreMobilization);

        String da = testData.get(Integer.parseInt(rn)).get("Site Name");
        sea.searchPreMobilization(da);
    }

}
