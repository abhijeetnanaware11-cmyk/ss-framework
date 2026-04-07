@Incident
Feature: Incident Configuration Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS023 @IncidentConfiguration
  Scenario:Verify IncidentConfiguration Page
    Given Click on Incident Configuration page
    And Verify Incident Configuration page

  @SS024 @NewIncidentReport
  Scenario:Verify NewIncidentReport Page
    Given Click on NewIncidentReport page
    And Verify NewIncidentReport page

    @INC_001 @AddReport
    Scenario:Verify AddIncident
      Given Click on Add Report and confirm

      @INC_002 @editConfig
      Scenario:Verify Edit Configuration
        Given Click on Configuration and edit the information

  @INC_003 @AddNearmiss
  Scenario:Verify Edit Configuration
    Given Click on Near Miss in optin in new incident report