package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ThirdPage extends FirstAbstractComponent {

	WebDriver driver;
	public ThirdPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css = "[placeholder='Select Country']")
	WebElement country;
	@FindBy(xpath = "(//button[contains(@class,'ta-item']))[2]")
	WebElement selectCountry;
	@FindBy(css = ".action_submit")
	WebElement submit;
	
	By results=By.cssSelector(".ta-results");
	
	public void selectCountry(String countryName) {
		Actions a =new Actions(driver);
		a.sendKeys(country , countryName).build().perform();
		waitForElementToAppear(results);
		selectCountry.click();

	}
	public FourtfPage submitOrder() {
		//driver.findElement(By.cssSelector(".action_submit")).click();
		submit.click(); 
		   // and we know this click will leads us to confirmation page.
			//(& we are 100% sure about this) therefore.
		
		FourtfPage confirmationPage= new FourtfPage(driver);
		return confirmationPage;
		
	}
	
}
