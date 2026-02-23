package webelementsmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementsMethods3 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		 WebDriver driver = new ChromeDriver();
			
			driver.get("https://adactinhotelapp.com/");
			
			
			driver.manage().window().maximize();
			
			
			
			System.out.println(driver.findElement(By.id("login")).getLocation().getX());
			System.out.println(driver.findElement(By.id("login")).getLocation().getY());
			
			System.out.println(driver.findElement(By.id("login")).getSize().getHeight());
			System.out.println(driver.findElement(By.id("login")).getSize().getWidth());
			
			System.out.println(driver.findElement(By.id("login")).getRect().getX());
			System.out.println(driver.findElement(By.id("login")).getRect().getY());
			
			System.out.println(driver.findElement(By.id("login")).getRect().getHeight());
			System.out.println(driver.findElement(By.id("login")).getRect().getWidth());


			
			driver.quit();
	}

}
