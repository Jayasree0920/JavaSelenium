package webelementsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods5 {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
			
			driver.get("https://adactinhotelapp.com/");
			
			driver.manage().window().maximize();
			
			
			
			
			driver.findElement(By.id("username")).submit();
		

          Thread.sleep(3000);
			
			driver.quit();
	}

}
