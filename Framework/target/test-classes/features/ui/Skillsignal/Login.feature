Feature: Login Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application

  @SS001 @login
  Scenario Outline:Login into the application successfully
    Given Enter Email and Password from given sheetname "<sheetName>" and rownumber "<RowNumber>"
   # When  Click on Login button
   # Then  verify the Login

    Examples:
    |sheetName|RowNumber|
    | Login   | 0       |







