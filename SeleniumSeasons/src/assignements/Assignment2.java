package assignements;

import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("enter your dept");
		Scanner obj =new Scanner(System.in);
		String s = obj.next();
		

     WebDriver driver = null;
	switch(s) {
			
		case "chrome": 
			  new ChromeDriver();
			  break;
			  
		case "firefox":
			new FirefoxDriver();
			
			driver.quit();
		

	}}
	

}
