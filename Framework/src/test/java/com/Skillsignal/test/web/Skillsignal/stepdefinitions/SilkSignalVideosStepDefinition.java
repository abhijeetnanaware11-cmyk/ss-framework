package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.SilkSignalVideosPage;
import io.cucumber.java.en.Given;

public class SilkSignalVideosStepDefinition {
    SilkSignalVideosPage sspage = new SilkSignalVideosPage();

    @Given("Click on SilkSignal videos tab and confirm")
    public void click_on_SilkSignal_videos_tab_and_confirm() throws InterruptedException {
        sspage.clickonSilkSignalTab();
    }
}
