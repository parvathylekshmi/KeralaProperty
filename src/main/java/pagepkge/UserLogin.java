package pagepkge;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserLogin {
	
	
	WebDriver driver;
	
	
	
	@FindBy(xpath="//input[@id=\"ulogin\"]")
	WebElement UserName;
		
	@FindBy(xpath="//input[@id=\"upass\"]")
	WebElement Password;
	
	@FindBy(xpath="//input[@id=\"sub_logbtn\"]")
	WebElement Login;
	
	
    public UserLogin(WebDriver driver) { //Constructor
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
    
    
    public void setValues(String username,String passwrd) {
		
		UserName.sendKeys(username);
		Password.sendKeys(passwrd);
			
				
	}
    
    
    public void userClick() {
    	
    	Login.click();
	
	
    }
	
	
	
	
	
	
	
	
	
	
	

}
