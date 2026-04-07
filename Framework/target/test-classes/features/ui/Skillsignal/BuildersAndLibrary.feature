@FromBuilder
Feature: BuildersAndLibrary List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application


  @SS009 @FromBuildersAndLibrary
  Scenario:Verify BuildersAndLibrary
    Given Click on BuildersAndLibrary page
    And Verify BuildersAndLibrary page


  @FTC_006 @ArchivedTemplate
  Scenario:Verify Archived Template
    Given Click on Acrchived template and verify

  @FTC_004 @SearchtheDocuments
  Scenario:Verify Search filed
    Given Click on Search field and verify

  @FTC_007 @CreateNewDocument
  Scenario Outline:Create NewDocument
    Given Enter New Document from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName     |RowNumber|
      | CreateNewDoc | 0       |


  @SS020 @Configuration
  Scenario Outline:Configuration
    Given Enter DocumentType from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName      |RowNumber|
      | Configuration | 0       |





