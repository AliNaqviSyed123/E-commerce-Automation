package AliWork;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowsActivities {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		driver.navigate().to("https://rahulshettyacademy.com/Automationpractice/");
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
		
		

	}

}
