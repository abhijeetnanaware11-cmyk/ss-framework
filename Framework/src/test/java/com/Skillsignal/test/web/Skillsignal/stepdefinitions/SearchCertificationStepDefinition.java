package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.SearchTheCertificationPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SearchCertificationStepDefinition {
    SearchTheCertificationPage sp = new SearchTheCertificationPage();

    @Given("Get the Data from {string} and rownumber {string}")
    public void get_the_Data_from_and_rownumber(String SearchCertification, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/Tech_SS_Final/SS Framework/SS Framework/Framework/testdata/Testdata.xlsx", SearchCertification);

        String SC = testData.get(Integer.parseInt(rn)).get("Search");
        sp.downloadCertification(SC);
    }
}
