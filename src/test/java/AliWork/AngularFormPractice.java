package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AngularFormPractice {

	public static void main(String[] args) {
			WebDriverManager.chromedriver().setup();
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/angularpractice/");
	driver.findElement(By.name("name")).sendKeys("Ali");
	driver.findElement(By.name("email")).sendKeys("Ali@gmail.com");
	driver.findElement(By.id("exampleInputPassword1")).sendKeys("Ali@1234");
	driver.findElement(By.id("exampleCheck1")).click();
	
	WebElement selectdropdown = driver.findElement(By.id("exampleFormControlSelect1"));
	Select dd = new Select(selectdropdown);
	dd.selectByVisibleText("Female");
	System.out.println(dd.getFirstSelectedOption().getText());
	driver.findElement(By.id("inlineRadio1")).click();
	String student= driver.findElement(By.id("inlineRadio1")).getText();
	System.out.println("Employment status is student" +student);
	
	driver.findElement(By.xpath("//input[@name='bday']")).sendKeys("01/11/1997");
	driver.findElement(By.cssSelector(".btn.btn-success")).click();
	
	String message = driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText();
	System.out.println(message.replace("×", "").trim());
	}
}