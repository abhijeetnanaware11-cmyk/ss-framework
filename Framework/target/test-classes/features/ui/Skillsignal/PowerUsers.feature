@powerUser
Feature: Power Users Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS011 @PowerUsers
  Scenario:Verify PowerUsers
    Given Click on PowerUsers page
      And Verify PowerUsers page


  @SS025 @AddPowerUser
  Scenario Outline:To Add PowerUser
    Given Enter Power User from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName|RowNumber|
      | AddPowerUser | 0  |