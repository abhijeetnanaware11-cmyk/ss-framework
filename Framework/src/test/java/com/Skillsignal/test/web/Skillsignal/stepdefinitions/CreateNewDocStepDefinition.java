package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.ArchivedTemplatePage;
import com.Skillsignal.test.web.Skillsignal.pages.CreateNewDocPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class CreateNewDocStepDefinition {
    CreateNewDocPage newdoc = new CreateNewDocPage();

    @Given("Enter New Document from {string} and rownumber {string}")
    public void enter_New_Document_from_and_rownumber(String CreateNewDoc, String rn) throws IOException, InvalidFormatException, InterruptedException {
        ExcelReader reader = new ExcelReader();
        List<Map<String,String>> testData =
                reader.getData("C:/Users/dell/Desktop/24032025/SS Framework/Framework/testdata/Testdata.xlsx", CreateNewDoc);

        String docname = testData.get(Integer.parseInt(rn)).get("Document Name");
        String docdes = testData.get(Integer.parseInt(rn)).get("Document Description");
        String docpro = testData.get(Integer.parseInt(rn)).get("Project Name");
        newdoc.CreateNewDocument(docname,docdes,docpro);

    }
}
