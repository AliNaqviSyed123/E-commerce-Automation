package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assginment_trickey {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement x = driver.findElement(By.id("checkBoxOption2"));
		x.click();
		
		String text = driver.findElement(By.cssSelector("label[for='benz']")).getText();
		System.out.println(text);
		
		//WebElement grabtext = driver.findElement(By.cssSelector("label[for='benz']"));
		
		WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
		Select select = new Select(dropdown);
		
		select.selectByVisibleText(text);
		//grabtext.click();
		
		driver.findElement(By.xpath("//input[@id='name']")).sendKeys(text);
		
		driver.findElement(By.xpath("//input[@id='alertbtn']")).click();
		
		String opt = driver.switchTo().alert().getText();
		
		if(opt.contains(text)) {
			System.out.println("text is available");
		}
		else {
			System.out.println("not available");
		}
		
		
		
		
		
		

	}

}
