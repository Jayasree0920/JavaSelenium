package dropdowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownTesting1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
      WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		//conentional way using sendkeys method
		driver.findElement(By.id("searchDropdownBox")).sendKeys("books");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("harry potter");
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
		
		System.out.println(driver.getTitle());
		
		driver.quit();
		 
	}

}
