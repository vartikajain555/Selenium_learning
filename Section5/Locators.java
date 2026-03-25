package Section5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\jeenu\\Downloads\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://rahulshettyacademy.com/locatorspractice/");//get to the link 
		
		driver.findElement(By.id("inputUsername")).sendKeys("vartika");// using locator id and sending value to it
		
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");// using locator name and sending value to it
		
		driver.findElement(By.className("signInBtn")).click();//using className locator and clicking on it
		
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());//using cssSelector locator and getting text from it
		
		driver.findElement(By.linkText("Forgot your password?")).click();//using linktext locator and clicking on it
		
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("john");//using xpath locator and sending value to it
		
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("jhon@jgj.com");//generic cssSelector
		
		driver.findElement(By.xpath("//input[@type ='text'][2]")).clear();
		
		driver.findElement(By.cssSelector("input[type = 'text']:nth-child(3)")).sendKeys("jhon@gmail.com");
		
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("4567892558");
		
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		
		driver.findElement(By.xpath("//div[@class = 'forgot-pwd-btn-conainer']/button[1]")).click();
		
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.id("chkboxOne")).click();
		
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();
	}

}
