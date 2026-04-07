package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ToolboxTalksLibraryPage;
import io.cucumber.java.en.Given;

public class ToolboxTalksLibraryStepDefinition {
    ToolboxTalksLibraryPage tool = new ToolboxTalksLibraryPage();

    @Given("Click on Tool Box Talks Library and verify")
    public void click_on_Tool_Box_Talks_Library_and_verify() throws InterruptedException {
        tool.clickOnToolboxTalksLibrary();
    }


    @Given("Click on Create New Document button in Tool Box Talks Library page")
    public void click_on_Create_New_Document_button_in_Tool_Box_Talks_Library_page() throws InterruptedException {
tool.clickOnCreateNewDoc();
    }

    @Given("Click on Archived template in Tool Box Talks Library page")
    public void click_on_Archived_template_in_Tool_Box_Talks_Library_page() throws InterruptedException {
tool.archivedTemplateTool();
    }
}

