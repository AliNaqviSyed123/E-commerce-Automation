package AliWork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ClaenderUI {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();

		
		WebDriver driver = new ChromeDriver();
		
		String Month = "6";
		String Date = "21";
		String yearvalue = "2029";
		
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
		driver.findElement(By.xpath("//button[text()='"+yearvalue+"']")).click();
		driver.findElements(By.cssSelector(".react-calendar__tile")).get(Integer.parseInt(Month)-1).click();
		
		driver.findElement(By.xpath("//abbr[text()='"+Date+"']")).click();
		
		
		
		
		
		
		String month = driver.findElement(
		        By.xpath("//input[@name='month']")
	).getAttribute("value");

		String day = driver.findElement(
		        By.xpath("//input[@name='day']")
		).getAttribute("value");
		
		String year = driver.findElement(
		        By.xpath("//input[@name='year']")
		).getAttribute("value");

		System.out.println(month + "/" + day + "/" + year);
	}

}
