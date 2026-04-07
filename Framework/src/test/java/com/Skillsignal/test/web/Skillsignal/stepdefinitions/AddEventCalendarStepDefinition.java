package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.AddEventCalendarPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEventCalendarStepDefinition {

    AddEventCalendarPage event = new AddEventCalendarPage();

    @Given("Get Event information from {string} and rownumber {string}")
    public void get_Event_information_from_and_rownumber(String AddEvent, String rn) throws InterruptedException, IOException, InvalidFormatException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:\\Users\\HP\\Downloads\\SS Framework/Framework/testdata/Testdata.xlsx", AddEvent);

        String nam = testData.get(Integer.parseInt(rn)).get("Event Name");
        String loca = testData.get(Integer.parseInt(rn)).get("Event Location");
       event.createEvent(nam,loca);

    }

}

