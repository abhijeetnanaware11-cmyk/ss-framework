@Tool
Feature: ToolBox Talks Library List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS053 @ToolBoxTalksLibrary
  Scenario:Tool Box Talks Library List page
    Given Click on Tool Box Talks Library and verify

    @TT001 @CreateDco
    Scenario:Create Documents in Tool Box Talks Library
      Given Click on Create New Document button in Tool Box Talks Library page

      @TT002 @Archieved
      Scenario:Archived Template in Tool Box Talks Library
        Given Click on Archived template in Tool Box Talks Library page