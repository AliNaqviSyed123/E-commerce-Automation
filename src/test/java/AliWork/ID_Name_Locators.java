package AliWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ID_Name_Locators {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.firefoxdriver().setup();
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.id("inputUsername")).sendKeys("rahul");
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
	driver.findElement(By.linkText("Forgot your password?")).click();
	
	driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Ali");
	driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("ali@email.com");
	Thread.sleep(1000);
	driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
	Thread.sleep(1000);
	
	driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("ali@gmail.com");
	driver.findElement(By.xpath("//form/input[3]")).sendKeys("232323234");
	driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
	System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
	driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
	
	driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
	Thread.sleep(1000);
	driver.findElement(By.id("chkboxTwo")).click();
	
	driver.findElement(By.xpath("//button[.='Sign In']")).click();

	
	
		

	}

}
