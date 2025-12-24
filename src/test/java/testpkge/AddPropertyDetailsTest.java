package testpkge;

import org.testng.annotations.Test;

import basepkge.BaseClass;

public class AddPropertyDetailsTest extends BaseClass {
	
	
	@Test
	
	
	public void clickAddPropertyTest() {
		
		ob2.clickAddProperty();
		
		
	}
	
	
	@Test
	
	public void dropDownUtilities() {
		
		ob2.selectPropertyFor("Rental");
		ob2.selectListingPlan("Featured Listing");
		ob2.selectCategory("Shops & Offices");
		ob2.selectDistrict("Pathanamthitta");
		ob2.selectLocation("Adoor");
	}
	
	@Test
	
	public void propertyLabel() {
		
		ob2.textField("xyz", "2000000","2","1");
		
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
