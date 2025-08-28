package PageObjectModel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {
	public static void main(String[] args) throws InterruptedException {	
	String productName ="ZARACOAT 3";
	/*System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\Wenodo\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		*/
	WebDriver driver =new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.manage().window().maximize();
	
	
//	driver.get("www. ");
//	driver.findElement(By.id("user email")).sendKeys("aditya.yaduwanshi1104@gmail.com");
//	driver.findElement(By.id("user Password")).sendKeys("7415533061");
//	driver.findElement(By.id("login")).click();
	FirstPage landingpage=new FirstPage(driver);
	landingpage.goTo();
	//landingpage.loginApplication("aditya.yaduwanshi1104@gmail.com", "7415533061"); update after 36line
	SecondPage productCatalogue=landingpage.loginApplication("aditya.yaduwanshi1104@gmail.com", "7415533061");
	     //only if u sure that leads you to ProductCatalogue page(i.e. new page open). same for other also
	
//	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
//	List<WebElement> products =driver.findElements(By.cssSelector(".mb-3"));
	//ProductCatalogue productCatalogue=new ProductCatalogue(driver);
	List<WebElement> products= productCatalogue.getProductlist();
	
//	WebElement prod=products.stream().filter(product-> 
//	product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
//	prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();

//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
//	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector("ng-animating"))));
	productCatalogue.addProductTocart(productName);
	
//	driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	//productCatalogue.goToCartPage();   updated after 55 line
	SecondCartPage cartPage = productCatalogue.goToCartPage();
	
//	List<WebElement> cartProducts=driver.findElements(By.cssSelector(".cartSection h3"));
//	boolean match=cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
//	Assert.assertTrue(match);
//	driver.findElement(By.cssSelector(".totalRow button")).click();
	//CartPage cartPage = new CartPage(driver);
	Boolean match =cartPage.VerifyproductDisplay(productName);
	Assert.assertTrue(match);  //VERY IMP validation don't go in PageObjectModel,its inside in testcase only(i.e here).
	ThirdPage checkoutPage = cartPage.goToCheckout();   // now Direct do it.
	
//	Actions a =new Actions(driver);
//	a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();	
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
//	driver.findElement(By.xpath("(//button[contains(@class,'ta-item']))[2]")).click();
//	driver.findElement(By.cssSelector(".action_submit")).click();
	checkoutPage.selectCountry("india");
	FourtfPage confirmationPage = checkoutPage.submitOrder();
	
//	String confirmMessage= driver.findElement(By.cssSelector(".hero-primary")).getText();
	String confirmMessage = confirmationPage.getConfirmationMessage();
	Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER"));  //always inside your test.
	driver.close();

	
	} 
}
