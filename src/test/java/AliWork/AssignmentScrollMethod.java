package AliWork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class AssignmentScrollMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,600)");
		
		List<WebElement> list = driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		
		int sum = 0;
		for(int i = 0; i<list.size(); i++) {
			
			//System.out.println(Integer.parseInt(list.get(i).getText()));
			sum = sum + Integer.parseInt(list.get(i).getText());
		}
		
		System.out.println(sum);
		
		
		
		
	}

}
