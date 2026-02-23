package webelementsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods4 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.kvb.bank.in/");
			
			driver.manage().window().maximize();
			
			System.out.println(driver.findElement(By.xpath("//*[@id=\"body\"]/div[2]/div[2]/nav/div/div[3]/ul/li[1]")).isDisplayed());
			
			
			driver.findElement(By.id("username")).submit();
		


			
			driver.quit();
	}

}
