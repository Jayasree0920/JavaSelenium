package webelementsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
    WebDriver driver = new ChromeDriver();
		
		driver.get("https://adactinhotelapp.com/");
		
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.findElement(By.id("login")).click();
		Thread.sleep(3000);
		
		System.out.println(driver.findElement(By.id("username_span")).getText());
		System.out.println(driver.findElement(By.id("username_span")).getAttribute("id"));
		System.out.println(driver.findElement(By.id("username_span")).getCssValue("color"));
		System.out.println(driver.findElement(By.id("username_span")).getCssValue("font-size"));
		
		
		
		driver.quit();
	}

}
