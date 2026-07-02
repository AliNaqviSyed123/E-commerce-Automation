package AliWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class IdNameLocators2 {

	public static void main(String[] args) throws InterruptedException {
		
		String name = "Ali";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.cssSelector("input[id='inputUsername']")).sendKeys(name);
		driver.findElement(By.xpath("//input[@name='inputPassword']")).sendKeys("Hello");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.cssSelector("button[class='submit signInBtn']")).click();
		
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Ali");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("ali@email.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("ABC@email.com");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("121212121");
		driver.findElement(By.cssSelector("button[class='reset-pwd-btn']")).click();
		System.out.println(driver.findElement(By.cssSelector(".infoMsg")).getText());
		
		driver.findElement(By.xpath("//button[contains(@class,'go-to')]")).click();
Thread.sleep(1000);

driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
Thread.sleep(1000);
driver.findElement(By.id("chkboxTwo")).click();

driver.findElement(By.xpath("//button[.='Sign In']")).click();
Thread.sleep(1000);
Assert.assertEquals(driver.findElement(By.xpath("//p")).getText(), "You are successfully logged in.");

Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello "+name+",");

Thread.sleep(1000);

driver.findElement(By.xpath("//button[contains(@class,'log')]")).click();
driver.close();




	}

}
