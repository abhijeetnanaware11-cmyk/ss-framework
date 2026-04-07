package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.MessageListPage;
import io.cucumber.java.en.Given;

public class MessageStepDefinition {

    MessageListPage message = new MessageListPage();

    @Given("Click on Message Menu and verify")
    public void click_on_Message_Menu_and_verify() throws InterruptedException {
        message.clickOnMessage();
    }
    @Given("Click on Group chat and verify")
    public void click_on_Group_chat_and_verify() throws InterruptedException {
        message.createGroupChat();
    }

    @Given("Click on Individual chat and verify")
    public void click_on_Individual_chat_and_verify() throws InterruptedException {
        message.indivualChat();
    }

    @Given("Click on Delete button in Group chat and verify")
    public void click_on_Delete_button_in_Group_chat_and_verify() throws InterruptedException {
       message.deleteGroupchat();
    }

    @Given("Click on Delete button in Individual chat and verify")
    public void click_on_Delete_button_in_Individual_chat_and_verify() throws InterruptedException {
        message.deleteIndividualchat();
    }
    @Given("Click on Update button in Group chat and verify")
    public void click_on_Update_button_in_Group_chat_and_verify() throws InterruptedException {
        message.Updatechat();
    }

}
