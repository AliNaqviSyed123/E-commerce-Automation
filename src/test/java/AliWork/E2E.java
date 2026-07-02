//package AliWork;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class E2E {
//
//	public static void main(String[] args) throws InterruptedException {
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		
//		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
//		driver.findElement(By.xpath("//a[@value='BHO']")).click();
//		System.out.println(driver.findElement(By.xpath("//a[@value='BHO']")).getText());
//		Thread.sleep(2000);
//		
//		//driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();//using indexing
//		driver.findElement(By.xpath("//div[@id=\"glsctl00_mainContent_ddl_destinationStation1_CTNR\"]//a[@value=\"MAA\"]")).click();
//		
//		//using parent child relationship
//		//System.out.println(driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).getText());
//		
//		driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
//		boolean status= driver.findElement(By.id("Div1")).getDomAttribute("Style").contains("0.5");
//		if(status) {
//				System.out.println("yes it is enabled" );
//				Assert.assertTrue(status);
//
//			}
//			else {
//				Assert.assertFalse(status);
//			}
//		
//		
//		WebElement paxInfo = wait.until(ExpectedConditions.elementToBeClickable(By.id("divpaxinfo")));
//        paxInfo.click();
//		int i =1;
//		
//	while(i<5) {
//		driver.findElement(By.id("hrefIncAdt")).click();//4 times click
//			i++;
//	}
//	driver.findElement(By.id("btnclosepaxoption")).click();
//	System.out.println(driver.findElement(By.cssSelector(".paxinfo")).getText());
//
//	WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
//	
//	Select dropdown = new Select(staticdropdown);
//	dropdown.selectByIndex(3);
//	System.out.println(dropdown.getFirstSelectedOption().getText());
//	
//	driver.findElement(By.xpath("//input[@id='ctl00_mainContent_btn_FindFlights']")).click();
//
//	}
//
//}
package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class E2E {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().minimize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Origin
        driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@value='BHO']"))).click();
        System.out.println(driver.findElement(By.xpath("//a[@value='BHO']")).getText());

        // Destination
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR']//a[@value='MAA']")
        )).click();

        System.out.println(driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).getText());

        // Date state check
        driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
        String styleValue = driver.findElement(By.id("Div1")).getAttribute("style");
        boolean status = styleValue.contains("0.5");

        System.out.println("Div1 style: " + styleValue);
        System.out.println("Status: " + status);

        if (status) {
            System.out.println("yes it is disabled");
            Assert.assertTrue(status);
        } else {
            Assert.assertFalse(status);


        }
        
        WebElement Click= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='22']")));
        Click.click();
        
        
        // Passenger dropdown
        WebElement paxInfo = wait.until(ExpectedConditions.elementToBeClickable(By.id("divpaxinfo")));
        paxInfo.click();

        int i = 1;
        while (i < 5) {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("hrefIncAdt"))).click();
            i++;
        }

        driver.findElement(By.id("btnclosepaxoption")).click();
        System.out.println(driver.findElement(By.cssSelector(".paxinfo")).getText());

        // Currency dropdown
        WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
        Select dropdown = new Select(staticdropdown);
        dropdown.selectByIndex(3);
        System.out.println(dropdown.getFirstSelectedOption().getText());

        // Search
        driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();

        //driver.quit();
    }
}