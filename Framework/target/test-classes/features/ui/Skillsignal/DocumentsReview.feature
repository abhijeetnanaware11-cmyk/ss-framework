@Document
Feature: Documents Review List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS007 @DocumentsReview
  Scenario:Verify DocumentsReview
    Given Click on DocumentsReview page
    And Verify DocumentsReview page