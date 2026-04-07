package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ArchievedWorkersPage;
import com.Skillsignal.test.web.Skillsignal.pages.ArcoroSyncPage;
import io.cucumber.java.en.Given;

public class ArcoroSyncStepDefinition {
    ArcoroSyncPage arcoro = new ArcoroSyncPage();
    @Given("Click on Arcoro Sync List Page Menu and verify")
    public void click_on_Arcoro_Sync_List_Page_Menu_and_verify() throws InterruptedException {
        arcoro.clickOnArcoroSync();
    }

    @Given("Login Arcoro Account and verify")
    public void login_Arcoro_Account_and_verify() throws InterruptedException {
        arcoro.Arcorologin();
    }


    @Given("Click on Save and verify")
    public void click_on_Save_and_verify() throws InterruptedException {
        arcoro.saveConfiguration();
    }


    @Given("Click on sync button of to be sync worker")
    public void click_on_sync_button_of_to_be_sync_worker() throws InterruptedException {
        arcoro.syncWorkers();
    }


    @Given("Click on search and verify")
    public void click_on_search_and_verify() throws InterruptedException {
        arcoro.Searchvalue();
    }


}
