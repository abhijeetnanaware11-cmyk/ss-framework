package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewSpanishCourseListPage;
import io.cucumber.java.en.Given;

public class ViewSpanishCourseStepDefinition {
    ViewSpanishCourseListPage spanish = new ViewSpanishCourseListPage();
    @Given("Click on Spanish courses")
    public void click_on_Spanish_courses() throws InterruptedException {
        spanish.spanishCourses();
    }
}
