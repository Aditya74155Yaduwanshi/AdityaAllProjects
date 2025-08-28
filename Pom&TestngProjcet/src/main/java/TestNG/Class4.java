package TestNG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class Class4 {
	@Test
	public void WebLoginHomeLoan() {
		System.out.println("weblogin Home");
	}

	@Test
	public void MobileLoginHomeLoan() {
		System.out.println("mobilelogin Home");
	}
	
	@Test
	public void APIHomeLoan() {
		System.out.println("loginAPI Home");
	}
	
	@Test @AfterMethod
	public void AfteMethod() {
		System.out.println("AfterMethod in class4");
	}
	
}
