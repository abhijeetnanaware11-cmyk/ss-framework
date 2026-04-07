package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.DocumentReviewPage;
import io.cucumber.java.en.Given;

public class DocumentReviewStepDefinition {
    DocumentReviewPage dpage = new DocumentReviewPage();


    @Given("Click on DocumentsReview page")
    public void click_on_DocumentsReview_page() throws InterruptedException {
      dpage.clickOnDocuments();
    }

    @Given("Verify DocumentsReview page")
    public void verify_DocumentsReview_page() throws InterruptedException {
     // dpage.verifyDocumentsReviewPage();
    }



}
