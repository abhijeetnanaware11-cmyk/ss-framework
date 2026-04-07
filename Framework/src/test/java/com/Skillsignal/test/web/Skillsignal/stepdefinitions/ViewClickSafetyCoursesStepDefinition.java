package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ViewClickSafetyCoursesPage;
import io.cucumber.java.en.Given;

public class ViewClickSafetyCoursesStepDefinition {
    ViewClickSafetyCoursesPage viewcourse = new ViewClickSafetyCoursesPage();


    @Given("Click on view courses")
    public void click_on_view_courses() throws InterruptedException {
        viewcourse.viewCourses();
    }
}
