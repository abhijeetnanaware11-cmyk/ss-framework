package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.ReportsPage;
import com.Skillsignal.test.web.Skillsignal.pages.VideosPage;
import io.cucumber.java.en.Given;

import java.io.IOException;

public class VideosStepDefinition {
   VideosPage vpage = new VideosPage();

   @Given("Click on Videos page")
   public void click_on_Videos_page() throws InterruptedException {
     vpage.clickOnVideos();
   }

   @Given("Verify Videos page")
   public void verify_Videos_page() throws InterruptedException {
      vpage.verifyVideosPage();

   }


   @Given("Click on Videos in Requirements video tab")
   public void click_on_Videos_in_Requirements_video_tab() throws InterruptedException {
      vpage.clickOnVideos();
      vpage.verfyTheOption();
   }
   @Given("Click on Add Videos in Requirements video tab")
   public void click_on_Add_Videos_in_Requirements_video_tab() throws InterruptedException, IOException {
      vpage.clickOnVideos();
      vpage.requirmentAddVideo();
   }

   @Given("Click on optioanl Videos")
   public void click_on_optioanl_Videos() throws InterruptedException {
      vpage.clickOnVideos();
      vpage.verifyOptionalVideo();
   }


   @Given("Click on Add")
   public void click_on_Add() throws InterruptedException {
      vpage.clickOnVideos();
      vpage.verifyOptionalVideo();

   }




}
