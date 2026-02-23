package linkstesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLink {

	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        
        System.out.println(driver.getCurrentUrl());
       System.out.println(driver.getTitle());
       Thread.sleep(3000);
       WebElement block =   driver.findElement(By.xpath("//div[contains(text(),'Make Money with Us')]/parent::div"));
      // block.click();
       List<WebElement> allLinksofBlock = block.findElements(By.tagName("a"));
       
       
      System.out.println(allLinksofBlock.size());
      
      for(int i=0;i<allLinksofBlock.size();i++) {
    	  
    	  WebElement link=allLinksofBlock.get(i);
    	  System.out.println(link.getText());
    	  link.click();
    	  Thread.sleep(1000);
    	  driver.navigate().back();
    	  block = driver.findElement(By.xpath("//div[contains(text(),'Make Money with Us')]/parent::div"));
    	  allLinksofBlock =  block.findElements(By.tagName("a"));
    	  
      }
   
      
      
      driver.quit();
	}

}
