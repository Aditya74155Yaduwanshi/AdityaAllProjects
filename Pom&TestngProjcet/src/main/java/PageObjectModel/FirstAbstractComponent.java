package PageObjectModel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FirstAbstractComponent {
	
	WebDriver driver;	
	public FirstAbstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this); //for 37,38 line to use.
		
	}

	public void waitForElementToAppear(By findBy) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	
	public void waitForElementToDisappear(WebElement ele) throws InterruptedException {
		
		Thread.sleep(1000);
//		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
//		wait.until(ExpectedConditions.invisibilityOf(ele));
		
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	public SecondCartPage goToCartPage() {     // i know why its not void.
		cartHeader.click();
		
		SecondCartPage cartPage = new SecondCartPage(driver);
		return cartPage;
			
	}

	
	
	
}
