package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.ObservationSettingPage;
import com.Skillsignal.test.web.Skillsignal.pages.ObservationsPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ObservationSettingStepDefinition {
   ObservationSettingPage obpage = new ObservationSettingPage();

    @Given("Enter ObservationSettingInformation from {string} and rownumber {string}")
    public void enter_ObservationSettingInformation_from_and_rownumber(String ObserveSetting, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/Tech_SS_Final/SS Framework/SS Framework/Framework/testdata/Testdata.xlsx", ObserveSetting);

        String OT = testData.get(Integer.parseInt(rn)).get("Observation Type");
        String OC = testData.get(Integer.parseInt(rn)).get("Observation Category");
        String SS = testData.get(Integer.parseInt(rn)).get("Severity Scale");
        String SR = testData.get(Integer.parseInt(rn)).get("Safety Rule");
      obpage.ObservationSetting(OT,OC,SS,SR);

    }
    }

