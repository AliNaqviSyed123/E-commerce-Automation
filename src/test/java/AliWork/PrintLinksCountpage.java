package AliWork;

import java.security.Key;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PrintLinksCountpage {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		 System.out.println(driver.findElements(By.tagName("a")).size());
		
		 
		 WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		 System.out.println(footerdriver.findElements(By.tagName("a")).size());
		 
		 WebElement Coloumn = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		 System.out.println(Coloumn.findElements(By.tagName("a")).size());
		 

		 // Scroll to footer
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("arguments[0].scrollIntoView(true);", footerdriver, Coloumn);

		 		
		 for(int i =1; i<Coloumn.findElements(By.tagName("a")).size(); i++) {
			 
			 String ClickOnLinks = Keys.chord(Keys.CONTROL, Keys.ENTER);
			 Coloumn.findElements(By.tagName("a")).get(i).sendKeys(ClickOnLinks);
			 Thread.sleep(5000);
		 }
		 
		 Set<String> windowsexchnage = driver.getWindowHandles();
		 Iterator<String> it= windowsexchnage.iterator();
		 
		 while(it.hasNext()) {
			 
			 driver.switchTo().window(it.next());
			 System.out.println(driver.getTitle());
		 }
		 
		 
		
	}

}
