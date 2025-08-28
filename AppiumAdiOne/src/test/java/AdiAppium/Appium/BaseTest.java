package AdiAppium.Appium;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {
	
	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	
	@BeforeClass
	public void configureAppium() throws MalformedURLException, URISyntaxException {
		//AndroidDriver , IOSDriver
		//Appium code - > Appium Server -> Mobile 		
	
		//code to start Appium server  by automation (not manually from cmd everytime )
		service= new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Wenodo\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
		.withIPAddress("127.0.0.1").usingPort(4723).build();		
		service.start();	
		

		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("RSAdi Medium Phone API TiramisuPrivacySandbox");
		options.setApp("C:\\Users\\Wenodo\\eclipse-AdiWenodoWorkspace\\AppiumAdiOne\\src\\test\\java\\resources\\ApiDemos-debug.apk");
	
		driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

	@AfterClass
	public void tearDown() {
		
 		driver.quit();			
		service.stop();	
	}
}
