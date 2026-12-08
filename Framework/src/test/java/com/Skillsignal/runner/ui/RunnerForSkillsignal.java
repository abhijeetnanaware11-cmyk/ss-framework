package com.Skillsignal.runner.ui;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.Skillsignal.test.common", "com.Skillsignal.test.web.Skillsignal.stepdefinitions", "com.Skillsignal.hooks"},
        plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = {"@requirements"},
        monochrome = true,strict = true
        //publish = true
)

public class RunnerForSkillsignal extends AbstractTestNGCucumberTests  {

}
