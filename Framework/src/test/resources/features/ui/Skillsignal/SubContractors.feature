@SubContractors
Feature:SubContractors

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @TC_012 @SubContractors
  Scenario Outline:SubContractors
    Given Enter ContractorsInformation from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName|RowNumber|
      | AddSub  | 0       |

    @SUB_013 @ArchiveClients
    Scenario:SubContractors
      Given Click on Arcive button and verify

      @SUB_014 @AddOwnSubsClients
      Scenario:Add More for own project
        Given Click on add and verify
