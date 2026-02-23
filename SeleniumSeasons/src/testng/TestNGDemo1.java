package testng;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGDemo1 {
	
	
	
	@BeforeMethod
	public void setUp() {
		System.out.println("browser started");
	}
	
	@AfterMethod
	public void close() {
		System.out.println("closed");
	}
	
	
	@Test
	public void helloWorld()
	{
		System.out.println("Hello world");
		System.out.println("Hel");
		Assert.assertTrue(true);
		System.out.println("Hello");
		
		
	}
	
	@Test
	public void helloW()
	{
		System.out.println("Hello world");
		System.out.println("Hel");
		Assert.assertTrue(true);
		System.out.println("Hello");
		
		
	}

}
