package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DailySurvey;
import io.cucumber.java.en.Given;
import org.testng.Assert;

public class DailySurveyStepDefinition {
    DailySurvey scrpage = new DailySurvey();

    @Given("Click on Daily Survey Change Request menu and verify")
    public void click_on_daily_survey_change_request_menu_and_verify() throws InterruptedException {
        scrpage.openSurveyChangeRequest();
    }

    @Given("Expand project dropdown and select site")
    public void expand_project_dropdown_and_select_site() throws InterruptedException {
        scrpage.selectSite();
    }

    @Given("Verify Existing Questions and New Questions sections are displayed")
    public void verify_existing_questions_and_new_questions_sections_are_displayed() {
        Assert.assertTrue(scrpage.areQuestionSectionsDisplayed(),
                "Existing Questions / New Questions sections are not displayed");
    }

    @Given("Enter new question {string}")
    public void enter_new_question(String question) throws InterruptedException {
        scrpage.enterQuestion(question);
    }

    @Given("Select trigger alert radio button")
    public void select_trigger_alert_radio_button() throws InterruptedException {
        scrpage.selectYesRadio();
    }

    @Given("Click on Submit button")
    public void click_on_submit_button() throws InterruptedException {
        scrpage.clickSubmit();
    }

    @Given("Click on Yes in confirmation popup")
    public void click_on_yes_in_confirmation_popup() throws InterruptedException {
        scrpage.clickPopupYes();
    }

    @Given("Verify success message is displayed")
    public void verify_success_message_is_displayed() {
        Assert.assertTrue(scrpage.isSuccessMessageDisplayed(), "Success message is not displayed");
    }
}