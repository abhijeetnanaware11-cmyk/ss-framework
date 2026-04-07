@calendar
Feature: Calendar List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS016 @Calendar
  Scenario:Verify Calendar
    Given Click on Calendar page
    And Verify Calendar page


  @SS034 @AddEvent
  Scenario Outline:Verify Add event in calendar page
    Given Get Event information from "<sheetName>" and rownumber "<RowNumber>"
    Examples:
      |sheetName     |RowNumber|
      | AddEvent     | 0       |


  @SS036 @EditEvent
  Scenario:Edit Event Info
    Given Click on Edit Event and verify

  @SS030 @AlertsCalendarView
  Scenario:Verify Calendar View page
    Given Click on Calendar View tab


  @SS037 @DeleteEvent
  Scenario:Delete Event Info
    Given Click on Delete Event and verify


  @SS035 @ViewEvent
  Scenario:View Event Info
    Given Click on Event and verify