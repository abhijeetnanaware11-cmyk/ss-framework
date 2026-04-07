package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.automation.util.ExcelReader;
import com.Skillsignal.test.web.Skillsignal.pages.AlertsPage;
import com.Skillsignal.test.web.Skillsignal.pages.ArchivedTemplatePage;
import com.Skillsignal.test.web.Skillsignal.pages.CreateNewDocPage;
import io.cucumber.java.en.Given;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ArchiveTemplateStepDefinition {
    ArchivedTemplatePage arch = new ArchivedTemplatePage();
    CreateNewDocPage newdoc = new CreateNewDocPage();

    @Given("Click on Acrchived template and verify")
    public void click_on_Acrchived_template_and_verify() throws InterruptedException {
       newdoc.CreateNewDocument("ACRL","Related to Accidental reports","VPR LTD");
       Thread.sleep(5000);
       newdoc.archiveDocument("ACRL");
    }


}



