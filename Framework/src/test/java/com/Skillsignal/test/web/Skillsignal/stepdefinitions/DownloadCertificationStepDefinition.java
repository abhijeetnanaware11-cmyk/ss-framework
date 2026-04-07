package com.Skillsignal.test.web.Skillsignal.stepdefinitions;

import com.Skillsignal.test.web.Skillsignal.pages.CertificationPage;
import com.Skillsignal.test.web.Skillsignal.pages.DownloadCertificationPage;
import io.cucumber.java.en.Given;

public class DownloadCertificationStepDefinition {
   DownloadCertificationPage dp = new DownloadCertificationPage();
    @Given("Click on Download Certification page")
    public void click_on_Download_Certification_page() throws InterruptedException {
        dp.downloadCertification();
    }
}
