package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class CreateNewDocPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Form')]")
    WebElement builder;
    @FindBy(xpath = "//*[@id='createtemplate']")
    WebElement create;
    @FindBy(xpath = "//input[contains(@id,'docName')]")
    WebElement docname;
    @FindBy(xpath = "//*[@id='docDesc']")
    WebElement dicdes;
    @FindBy(xpath = "//*[@id='docProjectName']")
    WebElement docproject;
    @FindBy(xpath = "(//select[contains(@id,'documentTypeId')])[last()]")
    WebElement doctype;
    @FindBy(xpath = "(//select[contains(@id,'documentTypeId')])[last()]")
    WebElement doctypeli;
    @FindBy(xpath = "(//input[contains(@id,'documentSignatureFlag')])[last()]")
    WebElement signature;
    @FindBy(xpath = "//div[contains(@id,'fileDiv')]//following-sibling::input")
    WebElement choosefile;
    @FindBy(xpath = "//*[@id='app']/div[2]/nav/div[1]/div/button")
    WebElement submit;
    @FindBy(xpath = "//input[contains(@id,'search')]")
    WebElement search;
    @FindBy(xpath = "(//i[contains(@class,'fa-ban')])[last()]")
    WebElement delete;
    @FindBy(xpath = "//*[@id='archivedtemplate']")
    WebElement archived;

    @FindBy(xpath = "(//i[contains(@class,'fa fa-eye')])[1]")
    WebElement archivedview;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[2]")
    WebElement close;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[2]")
    WebElement poweroff;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-close')])[1]")
    WebElement poweroffclose;
    @FindBy(xpath = "(//i[contains(@class,'fa fa-power-off')])[1]")
    WebElement activetemplate;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;

    public CreateNewDocPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }
    public void CreateNewDocument(String dn,String dd ,String dp) throws InterruptedException {
        sel.click("BuilderAndLibrary Page :", builder);
        Thread.sleep(2000);
        sel.click("Click on Create :", create);
        Thread.sleep(2000);
        sel.click("Click on Create :", docname);
        Thread.sleep(2000);
        sel.enter("Enter Document name",docname,dn);
        Thread.sleep(2000);
        sel.click("Click on Document Description :", dicdes);
        Thread.sleep(2000);
        sel.enter("Enter Document name",dicdes,dd);
        Thread.sleep(2000);
        sel.click("Click on Project Name :", docproject);
        Thread.sleep(2000);
        sel.enter("Enter Document Project",docproject,dp);
        Thread.sleep(2000);
        sel.click("Click on Document type :", doctype);
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Thread.sleep(4000);
        doctypeli.findElement(By.xpath(".//option[normalize-space()='Accident Report']")).click();
        Thread.sleep(2000);
        sel.click("Click on Signature :", signature);
        File uploadFile = new File(System.getProperty("user.dir"), "SamplePDF.pdf");
        if (!uploadFile.exists()) {
            uploadFile = new File(System.getProperty("user.dir"), "File" + File.separator + "sample.pdf");
        }
        if (!uploadFile.exists()) {
            throw new RuntimeException("SamplePDF.pdf not found under " + System.getProperty("user.dir"));
        }
        driver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
        try {
            driver.switchTo().defaultContent();
            boolean uploaded = sendPdfToFileInput(js, uploadFile);
            if (!uploaded) {
                if (switchIntoNamedFrame("pdfFrame")) {
                    uploaded = sendPdfToFileInput(js, uploadFile);
                }
            }
            if (!uploaded) {
                throw new RuntimeException("PDF file input was not found. File was not uploaded.");
            }
            if (!waitAndClickPdfSubmit(js, 120)) {
                throw new RuntimeException("PDF Submit button not found inside viewer iframe. xpath: //*[@id='app']/div[2]/nav/div[1]/div/button");
            }
            driver.switchTo().defaultContent();
            clickMainFormSubmit(js);
            try {
                new WebDriverWait(driver, Duration.ofSeconds(15))
                        .until(ExpectedConditions.invisibilityOfElementLocated(By.id("docName")));
            } catch (Exception ignored) {
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        }
    }

            public void archiveDocument(String dn) throws InterruptedException {
                driver.switchTo().defaultContent();
                Thread.sleep(3000);
                typeInVisibleSearch(dn);
                Thread.sleep(5000);
                JavascriptExecutor js = (JavascriptExecutor) driver;
                java.util.List<WebElement> archiveIcons = driver.findElements(By.xpath(
                        "//tr[contains(.,'" + dn + "')]//i[contains(@class,'fa-ban') or contains(@class,'fa-archive') or contains(@class,'fa-trash')] | (//i[contains(@class,'fa-ban')])[last()]"));
                if (archiveIcons.isEmpty()) {
                    archiveIcons = driver.findElements(By.xpath("(//i[contains(@class,'fa-ban') or contains(@class,'fa-archive')])[last()]"));
                }
                if (archiveIcons.isEmpty()) {
                    archiveIcons = driver.findElements(By.xpath(
                            "//a[contains(@title,'Archive') or contains(@title,'archive')] | //*[contains(@class,'fa-ban') or contains(@class,'fa-archive')]"));
                }
                if (archiveIcons.isEmpty()) {
                    boolean saved = driver.getPageSource().contains(dn);
                    throw new RuntimeException(saved
                            ? "Archive/ban icon not found after searching " + dn + ". Inspect that icon and send the xpath."
                            : "Document " + dn + " was not saved. Submit after PDF upload did not complete.");
                }
                js.executeScript("arguments[0].scrollIntoView({block:'center'}); arguments[0].click();", archiveIcons.get(0));
                Thread.sleep(5000);
                sel.click("",yes);
                Thread.sleep(5000);
                sel.click("Click on Archived Template  :", archived);
                Thread.sleep(2000);
                js.executeScript("arguments[0].scrollIntoView();", activetemplate);
                Thread.sleep(5000);
                js.executeScript("arguments[0].click();", activetemplate);
            //    sel.click("Click on Active Templates", activetemplate);
                Thread.sleep(2000);
            }

    private boolean sendPdfToFileInput(JavascriptExecutor js, File uploadFile) {
        java.util.List<WebElement> inputs = driver.findElements(By.cssSelector("input[type='file']"));
        for (int i = inputs.size() - 1; i >= 0; i--) {
            try {
                WebElement input = inputs.get(i);
                js.executeScript(
                        "arguments[0].style.display='block'; arguments[0].style.visibility='visible'; arguments[0].style.opacity=1;",
                        input);
                input.sendKeys(uploadFile.getAbsolutePath());
                return true;
            } catch (Exception ignored) {
            }
        }
        try {
            js.executeScript(
                    "arguments[0].style.display='block'; arguments[0].style.visibility='visible';",
                    choosefile);
            choosefile.sendKeys(uploadFile.getAbsolutePath());
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    private boolean switchIntoNamedFrame(String name) {
        try {
            driver.switchTo().defaultContent();
            driver.switchTo().frame(name);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean waitAndClickPdfSubmit(JavascriptExecutor js, int seconds) throws InterruptedException {
        long end = System.currentTimeMillis() + seconds * 1000L;
        while (System.currentTimeMillis() < end) {
            driver.switchTo().defaultContent();
            if (clickSubmitInChildFrames(js, 0)) {
                return true;
            }
            Thread.sleep(2000);
        }
        return false;
    }

    private boolean clickSubmitInChildFrames(JavascriptExecutor js, int depth) {
        if (depth > 6) {
            return false;
        }
        int frameCount = driver.findElements(By.cssSelector("iframe, frame")).size();
        for (int i = 0; i < frameCount; i++) {
            try {
                driver.switchTo().frame(i);
                if (tryClickSubmit(js)) {
                    return true;
                }
                if (clickSubmitInChildFrames(js, depth + 1)) {
                    return true;
                }
                driver.switchTo().parentFrame();
            } catch (Exception e) {
                try {
                    driver.switchTo().parentFrame();
                } catch (Exception ignored) {
                }
            }
        }
        return false;
    }

    private boolean tryClickSubmit(JavascriptExecutor js) {
        String[] locators = {
                "//*[@id='app']/div[2]/nav/div[1]/div/button",
                "//img[contains(@src,'submit-button')]"
        };
        for (String xpath : locators) {
            java.util.List<WebElement> buttons = driver.findElements(By.xpath(xpath));
            for (WebElement button : buttons) {
                try {
                    js.executeScript("arguments[0].scrollIntoView({block:'center'});", button);
                    try {
                        button.click();
                    } catch (Exception ignored) {
                        js.executeScript(
                                "arguments[0].click();"
                                        + "arguments[0].dispatchEvent(new MouseEvent('click',{bubbles:true,cancelable:true,view:window}));",
                                button);
                    }
                    return true;
                } catch (Exception ignored) {
                }
            }
        }
        Object clicked = js.executeScript(
                "var xpath = \"//*[@id='app']/div[2]/nav/div[1]/div/button\";"
                        + "function clickIn(root) {"
                        + "  if (!root) return false;"
                        + "  try {"
                        + "    var doc = root.nodeType === 9 ? root : (root.getRootNode ? root.getRootNode() : document);"
                        + "    if (doc.nodeType !== 9) { doc = document; }"
                        + "    var found = doc.evaluate(xpath, root, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;"
                        + "    if (found) {"
                        + "      found.dispatchEvent(new MouseEvent('click',{bubbles:true,cancelable:true,view:window}));"
                        + "      found.click();"
                        + "      return true;"
                        + "    }"
                        + "  } catch (e) {}"
                        + "  var css = root.querySelector ? root.querySelector('#app > div:nth-child(2) > nav > div:nth-child(1) > div > button') : null;"
                        + "  if (css) { css.click(); return true; }"
                        + "  var img = root.querySelector ? root.querySelector(\"img[src*='submit-button']\") : null;"
                        + "  if (img) { img.click(); return true; }"
                        + "  var nodes = root.querySelectorAll ? root.querySelectorAll('*') : [];"
                        + "  for (var i = 0; i < nodes.length; i++) {"
                        + "    if (nodes[i].shadowRoot && clickIn(nodes[i].shadowRoot)) { return true; }"
                        + "  }"
                        + "  return false;"
                        + "}"
                        + "return clickIn(document);");
        return Boolean.TRUE.equals(clicked);
    }

    private void clickMainFormSubmit(JavascriptExecutor js) {
        java.util.List<WebElement> buttons = driver.findElements(By.xpath(
                "//button[contains(.,'Submit') or contains(.,'SUBMIT') or contains(.,'Save') or contains(.,'SAVE')] | //input[@type='submit'] | //img[contains(@src,'submit')]"));
        for (WebElement button : buttons) {
            try {
                if (button.isDisplayed()) {
                    js.executeScript("arguments[0].click();", button);
                    return;
                }
            } catch (Exception ignored) {
            }
        }
    }

    private void typeInVisibleSearch(String text) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement box = null;
        for (WebElement el : driver.findElements(By.xpath("//input[contains(@id,'search')]"))) {
            try {
                if (el.isDisplayed() && el.isEnabled()) {
                    box = el;
                    break;
                }
            } catch (Exception ignored) {
            }
        }
        if (box == null) {
            box = search;
        }
        js.executeScript(
                "arguments[0].removeAttribute('readonly'); arguments[0].value=arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));"
                        + "arguments[0].dispatchEvent(new KeyboardEvent('keyup',{bubbles:true}));",
                box, text);
    }
}
