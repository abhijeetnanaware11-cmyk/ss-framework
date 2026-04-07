package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewSilkSignalVideosPage;
import io.cucumber.java.en.Given;

public class ViewSilkSignalVideoStepDefinition {
    ViewSilkSignalVideosPage  vidpage = new ViewSilkSignalVideosPage();

    @Given("Click on SilkSignal videos and view")
    public void click_on_SilkSignal_videos_and_view() throws InterruptedException {
        vidpage.ViewSilkSignalVideo();
    }
}
