package testpkge;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepkge.BaseClass;

public class UserLoginTest extends BaseClass {
	
	@Test
	
	
	public void userLoginTest() {
		
		test=extent.createTest("UserLoginTest");
		ob.setValues("parvathy2@gmail.com", "abc");
 		ob.userClick();
		
		
		
		
	}
	
	
	
	
	
	

}
