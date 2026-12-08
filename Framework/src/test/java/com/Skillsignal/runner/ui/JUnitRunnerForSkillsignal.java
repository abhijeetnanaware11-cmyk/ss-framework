package com.Skillsignal.runner.ui;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/**
 * Use this class in IntelliJ when the TestNG plugin is not installed.
 * Click the green play icon next to the class name, then Run.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "classpath:features",
        glue = {
                "com.Skillsignal.test.common",
                "com.Skillsignal.test.web.Skillsignal.stepdefinitions",
                "com.Skillsignal.hooks"
        },
        plugin = {"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
       tags = "@observations",
        monochrome = true,
        strict = true
)
public class JUnitRunnerForSkillsignal {
}
