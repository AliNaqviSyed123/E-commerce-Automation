package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;//
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frames_dragdrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	
	driver.get("http://jqueryui.com/droppable");
	
	
	//number count the iframes
	   int iframeCount = driver.findElements(By.tagName("iframe")).size(); 

       System.out.println("Total iframes: " + iframeCount);

	
	//driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
       driver.switchTo().frame(0);
	
	Actions x = new Actions(driver);
	WebElement source = driver.findElement(By.id("draggable"));
	
	WebElement target = driver.findElement(By.id("droppable"));
	x.dragAndDrop(source, target).build().perform();
	
	
	//driver.findElement(By.id("draggable")).click();
	
	}

}
