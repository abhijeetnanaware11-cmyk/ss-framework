package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.SearchTrainingResourcesPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SearchTrainingResourcesStepDefinition {
    SearchTrainingResourcesPage str = new SearchTrainingResourcesPage();

    @Given("Get the Resource Name from {string} and rownumber {string}")
    public void get_the_Resource_Name_from_and_rownumber(String TrainingResource, String rn) throws IOException, InvalidFormatException, InterruptedException {

        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/Tech_SS_Final/SS Framework/SS Framework/Framework/testdata/Testdata.xlsx", TrainingResource);

        String OT = testData.get(Integer.parseInt(rn)).get("Traning Resources");
        str.searchTheTrainingResources(OT);
    }
}
