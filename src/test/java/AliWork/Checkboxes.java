package AliWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Checkboxes {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // checkbox validation
        
        boolean status = driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected();
        System.out.println("Before Click: " +status);
        
        Assert.assertFalse(status);
        
        driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
        
        status= driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected();
        System.out.println("After Click: " +status);
        
        Assert.assertTrue(status);
        
        
        //seAssert.assertFalse(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());

        //driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();

        //Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());

        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

        // passenger dropdown
        driver.findElement(By.cssSelector(".paxinfo")).click();
        Thread.sleep(1000);

        int i = 1;
        while (i < 5) {
            driver.findElement(By.id("hrefIncAdt")).click();
            i++;
        }

        driver.findElement(By.id("btnclosepaxoption")).click();
        //System.out.println(driver.findElement(By.cssSelector(".paxinfo")).getText());
        Assert.assertEquals(driver.findElement(By.cssSelector(".paxinfo")).getText(), "5 Adult");
        
        System.out.println(driver.findElement(By.cssSelector(".paxinfo")).getText());

        driver.quit();
    }
}