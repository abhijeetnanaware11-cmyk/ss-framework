@permits
Feature: Permits

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application
    And Click on Permits menu and verify

  @pm01
  Scenario: Verify Permits landing page buttons
    Then Verify Permits landing page buttons are displayed

  @pm02
  Scenario: Verify Add New Permit popup opens
    Given Click on Add New Permit button
    Then Verify Add New Permit popup fields

  @pm03
  Scenario: Add a new permit
    Given Click on Add New Permit button
    And Enter new permit details and click on Add

  @pm04
  Scenario: Verify filter panel opens
    Given Click on Filter icon
    Then Verify filter panel is displayed

  @pm05
  Scenario: Verify Exclude Expired Permits toggle
    Given Click on Exclude Expired Permits toggle

  @pm06
  Scenario: Verify Select All permits
    Given Click on Select All checkbox

  @pm07
  Scenario: Verify Create Report using Select All
    Given Click on Select All checkbox
    And Click on Create Report button


#  @permits_e2e
#  Scenario: Verify complete Permits module functionality
#    Given Click on Permits menu and verify
#    Then Verify Permits landing page buttons are displayed
#    And Click on Add New Permit button
#    And Verify Add New Permit popup fields
#    And Enter new permit details and click on Add
#    And Click on Exclude Expired Permits toggle
#    And Click on Select All checkbox
#    And Click on Create Report button
#    And Click on Filter icon
#    And Verify filter panel is displayed