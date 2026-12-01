@dashboard
Feature: Data Dashboard

  Background:
    Given Invoke the browser
    Given Open SkillSignal application
    Given login into the Skillsignal Application

  @DB001
  Scenario: Open Data Dashboard
    Given Click on Data Dashboard menu and verify

  @DB002
  Scenario: Open each dashboard menu and click Download
    Given Open each Data Dashboard menu and click Download
