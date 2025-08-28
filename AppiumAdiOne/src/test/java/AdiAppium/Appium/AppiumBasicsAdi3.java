package AdiAppium.Appium;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumBasicsAdi3 { 

	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException
	{
		//AndroidDriver , IOSDriver
		//Appium code - > Appium Server -> Mobile 		
	
		//code to start Appium server  by automation (not manually from cmd everytime )
		AppiumDriverLocalService service= new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Wenodo\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
		.withIPAddress("127.0.0.1").usingPort(4723).build();		
		service.start();	
		

		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("RSAdi Medium Phone API TiramisuPrivacySandbox");
		options.setApp("C:\\Users\\Wenodo\\eclipse-AdiWenodoWorkspace\\AppiumAdiOne\\src\\test\\java\\resources\\ApiDemos-debug.apk");
	
	 AndroidDriver driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);

		//**************************************************************************************	 
	
driver.findElement(AppiumBy.accessibilityId("Preference")).click();
	
	 //**************************************************************************************

	 
	 
	 		driver.quit();			
			service.stop();		
	}
}
	

