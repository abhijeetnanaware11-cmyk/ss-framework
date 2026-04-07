@Project
Feature: To Validate Project/Sites Test case scenarios

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application


  @TC001 @SiteInfoAndSetup
  Scenario:Verify SiteInfoSetup
    Given Click on Particular Site
    And Verify SiteInfoAndSetup

  @SS002 @CreateProject
  Scenario Outline:Create project
    Given Enter SiteInformation from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName|RowNumber|
      | AddSite | 0       |

  @SS003 @EditProject
  Scenario Outline:Create project
    Given EditProject SiteInformation from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName|RowNumber|
      | EditSite| 0       |

    @TC_041 @AddUser
      Scenario:To test the Add User functionality in peoples tab
      Given To create add user in people tab

  @TC_039 @SearchUser
  Scenario:To test the Search User functionality in peoples tab
    Given To Search user in people tab

    @TC_34 @Broadcastlocation
    Scenario:To test the Broadcast location in Project Configuration
      Given To validate Broadcast location in Project Configuration

      @TC_30 @HoistOnSite
      Scenario:To test HoistOnSite in Project Configuration
        Given To validate HoistOnSite in Project Configuration

  @SS019 @AddUser
  Scenario Outline:Add User
    Given Enter UserInformation from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName|RowNumber|
      | AddUser | 0       |


  @SS018 @SiteInfoAndSetup
  Scenario:Verify SiteInfoSetup
    Given Click on Particular Site
    And Verify SiteInfoAndSetup

