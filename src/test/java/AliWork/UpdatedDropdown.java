package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UpdatedDropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BHO']")).click();
		System.out.println(driver.findElement(By.xpath("//a[@value='BHO']")).getText());
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();//using indexing
		driver.findElement(By.xpath("//div[@id=\"glsctl00_mainContent_ddl_destinationStation1_CTNR\"]//a[@value=\"MAA\"]")).click();
		//using parent child relationship
		
		
		System.out.println(driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).getText());
		
		//System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).isEnabled());
		
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("Style"));
		
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("Style"));
		
		//if(driver.findElement(By.id("Div1")).getDomAttribute("Style").contains("1")) {
			//System.out.println("Enabled");
		boolean status= driver.findElement(By.id("Div1")).getDomAttribute("Style").contains("0.5");
		if(status) {
				System.out.println("yes it is enabled" );
				Assert.assertTrue(status);
			}
			else {
				Assert.assertFalse(status);
			}
//			System.out.println("yes it is enabled" );
//			Assert.assertTrue(status);
				
			Assert.assertNotEquals(args, driver);
		
//		else {
//			System.out.println("Disabled");
//		}
		
		
		//System.out.println(driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).isEnabled());
		

		
		
//		driver.findElement(By.cssSelector(".paxinfo")).click();
//		Thread.sleep(1000);
//		int i =1;
//		
//	while(i<5) {
//		driver.findElement(By.id("hrefIncAdt")).click();//4 times click
//			i++;
//	}
//	driver.findElement(By.id("btnclosepaxoption")).click();
//	System.out.println(driver.findElement(By.cssSelector(".paxinfo")).getText());
//
//		
//		for(int i =1; i <5; i++) {
//			driver.findElement(By.id("hrefIncAdt")).click();//4 times click
//		}
//	driver.findElement(By.id("btnclosepaxoption")).click();
//		
//	}

}
}