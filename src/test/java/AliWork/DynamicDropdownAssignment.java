package AliWork;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicDropdownAssignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("autocomplete")).sendKeys("pa");
		
		Thread.sleep(3000);
		
		List<WebElement> list = driver.findElements(By.cssSelector(".ui-menu-item div"));
		
		for(WebElement option:list) {
			if(option.getText().equalsIgnoreCase("Pakistan")){
				
				option.click();
				
			}
			
			
		}
		String selectedCountry =
				driver.findElement(By.id("autocomplete"))
				      .getAttribute("value");

				System.out.println("Selected Country: " + selectedCountry);
	}

}
