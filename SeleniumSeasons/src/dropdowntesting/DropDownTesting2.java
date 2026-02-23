package dropdowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTesting2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
      WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		//using select class 
		
	//	new Select(driver.findElement(By.id("searchDropdownBox"))).selectByIndex(11);
	//	Thread.sleep(3000);
		
		
//		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByValue("search-alias=stripbooks");
//		
//		Thread.sleep(3000);
		
		new Select(driver.findElement(By.id("searchDropdownBox"))).selectByVisibleText("Books");
		Thread.sleep(3000);
		driver.quit();
		 
	}

}
