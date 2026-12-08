@dailysurvey
Feature: Daily Survey Change Request

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application
    And Click on Daily Survey Change Request menu and verify

  @sc01
  Scenario: Verify project dropdown and site selection
    Given Expand project dropdown and select site
    Then Verify Existing Questions and New Questions sections are displayed

  @sc02
  Scenario: Add a new survey question and submit
    Given Expand project dropdown and select site
    And Enter new question "Test1"
    And Select trigger alert radio button
    And Click on Submit button
    And Click on Yes in confirmation popup
    Then Verify success message is displayed