package linkstesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinksTesting {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://bonigarcia.dev/selenium-webdriver-java/");
		driver.manage().window().maximize(); 
		
		List<WebElement>  allLinks =driver.findElements(By.tagName("a"));
		
		System.out.println(allLinks.size());
		
		Thread.sleep(3000);
		for(int i=0; i<allLinks.size(); i++) {
			
			System.out.println(allLinks.get(i).getText());
			
			
		}
		
		Thread.sleep(3000);
		
		driver.quit();
		}

}
