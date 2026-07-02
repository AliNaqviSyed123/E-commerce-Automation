package AliWork;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		//Capture all webelements in to list
		
		List<WebElement> vegElements = driver.findElements(By.xpath("//tr/td[1]"));
		
		
		//capture all webelement  text into new list
		
		List<String> originalList = vegElements.stream().map(s->s.getText()).collect(Collectors.toList());
		//System.out.println(originalList);
		
		//capture new original list into sorted list
		
		List<String> SortedList = originalList.stream().sorted().collect(Collectors.toList());
		System.out.println(SortedList);
		
		if(originalList.equals(SortedList))
		{
		    System.out.println("Lists are equal. Sorting is working correctly.");
		}
		else
		{
		    System.out.println("Lists are NOT equal. Sorting is not working correctly.");
		}

		Assert.assertTrue(originalList.equals(SortedList));
		
		
		
		
		// needs to get price of specific vegetable
		
		List<String> price = vegElements.stream().filter(s->s.getText().contains("Beans")).map(s-> getVeggieMethod(s)).collect(Collectors.toList());
		//System.out.println(price);
	
		price.forEach(a->System.out.println(a));
	}

	private static  String getVeggieMethod(WebElement driver) {
		
	String priceValue = driver.findElement(By.xpath("following-sibling::td[1]")).getText();
	return priceValue;
	
		
	}

}
