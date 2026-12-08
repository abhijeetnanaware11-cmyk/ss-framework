@requirements
Feature: Worker Requirements

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @wr01
  Scenario: Verify Worker Requirements page opens
    Given Click on Worker Requirements menu and verify

  @wr02
  Scenario: Verify saving worker requirements
    Given Click on Worker Requirements menu and verify
    And Click on Save button and verify

  @wr03
  Scenario: Verify generate report popup and select project from dropdown
    Given Click on Worker Requirements menu and verify
    And Click on Save button and verify
    And Click on Generate Report and verify
    And Verify dropdown list and select

  @wr04
  Scenario: Verify project name in generate report popup
    Given Click on Worker Requirements menu and verify
    And Click on Save button and verify
    And Click on Generate Report and verify
    And Click on project name and verify

  @wr05
  Scenario: Verify attendance download
    Given Click on Worker Requirements menu and verify
    And Click on Save button and verify
    And Click on Generate Report and verify
    And Verify dropdown list and select
    And Download attendance on download button

#@requirements
#Feature: Worker Requirements
#
#  Background:
#    Given Invoke the browser
#    Given Open SkillSignal application
#    Given login into the Skillsignal Application
#
#  @wr01 @
#  Scenario: Open Worker Requirements
#    Given Click on Worker Requirements menu and verify
#
#  @wr02
#   Scenario: Open Worker Requirements
#     Given Click on Save button and verify
#     And Verify pop up for saving
#
#  @wr03
#  Scenario: Open Worker Requirements
#    Given Click on Generate Report and verify
#    And Verify dropdown list and select
#
#  @wr04
#   Scenario: Open Worker Requirements
#     Given Click on project name and verify
#
#  @wr05
#   Scenario: Open Worker Requirements
#     Given Download attendance on download button
