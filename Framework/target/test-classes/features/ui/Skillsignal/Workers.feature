@workers
Feature:Validating Workers Module

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS006
  Scenario Outline:Verify Workers
    Given Click on Workers page
    And Verify Workers page
    And Add WorkersInformation from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      | sheetName | RowNumber |
      | AddWorkers| 0         |

  @SS050 @Certification
  Scenario:Certification
    Given Click on Certification dropdown and verify

  @SS033 @ViewDetails
  Scenario:Verify Details in alerts
    Given Click on View Details

  @WRKTC_005 @ArchivedWorkersListPage
  Scenario:View Archieved Workers List Page
    Given Click on Archieved Workers

  @WRKTC_006 @ArchivedCertification
  Scenario:Verify Certification dropdown in Archived List Page
    Given Click on certification and verify

  @SS051 @DownloadAttendance
  Scenario:Download Attendance
    Given Click on Download Attendance and verify

  @SS049 @DeactivateWorkers
  Scenario:ReactivateWorkers
    Given Click on Deactivate Workers

