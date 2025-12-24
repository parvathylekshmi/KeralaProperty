package testpkge;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkge.BaseClass;

public class HomePageTest extends BaseClass{
	
	
	
    @Test
    
    public void titleVerificationTest() {
    	test=extent.createTest("TitleVerifiationTest");
    	String actualTitle=ob1.titleVerification();
    	System.out.println(driver.getTitle());
    	Assert.assertEquals(actualTitle, "Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property","Title Mismatch");
    	
    	
    }
    
    @Test
    
    public void myPropertyDisplayedTest() {
    	    	
    	boolean  MyPropertyText=ob1.myPropertyDisplayed();
    	Assert.assertTrue(MyPropertyText,"Not Displayed");
    	
    	
    }
	
	
	
	
	
	
	
	
	

}
