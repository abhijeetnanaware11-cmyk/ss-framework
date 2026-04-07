package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.WorkersPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class WorkerStepDefinition {
    WorkersPage wpage = new WorkersPage();

    @Given("Click on Workers page")
    public void click_on_Workers_page() throws InterruptedException {
        wpage.clickOnWorkers();
    }

    @Given("Verify Workers page")
    public void verify_Workers_page() throws InterruptedException {
        wpage.verifyWorkersPage();
    }

    @Given("Add WorkersInformation from {string} and rownumber {string}")
    public void add_WorkersInformation_from_and_rownumber(String AddWorkers, String rn) throws InterruptedException, IOException, InvalidFormatException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", AddWorkers);

        String mob = testData.get(Integer.parseInt(rn)).get("Mobile Number");
        String first = testData.get(Integer.parseInt(rn)).get("First Name");
        String last = testData.get(Integer.parseInt(rn)).get("Last Name");
        String mail = testData.get(Integer.parseInt(rn)).get("Email");
        String zip = testData.get(Integer.parseInt(rn)).get("Zip Code");
        wpage.addWorkers(mob,first,last,mail,zip);

    }




}
