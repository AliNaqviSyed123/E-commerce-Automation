package AliWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Password_Parsing {

	public static void main(String[] args) throws InterruptedException {
		String name = "Ali";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String password = getPassword(driver);
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		//getPassword(driver);
		driver.findElement(By.cssSelector("input[id='inputUsername']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@name='inputPassword']")).sendKeys(password);
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector("button[class='submit signInBtn']")).click();
		
		//System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		
//		driver.findElement(By.linkText("Forgot your password?")).click();
//		
//		driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();

	}
public static String getPassword(WebDriver driver) throws InterruptedException {
	
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	
	driver.findElement(By.linkText("Forgot your password?")).click();
	Thread.sleep(1000);
	driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
	
	String PasswordString = driver.findElement(By.cssSelector(".infoMsg")).getText();
	 
	//Please use temporary password 'rahulshettyacademy' to Login.
	
	String[] Pass = PasswordString.split("'");
	//0th index = Please use temporary password 
	//1th index = rahulshettyacademy' to Login.
	String password = Pass[1].split("'")[0];
	return password;
	
	
}
}
