package PageObjectModel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecondCartPage extends FirstAbstractComponent{
	
	WebDriver driver;
	public SecondCartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".cartSection h3")
	private List<WebElement> cartProducts;	
	@FindBy(css=".totalRow button")
	WebElement checkoutEle;

	public Boolean VerifyproductDisplay(String productName) {
		boolean match =cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return match;
	}
	public ThirdPage goToCheckout() {
		checkoutEle.click();
		
		ThirdPage checkoutPage= new ThirdPage(driver);
		return checkoutPage;
	}
	
	
	
}
