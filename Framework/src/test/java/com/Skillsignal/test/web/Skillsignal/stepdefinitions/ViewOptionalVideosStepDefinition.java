package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewOptionalVideosPage;
import io.cucumber.java.en.Given;

public class ViewOptionalVideosStepDefinition {
    ViewOptionalVideosPage optionalpage = new ViewOptionalVideosPage();

    @Given("Click on Optional Videos")
    public void click_on_Optional_Videos() throws InterruptedException {
        optionalpage.ViewOptionalVideo();
    }
}
