package AliWork;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment_Windowhandles {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/");

        WebElement y = driver.findElement(By.xpath("//a[text()='Multiple Windows']"));

        if (y.isDisplayed() && y.isEnabled()) {

            y.click();

            System.out.println("Multiple Windows button clicked successfully.");

        } else {

            System.out.println("Multiple Windows button is not clickable.");
            

        }
        
        driver.findElement(By.cssSelector("a[href='/windows/new']")).click();

        
        Set<String> show = driver.getWindowHandles();// parent and child window
        Iterator<String> it = show.iterator();
        
        String parentID = it.next();
        String childID = it.next();
        
        driver.switchTo().window(childID);
        
        String First = driver.findElement(By.xpath("//h3[text()='New Window']")).getText();
        System.out.println(First);
        
        driver.switchTo().window(parentID);
        
        
        String last = driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText();
        System.out.println(last);
        
        
    }
}
