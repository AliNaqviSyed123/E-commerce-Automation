package AliWork;

import java.awt.Window;
import java.util.List;

import javax.management.Query;
import javax.swing.text.Document;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class ScrollMethod {

	public static void main(String[] args) {
WebDriverManager.chromedriver().setup();

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		List<WebElement> list = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		
		int sum=0;
		for(int i =0; i <list.size(); i ++) {
			
			System.out.println(Integer.parseInt(list.get(i).getText()));
			
			sum = sum + Integer.parseInt(list.get(i).getText());
			
		}
		
		System.out.println(sum);
		//int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		
		//Assert.assertEquals(sum, total);
		
	}

}
