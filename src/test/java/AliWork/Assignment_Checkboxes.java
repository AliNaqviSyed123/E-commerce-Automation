package AliWork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment_Checkboxes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriverManager.chromedriver().setup();

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	        boolean status= driver.findElement(By.id("checkBoxOption1")).isSelected();
	        System.out.println("Successfully Uncheck: ");
	        
	        Assert.assertFalse(status);
	        
	        driver.findElement(By.id("checkBoxOption1")).click();
	        
	         status= driver.findElement(By.id("checkBoxOption1")).isSelected();
	        System.out.println("Successfully check: ");
	        
	        Assert.assertTrue(status);
	        
	        int x = driver.findElements(By.cssSelector("input[type='checkbox']")).size();
	        System.out.println("Total count is: " +x);
	        

	}

}
