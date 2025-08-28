package Feeds;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Interview {
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup(); 
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\Aditya Yaduwanshi\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new ChromeDriver();
	    driver.get("https://www.google.com");
	    
	}

}
