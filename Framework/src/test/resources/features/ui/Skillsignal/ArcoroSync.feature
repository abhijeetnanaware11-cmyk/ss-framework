@Arcoro
Feature: Arcoro Sync List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS056 @ArcoroSyncListPage
  Scenario:Arcoro Sync List Page List Page
    Given Click on Arcoro Sync List Page Menu and verify

  @TC_001 @ArcoroLogin
  Scenario:Check Edit configuration functionality
    Given Login Arcoro Account and verify

  @TC_002 @Save
  Scenario:verify save configuration for arcoro
    Given Click on Save and verify

  @TC_003 @checkSync
  Scenario:Check sync button of to be sync worker
    Given Click on sync button of to be sync worker

  @TC_004 @search
  Scenario:Check search function
    Given Click on search and verify

