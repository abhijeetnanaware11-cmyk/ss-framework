package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.BuilderAndLibraryPage;
import io.cucumber.java.en.Given;


public class BuidersStepDefinition {
    BuilderAndLibraryPage blpage = new BuilderAndLibraryPage();

    @Given("Click on BuildersAndLibrary page")
    public void click_on_BuildersAndLibrary_page() throws InterruptedException {
        blpage.builderAndLibraryPage();
    }

    @Given("Verify BuildersAndLibrary page")
    public void verify_BuildersAndLibrary_page() throws InterruptedException {
        blpage.verifyBuilderAndLibraryPage();
    }


    @Given("Click on Search field and verify")
    public void click_on_Search_field_and_verify() throws InterruptedException {
        blpage.search();
    }



}
