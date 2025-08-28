package PageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SecondPage extends FirstAbstractComponent {
		
		WebDriver driver;
		public SecondPage(WebDriver driver) {
			//initialize
			super(driver);
			this.driver=driver;
			PageFactory.initElements(driver, this);	
		}
		
		@FindBy(css=".mb-3")
		List<WebElement> products;
		
		@FindBy(css="ng-animating")
		WebElement spinner;
		
		By productsBy=By.cssSelector(".mb-3");
		By addToCart =By.cssSelector("");
		By toastMessage=By.cssSelector("#toast-container");
		
		public List<WebElement> getProductlist(){      //5,6,7 line
			waitForElementToAppear(productsBy);
			return products;
		}
		
		// 8,9,10 line
		public WebElement getProductByName(String productName) {
			WebElement prod=getProductlist().stream().filter(product->
			product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
			return prod;
		}   
		public void addProductTocart(String productName) throws InterruptedException {
			WebElement prod=getProductByName(productName);
			prod.findElement(addToCart).click();
			waitForElementToAppear(toastMessage);    //11 line also
			waitForElementToDisappear(spinner);		 //12 line also
		}

}
