package dropdowntesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AllOptionsInDropdown {

	public static void main(String[] args) throws InterruptedException {



		WebDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/contact-sales");
		driver.manage().window().maximize();
		
		
		WebElement countryDropDown = driver.findElement(By.id("Form_getForm_Country"));
		 Select s1 =   new Select(countryDropDown);
		 System.out.println(s1.getFirstSelectedOption().getText());
		 
		 
		 WebElement companyNameDrop = driver.findElement(By.id("Form_getForm_NoOfEmployees"));
		 Select s2 =   new Select(companyNameDrop);
		 System.out.println(s2.getFirstSelectedOption().getText());
		 
		 Thread.sleep(2000);
		 
		 
		 
		 
		driver.quit();
		 
	}

}
