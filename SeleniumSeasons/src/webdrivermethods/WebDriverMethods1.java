package webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	WebDriver driver	= new ChromeDriver();
	
	driver.get("https://adactinhotelapp.com/");
	
	//driver.close();
	
	driver.quit();
	}

}
