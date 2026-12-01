package com.Skillsignal.test.web.Skillsignal.pages;

import com.Skillsignal.automation.lib.Browserfactory;
import com.Skillsignal.automation.lib.SeleniumLib;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MessageListPage {
    public WebDriver driver;
    SeleniumLib sel;

    @FindBy(xpath = "//div[contains(@class,'text-center')]//h5[contains(text(),'Message')]")
    WebElement message;
    @FindBy(xpath = "//span[contains(@id,'select2-projectsList-container')]")
    WebElement selecpro;
    @FindBy(xpath = "//li[contains(@class,'select2-results__option')]/following-sibling::li")
    WebElement li;
    @FindBy(xpath = "//p[contains(text(),'New Chat')]")
    WebElement newchat;
    @FindBy(xpath = "//input[contains(@id,'group-name')]")
    WebElement groupname;
    @FindBy(xpath = "//input[contains(@placeholder,'Select Worker')]")
    WebElement workername;
    @FindBy(xpath = "//span[contains(@id,'select2-individual-worker-container')]")
    WebElement individualworkername;
    @FindBy(xpath = "//li[contains(@role,'treeitem')][1]")
    WebElement option;
    @FindBy(xpath = "//button[contains(text(),'Create Group')]")
    WebElement create;
    @FindBy(xpath = "//a[contains(text(),'Individual Chat')]")
    WebElement individual;
    @FindBy(xpath = "//span[contains(text(),'Select Worker')]")
    WebElement name;
    @FindBy(xpath = "//button[contains(text(),'Start Chat')]")
    WebElement start;
    @FindBy(xpath = "//i[contains(@class,'fa fa-trash')]")
    WebElement delete;
    @FindBy(xpath = "//ul[contains(@id,'select2-individual-worker-results')]")
    WebElement indtxt;
    @FindBy(xpath = "//ul[contains(@id,'select2-individual-worker-results')]//following-sibling::li[1]")
    WebElement indwrkli;
    @FindBy(xpath = "//button[contains(text(),'Yes')]")
    WebElement yes;
    @FindBy(xpath = "(//li[contains(@class,'chat-item border-bottom')]//following-sibling::a)[2]")
    WebElement selectchat;
    @FindBy(xpath = "//a[contains(@title,'Edit')] | //i[contains(@class,'fa-edit')]/ancestor::a[1]")
    WebElement edit;
    @FindBy(xpath = "//button[contains(text(),'Update')] | //button[contains(text(),'Save')]")
    WebElement update;
    @FindBy(xpath = "//a[contains(@class,'home')]")
    WebElement home;

    public MessageListPage() {
        this.driver = Browserfactory.driver;
        PageFactory.initElements(driver, this);
        sel = new SeleniumLib();
    }

    public void clickOnMessage() throws InterruptedException {
        WebElement element = message ;
        Actions actions = new Actions(driver);
        actions.moveToElement(element);
        actions.perform();
        sel.click("Message Page :", message);
        Thread.sleep(2000);
        sel.captureScreen();
        //sel.click("Home",home);
    }
    public void createGroupChat() throws InterruptedException {
        clickOnMessage();
        sel.click("",selecpro);
        Thread.sleep(4000);
        sel.click("",li);
        Thread.sleep(4000);
        sel.click("",newchat);
        Thread.sleep(4000);
        sel.click("",groupname);
        Thread.sleep(4000);
        sel.enter("",groupname,"Test Group");
        Thread.sleep(4000);
        sel.click("",workername);
        Thread.sleep(4000);
        sel.click("",option);
        Thread.sleep(4000);sel.click("",create);
        Thread.sleep(4000);

    }
  public void indivualChat() throws InterruptedException {
      clickOnMessage();
      sel.click("",selecpro);
      Thread.sleep(4000);
      sel.click("",li);
      Thread.sleep(4000);
      sel.click("",newchat);
      Thread.sleep(4000);
      sel.click("",individual);
      Thread.sleep(4000);
      //sel.click("",name);
      //Thread.sleep(4000);
      JavascriptExecutor js = (JavascriptExecutor) driver;
      js.executeScript("arguments[0].scrollIntoView();", individualworkername);
      sel.click("",individualworkername);
Thread.sleep(3000);
      sel.click("",indtxt);
      Thread.sleep(4000);
      sel.click("",start);
      Thread.sleep(4000);
      sel.click("",delete);
      Thread.sleep(4000);
      sel.click("",yes);
      Thread.sleep(4000);
  }

  public void deleteGroupchat() throws InterruptedException {
        createGroupChat();
     sel.click("",delete);
      Thread.sleep(4000);
      sel.click("",yes);
      Thread.sleep(4000);
  }


    public void deleteIndividualchat() throws InterruptedException {
        indivualChat();
        /*sel.click("",delete);
        Thread.sleep(4000);
        sel.click("",yes);
        */

    }

   public void Updatechat() throws InterruptedException {
       clickOnMessage();
       sel.click("",selecpro);
       Thread.sleep(4000);
       sel.click("",li);
       Thread.sleep(4000);
       sel.click("",selectchat);
       Thread.sleep(4000);
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("var o=document.querySelector('.loadingoverlay'); if(o){ o.style.display='none'; }");
       WebElement editBtn = driver.findElement(By.xpath(
               "//a[contains(@title,'Edit')] | //*[contains(@class,'fa-edit')]/ancestor::*[self::a or self::button][1] | //*[contains(@class,'fa-edit')]"));
       js.executeScript("arguments[0].click();", editBtn);
       Thread.sleep(4000);
       java.util.List<WebElement> saveBtns = driver.findElements(By.xpath(
               "//button[contains(text(),'Update')] | //button[contains(text(),'Save')] | //button[contains(text(),'Submit')]"));
       if (!saveBtns.isEmpty()) {
           js.executeScript("arguments[0].click();", saveBtns.get(0));
       }
       Thread.sleep(4000);

   }

}
