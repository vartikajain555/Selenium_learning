package Section7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "vartika";
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.id("name")).sendKeys(text);
		driver.findElement(By.cssSelector("[id = 'alertbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());
//		to accept alert
		driver.switchTo().alert().accept();
		driver.findElement(By.id("confirmbtn")).click();
		System.out.println(driver.switchTo().alert().getText());
//		to dismiss alert
		driver.switchTo().alert().dismiss();
		driver.close();
	}

}
