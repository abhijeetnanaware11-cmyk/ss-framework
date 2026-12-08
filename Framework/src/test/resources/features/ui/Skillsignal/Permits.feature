@permits
Feature: Permits

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @pr01
  Scenario: Verify Permits Module page opens
    Given Click on Permits and verify

  @pr02
  Scenario: Verify Radio button enable disable
    Given Click on Radio button Disable and Enable
    And Click on Radio button and verify

  @pr03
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