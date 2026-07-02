package AliWork;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.WebElementToJsonConverter;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FluentWaitxyz {

	public static void main(String[] args) {
		
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
	
	driver.findElement(By.cssSelector("div[id = 'start'] button")).click();
	
    Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))
    		.pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
    
    WebElement foo = wait.until(new Function<WebDriver, WebElement>() {
        public WebElement apply(WebDriver driver) {
            WebElement element = driver.findElement(By.cssSelector("div[id='finish'] h4"));
            
            // Only return the element if it is actually visible
            if (element.isDisplayed()) {
                return element;
            } else {
                return null; // This tells FluentWait to keep polling
            }
        }
    });

    // Now this will print 'true' because the code won't reach here 
    // until the element is actually visible on the screen.
    System.out.println(driver.findElement(By.cssSelector("div[id='finish'] h4")).isDisplayed());
	}}