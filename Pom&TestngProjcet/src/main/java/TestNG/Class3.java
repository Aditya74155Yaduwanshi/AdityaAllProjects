package TestNG;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Class3 {

	@Test
	public void WebloginCarLoan() {
		System.out.println("weblogin Car");
	}
	
	@Test
	public void MobileLoginCarLoan() {
		System.out.println("mobilelogin Car");
	}
	
	@Test
	public void LoginAPICarLoan() {
		System.out.println("login API Car");
	}
	
	@Test @BeforeSuite
	public void BeforSuite() {
		System.out.println("before suite NO.1");
	}
	
}
