package pagepkge;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	
	
	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//h2[@class='sub-header']")
	WebElement MyPropertyText;
	
    WebDriverWait wait;
	
	
	public HomePage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		wait=new WebDriverWait(driver,Duration.ofSeconds(6));
		
	}
	
	
	public String titleVerification() {
		return driver.getTitle();
		
		
	}
	
	public boolean myPropertyDisplayed() {
	wait.until(ExpectedConditions.visibilityOf(MyPropertyText));
	return  MyPropertyText.isDisplayed();
	        
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
