package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class VideosPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Videos')]")
    WebElement Videos;
    @FindBy(xpath = "//button[contains(@class,'btn add_new_video')][1]")
    WebElement add;
    @FindBy(xpath = "//input[contains(@id,'video_title')]")
    WebElement title;
    @FindBy(xpath = "//textarea[contains(@id,'video_description')]")
    WebElement textarea;
    @FindBy(xpath = "//button[contains(@class,'button')]")
    WebElement upload;
    @FindBy(xpath = "/html/body/div[3]/div/div/div[2]/form/div/div[3]/div/input")
    WebElement choosefile;
    @FindBy(xpath = "//button[contains(text(),'Add Video')]")
    WebElement addvdo;
    @FindBy(xpath = "//button[contains(@class,'btn add_new_video')][1]")
    WebElement close;
    @FindBy(xpath = "//a[contains(@title,'Info')]")
    WebElement info;
    @FindBy(xpath = "//h5[contains(text(),'View')]/following-sibling::button[contains(@class,'btn-close')]")
    WebElement closeinfo;
    @FindBy(xpath = "//a[contains(@title,'Edit')]")
    WebElement edit;
    @FindBy(xpath = "//h5[contains(text(),'Update Video')]/following-sibling::button[contains(@class,'btn-close')]")
    WebElement closeedit;
    @FindBy(xpath = "//a[contains(@title,'Delete')]")
    WebElement delete;
    @FindBy(xpath = "//button[contains(text(),'Cancel')]")
    WebElement cancle;
    @FindBy(xpath = "//a[contains(text(),'Optional Videos')]")
    WebElement optionalvideos;
    @FindBy(xpath = "//button[contains(@data-type,'optional')]")
    WebElement addoptionalvideos;

    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public VideosPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }


    public void clickOnVideos() throws InterruptedException {
        WebElement element = Videos ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Videos Page :", Videos);
        Thread.sleep(2000);
    }
    public void verifyVideosPage() throws InterruptedException {
        String URL = driver.getCurrentUrl();
        Assert.assertEquals(URL, "https://stress.skillsignal.com:8443/SkillSignal/view/employer/trainingLibrary" );
        sel.captureScreen();
        sel.click("Home Page :", home);
        Thread.sleep(2000);
    }


    public void verfyTheOption() throws InterruptedException {
/*
        sel.click("Silk Signal Videos Page :", add);
        Thread.sleep(2000);
        sel.click("",title);
        Thread.sleep(2000);
        sel.enter("",title,"Test");
        Thread.sleep(2000);
        sel.click("",textarea);
        Thread.sleep(2000);
        sel.enter("",textarea,"Test");
        Thread.sleep(2000);

        File uploadFile = new File("C:\\SS Framework\\Framework\\sampleVideo.mp4");
        WebElement fileInput = upload;
        sel.click("",upload);
        Thread.sleep(5000);
        fileInput.sendKeys(uploadFile.getAbsolutePath());
        Thread.sleep(5000);
        driver.findElement(By.id("file-submit")).click();*/
        sel.click("", info);
        Thread.sleep(2000);
        sel.click("",closeinfo);
        Thread.sleep(2000);
        sel.click("", edit);
        Thread.sleep(2000);
        sel.click("",closeedit);
        Thread.sleep(2000);
        sel.click("", delete);
        Thread.sleep(2000);
        sel.click("",cancle);
        Thread.sleep(2000);

    }
    public void requirmentAddVideo() throws InterruptedException, IOException {
        sel.click("Silk Signal Videos Page :", add);
        Thread.sleep(2000);
        sel.click("",title);
        Thread.sleep(2000);
        sel.enter("",title,"Test");
        Thread.sleep(2000);
        sel.click("",textarea);
        Thread.sleep(2000);
        sel.enter("",textarea,"Test");
        Thread.sleep(5000);
        File uploadFile = new File("C:\\Users\\HP\\Downloads\\SS Framework (1)\\SS Framework\\Framework\\src\\test\\resources\\sampleVideo.mp4");
        WebElement fileInput = choosefile;
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", choosefile);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", choosefile);
       // sel.click("",choosefile);
        Thread.sleep(2000);
        fileInput.sendKeys(uploadFile.getAbsolutePath());
        Thread.sleep(5000);
        Thread.sleep(2000);
sel.click("",addvdo);
       //autoit
       /* File uploadFile = new File("C:\\Users\\dell\\Desktop\\Tech_SS_Final\\SS Framework\\SS Framework\\Framework\\src\\test\\resources\\sampleVideo.mp4");
        Thread.sleep(2000);
        WebElement fileInput = upload;
        Thread.sleep(3000);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", upload);
        Thread.sleep(5000);
        js.executeScript("arguments[0].click();", upload);
        Thread.sleep(4000);

       // upload.sendKeys("src/test/resources/sampleVideo.mp4");
    //  fileInput.sendKeys(uploadFile.getAbsolutePath());
        Thread.sleep(5000);
       Runtime.getRuntime().exec("C:\\Users\\dell\\Documents\\AutoIdRunFile\\FileUpload.exe");
     //   WebElement fileName = driver.findElement(By.id("uploaded-files"));
     //   sel.click("",upload);*/

        Thread.sleep(6000);
    }

    public void verifyOptionalVideo() throws InterruptedException {
        sel.click("",optionalvideos);
        Thread.sleep(5000);
    }
    public void addOptionalVideo() throws InterruptedException {
        sel.click("",addoptionalvideos);
    }
    public void uploadVideo(By locator, String path) {
        WebElement chooseFile = new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(locator));
        LocalFileDetector detector = new LocalFileDetector();
        ((RemoteWebElement) chooseFile).setFileDetector(detector);
        chooseFile.sendKeys(path);
    }
}
