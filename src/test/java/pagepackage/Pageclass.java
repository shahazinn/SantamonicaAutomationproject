package pagepackage;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Pageclass {
	WebDriver driver;
	
@FindBy(xpath="//*[@id=\"launchevent\"]/div/div/div[1]/button/span")
WebElement close;
@FindBy(xpath="//*[@id=\"menu-item-1128\"]/a")
WebElement findcourse;
@FindBy(xpath="//*[@id=\"menu-item-567\"]/a")
WebElement studyabroad;
@FindBy(xpath="//*[@id=\"menu-item-1004\"]/a")
WebElement germany;
@FindBy(xpath="/html/body/div[1]/div[3]/div[7]/div/div/a")
WebElement enquire;
@FindBy(xpath="//*[@id=\"menu-item-122\"]/a")
WebElement contact;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[2]/div[1]/span/input")
WebElement namefield;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[2]/div[2]/span/input")
WebElement emailfield;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[3]/div[1]/span/input")
WebElement phonefield;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[3]/div[2]/span/input")
WebElement subjectfield;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[4]/p/span/textarea")
WebElement messagefield;
@FindBy(xpath="//*[@id=\"wpcf7-f1147-o1\"]/form/div[5]/input")
WebElement submitbutton;
	
	
	public Pageclass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void closePopup() {
		close.click();
		
	}
public void titleVerification() {
	System.out.println(driver.getTitle());
//	String acttitle=driver.getTitle();
//	String exptitle="Santamonica Study Abroad Pvt. Ltd. | Education Consultants";
//	if(acttitle.equals(exptitle)) {
//		System.out.println("Title is:  "+acttitle);
//	}
//	else {
//		System.out.println("Title is not"+acttitle);
//	}
}
public void findmycourse() throws IOException {
	findcourse.click();
	File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(c, new File("Screenshot/image.png"));
	String pagesrc=driver.getPageSource();
	String src="Search Program";
	if(pagesrc.contains(src)) {
		System.out.println("The text is present");
	}
	else {
		System.out.println("The text is not present");
	}
	ArrayList<String> windowdeatils=new ArrayList<>(driver.getWindowHandles());
	driver.switchTo().window(windowdeatils.get(0));
}
public void mouseHover() {
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	Actions act=new Actions(driver);
	act.moveToElement(studyabroad).perform();
	wait.until(ExpectedConditions.visibilityOf(germany));
	germany.click();
}
public void enquirenow() {
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("Window,scrollBy(0,5000)");
	if(enquire.isDisplayed()) {
		System.out.println("enquire now button is present");
	}
	else {
		System.out.println("enquire now button is not present");
	}
}
public void contactus() {
	contact.click();
}
public void fillform(String name,String email,String phone,String subject,String message) {
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("Window,scrollBy(0,500)");
	namefield.sendKeys(name);
	emailfield.sendKeys(email);
	phonefield.sendKeys(phone);
	subjectfield.sendKeys(subject);
	messagefield.sendKeys(message);
	submitbutton.click();
}
}
