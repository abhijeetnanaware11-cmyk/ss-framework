package com.Skillsignal.test.common;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.hooks.Hooks;
import io.cucumber.java.en.Given;

public class CommonUiStepDef extends Browserfactory {
    @Given("Invoke the browser")
    public void invoke_the_browser() {
        Hooks.UI_OR_API="UI";
        Launch();
    }

    @Given("{string} Testing")
    public void testing_api_or_ui(String uiOrApi) {
        Hooks.UI_OR_API=uiOrApi;
    }


}
