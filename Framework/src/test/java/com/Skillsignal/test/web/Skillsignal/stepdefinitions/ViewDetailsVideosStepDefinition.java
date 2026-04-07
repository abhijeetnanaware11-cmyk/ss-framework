package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewDetailsVideosPage;
import io.cucumber.java.en.Given;

public class ViewDetailsVideosStepDefinition {
   ViewDetailsVideosPage viewvideo = new ViewDetailsVideosPage();


    @Given("Click on View Details and verify")
    public void click_on_View_Details_and_verify() throws InterruptedException {
        viewvideo.ViewDetailsVideo();
    }

}
