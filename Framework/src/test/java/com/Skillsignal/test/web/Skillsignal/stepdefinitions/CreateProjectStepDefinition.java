package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.CreateProject;
import com.Skillsignal.test.web.Skillsignal.pages.LoginPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class CreateProjectStepDefinition {
    CreateProject cppage = new CreateProject();
    LoginPage lpage = new LoginPage();


    @Given("Enter SiteInformation from {string} and rownumber {string}")
    public void enter_SiteInformation_from_and_rownumber(String AddSite, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", AddSite);

        String sitename = testData.get(Integer.parseInt(rn)).get("SiteName");
        String startdate = testData.get(Integer.parseInt(rn)).get("StartDate");
        String enddate = testData.get(Integer.parseInt(rn)).get("EndDate");
        String add = testData.get(Integer.parseInt(rn)).get("Address");
        String add1 = testData.get(Integer.parseInt(rn)).get("Address1");
        String city = testData.get(Integer.parseInt(rn)).get("City");
        String state = testData.get(Integer.parseInt(rn)).get("State");
        String zip = testData.get(Integer.parseInt(rn)).get("ZipCode");
        String as = testData.get(Integer.parseInt(rn)).get("ActiveStatus");
        String ps = testData.get(Integer.parseInt(rn)).get("ProjectSurface");
        String pv = testData.get(Integer.parseInt(rn)).get("ProjectValue");
        String sv = testData.get(Integer.parseInt(rn)).get("Search");
        cppage.addsite(sitename,startdate,enddate,add,add1,city,state,zip,as,ps,pv,sv);

    }



}
