package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.SubContractorsPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SubContractsStepDefinition {
    SubContractorsPage spage = new SubContractorsPage();

    @Given("Enter ContractorsInformation from {string} and rownumber {string}")
    public void enter_ContractorsInformation_from_and_rownumber(String AddSub, String rn) throws IOException, InvalidFormatException, InterruptedException {
    ExcelReader reader = new ExcelReader();
    List<Map<String,String>> testData =
    reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", AddSub);

        String sn = testData.get(Integer.parseInt(rn)).get("SiteName");
        String cn = testData.get(Integer.parseInt(rn)).get("CompanyName");
        String db = testData.get(Integer.parseInt(rn)).get("DOBLicence");
        String id = testData.get(Integer.parseInt(rn)).get("IssuedDate");
        String ed = testData.get(Integer.parseInt(rn)).get("ExpiryDate");
        String ad1 = testData.get(Integer.parseInt(rn)).get("Address1");
        String ad2 = testData.get(Integer.parseInt(rn)).get("Address2");
        String ci = testData.get(Integer.parseInt(rn)).get("City");
        String sta = testData.get(Integer.parseInt(rn)).get("State");
        String zc = testData.get(Integer.parseInt(rn)).get("ZipCode");
        spage.createSubContract(sn,cn,db,id,ed,ad1,ad2,ci,sta,zc);
    }

    @Given("Click on Arcive button and verify")
    public void click_on_Arcive_button_and_verify() throws InterruptedException {
        spage.archiveSubclients();
    }


    @Given("Click on add and verify")
    public void click_on_add_and_verify() throws InterruptedException {
   spage.addMore();
    }
}
