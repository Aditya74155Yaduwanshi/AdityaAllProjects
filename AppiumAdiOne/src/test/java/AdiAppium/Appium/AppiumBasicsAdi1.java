package AdiAppium.Appium;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumBasicsAdi1 { 

	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException
	{
		//AndroidDriver , IOSDriver
		//Appium code - > Appium Server -> Mobile 		
	
		UiAutomator2Options options=new UiAutomator2Options();
		options.setDeviceName("RSAdi Medium Phone API TiramisuPrivacySandbox");
		options.setApp("C:\\Users\\Wenodo\\eclipse-AdiWenodoWorkspace\\AppiumAdiOne\\src\\test\\java\\resources\\ApiDemos-debug.apk");
	
	 AndroidDriver driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);
			driver.quit();
	}
	
	
}
