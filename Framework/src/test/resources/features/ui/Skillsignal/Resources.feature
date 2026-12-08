#@resources
#Feature: resources
#
#  Background:
#    Given Invoke the browser
#    Given Open SkillSignal application
#    Given login into the Skillsignal Application
#    And Click on Permits menu and verify
#
#  @tr01
#    Scenario: Verify Module opening
#    Then Verify Module landing page
#
#  @tr02
#    Scenario: Opening module
#    Given Click on search box and
#    Then Add words to search data

@resources
Feature: Training Resources

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application
    And Click on Training Resources menu and verify

  @tr01
  Scenario: Verify Training Resources page opens
    Then Verify Training Resources search box is displayed

  @tr02
  Scenario: Search with a valid keyword
    Given Enter search keyword "BuildingPoint"
    And Click on search button
    Then Verify search results are displayed

  @tr03
  Scenario: Search with an invalid keyword
    Given Enter search keyword "BuildigPoin"
    And Click on search button
    Then Verify No Data Found message is displayed
