package Mylearnigs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsLearning {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	driver.get("https://rahulshettyacademy.com/seleniumPractise/");
	
	driver.findElement(By.cssSelector("input[type = 'search']")).sendKeys("Cucumber");
	
//	driver.findElement(By.xpath("(//button[@type = 'button'])[2]")).click();
	
//	driver.findElement(By.xpath("//img[@alt = 'Cart']")).click();
	
//	driver.findElement(By.xpath("//div/button[2]")).click();
	
	
	}
}
