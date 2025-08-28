package TestNG;

import org.junit.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class2 {
	
	@Test 
	public void Demo1() {
		System.out.println("bye");
	}
	@Test
	public void Demo2() {
		System.out.println("good");
	}
	
	@Test 
	@BeforeTest
	public void prerequisite() {
		System.out.println("first execute");  //or write cose to clear data.
	}
	
	@Test @BeforeMethod
	public void BeforMethod() {
		System.out.println("before method in class2");
	}
	@Test @BeforeClass
	public void BeforClass() {
		System.out.println("before class in class2");
	}
	
}
