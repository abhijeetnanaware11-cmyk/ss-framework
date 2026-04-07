@Premobilization
Feature: To View PreMobilization Admin List page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @PRE_001 @Search
  Scenario Outline:Verify Search Functionality
    Given Get the data from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      | sheetName            | RowNumber |
      | SearchPreMobilization| 0         |

  @PRE_002 @ViewPreMobilizationAdmin
  Scenario:Verify the PreMobilization Admin List Page
    Given Click on PreMobilization Admin Menu

  @PRE_003 @WebpagePreMobilization
  Scenario:View web Page in Pre Mobilization
    Given Click on Web Page and verify

  @PRE_004 @EditPreMobilization.
  Scenario:Verify edit pre- mobilization
    Given Click on Edit button in list page

  @PRE_005 @VerifyAcceptButton
  Scenario:Verify Accept button pre mobilization
    Given Click on accept button

  @PRE_006 @RejectPreMobilization.
  Scenario:Verify Reject button pre mobilization
    Given Click on Reject button

  @SS046 @EditPreMobilization
  Scenario:Edit the Pre Mobilization
    Given Click on Edit