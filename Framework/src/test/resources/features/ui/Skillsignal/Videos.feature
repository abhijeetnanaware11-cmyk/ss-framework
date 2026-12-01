@videos
Feature: Videos List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS017 @Videos
  Scenario:Verify Videos
    Given Click on Videos page
    And Verify Videos page

  @TC_02 @VideoOption
  Scenario:To test the functions of landing page options
    Given Click on Videos in Requirements video tab

  @TC_03 @AddRequirementVideo
  Scenario:To test Add functions of Requirement Video
    Given Click on Add Videos in Requirements video tab

  @TC_04 @OptionalVideos
  Scenario:To verify showing on landing page
    Given Click on optioanl Videos

  @TC_05 @AddOptionalVideos
  Scenario:To verify Add Optional Video
    Given Click on Add

  @SS040 @AddNewVideo
  Scenario:Verify Add New Video button
    Given Click on Add New Video Button and Confirm


  @SS038 @SkillSignalVideos
  Scenario:SilkSignalVideos
    Given Click on SilkSignal videos tab and confirm

  @SS063 @ViewVideos
  Scenario:To View Video in New Tab
    Given Click on View Details and verify

  @SS043 @ViewOptionalVideos
  Scenario:Verify to view the Optional Videos
    Given Click on Optional Videos


  @SS039 @ViewSilkSignalVideos
  Scenario:ViewSilkSignalVideos
    Given Click on SilkSignal videos and view