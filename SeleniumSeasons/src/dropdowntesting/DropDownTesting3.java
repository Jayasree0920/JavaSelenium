package dropdowntesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownTesting3 {

	public static void main(String[] args) throws InterruptedException {



		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		driver.manage().window().maximize();
		
		
		//by using findElements method 
//		WebElement countryDropDown = driver.findElement(By.id("Form_getForm_Country"));
//		List<WebElement> links =countryDropDown.findElements(By.tagName("option"));
//		
//		System.out.println((links.size() - 1));
//
//		for (int i = 1; i < links.size(); i++) {
//			WebElement linkText = links.get(i);
//			System.out.println(linkText.getText());
//		}
//		Thread.sleep(2000);
		
		
		//by using select method --options
		WebElement countryDropDown = driver.findElement(By.id("Form_getForm_Country"));
		
		//select class object
		
		Select s1 =new Select(countryDropDown);
		List<WebElement> links = s1.getOptions();
		
		System.out.println((links.size() - 1));
		
			for (int i = 1; i < links.size(); i++) {
				WebElement linkText = links.get(i);
				System.out.println(linkText.getText());
				}
		

		driver.quit();
		 
	}

}
