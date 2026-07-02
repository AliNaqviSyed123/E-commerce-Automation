package AliWork;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class actionclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Thread.sleep(3000);
		Actions s = new Actions(driver);
		//WebElement move = driver.findElement(By.id("nav-search-keywords"));
		s.moveToElement(driver.findElement(By.cssSelector(".nav-input.nav-progressive-attribute"))).click().keyDown(Keys.SHIFT).sendKeys("Ali").doubleClick()
		.build().perform();
		
	}

}
