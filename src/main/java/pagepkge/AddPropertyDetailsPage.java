package pagepkge;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddPropertyDetailsPage {
	
	
	    WebDriver driver;
	
	
	
	
	@FindBy(xpath="//ul[@class='navMyaccount']//li[3]//a")
	WebElement  AddPropertyButton;
	
	@FindBy(xpath="//select[@id='proptype']")
	WebElement PropertyForDropDown;
	
	@FindBy(xpath="//select[@id='listtype']")
	WebElement ListingPlanDropDown;
	
	@FindBy(xpath="//input[@id='proplabel']")
	WebElement PropertyLabelText;
	
	@FindBy(xpath="//select[@id='propcategory']")
	WebElement CategoryDropDown;
	
	@FindBy(xpath="//input[@id='propcost']")
	WebElement ExpectedPriceText;
	
	@FindBy(xpath="//input[@id='propcost']")
	WebElement BedText;
	
	@FindBy(xpath="//input[@id='propbaths']")
	WebElement BathText;
	
	@FindBy(xpath="//select[@id='district']")
	WebElement District;
	
	@FindBy(xpath="//select[@id='proplocation']")
	WebElement Location;
	
	
     public AddPropertyDetailsPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	public void clickAddProperty() {
		
		AddPropertyButton.click();
		
	}
	
	
	public void selectPropertyFor(String text) {
		
		Select select=new Select(PropertyForDropDown);
		select.selectByVisibleText(text);

		
	}
	
	
	public void selectListingPlan(String text) {
		
		Select select= new Select(ListingPlanDropDown);
		select.selectByVisibleText(text);
	}
	
	public void textField(String PropertyLabel,String ExpectedPrice,String NoofBed,String Bath) {
		
		PropertyLabelText.sendKeys(PropertyLabel);
		ExpectedPriceText.sendKeys(ExpectedPrice);
		BedText.sendKeys(NoofBed);
		BathText.sendKeys(Bath);
	}
	
	public void selectCategory(String text) {
		
		Select select= new Select(CategoryDropDown);
		select.selectByVisibleText(text);
	}
	
	
	public void selectDistrict(String text) {
		
		Select select= new Select(District);
		select.selectByVisibleText(text);
	}
	
   public void selectLocation(String text) {
		
		Select select= new Select(Location);
		select.selectByVisibleText(text);
	}
	
	
	
	
	
	
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


