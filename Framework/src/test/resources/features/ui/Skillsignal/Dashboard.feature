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
  Scenario: Executive Summary
    Given Click on Data Dashboard menu and verify
    And Click Executive Summary and Download

  @DB003
  Scenario: Executive Projects
    Given Click on Data Dashboard menu and verify
    And Click Executive Projects and Download

  @DB004
  Scenario: Executive Subs
    Given Click on Data Dashboard menu and verify
    And Click Executive Subs and Download

  @DB005
  Scenario: Daily Highlights Dashboard
    Given Click on Data Dashboard menu and verify
    And Click Daily Highlights select All Project dates and VIEW

  @DB006
  Scenario: Project Tracker
    Given Click on Data Dashboard menu and verify
    And Click Project Tracker select dates and VIEW

  @DB007
  Scenario: Inspections Dashboard
    Given Click on Data Dashboard menu and verify
    And Click Inspections select All dates and VIEW

  @DB008
  Scenario: Observations Dashboard
    Given Click on Data Dashboard menu and verify
    And Click Observations and Download
