@message
Feature: Message List Page

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @SS054 @MessageListPage
  Scenario:Message Menu List Page
    Given Click on Message Menu and verify

    @MSG001 @GroupChat
    Scenario:To validate Group Chat
      Given Click on Group chat and verify

  @MSG002 @IndividualChat
  Scenario:To validate Individual  Chat
    Given Click on Individual chat and verify

  @MSG003 @DeleteGroupChat
  Scenario:To validate delete Group  Chat
    Given Click on Delete button in Group chat and verify

  @MSG004 @DeleteIndividualChat
  Scenario:To validate Individual  Chat
    Given Click on Delete button in Individual chat and verify

  @MSG005 @EditGroupChat
  Scenario:To Update Group  Chat
    Given Click on Update button in Group chat and verify