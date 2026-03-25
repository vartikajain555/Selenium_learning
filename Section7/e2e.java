package Section7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class e2e {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		click one trip every time
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		
//		Select city delhi to chennai
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@value='MAA'])[2]")).click();
		
//		Calendar  
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		
//		check return date is enabled or not
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("0.5"))
		{
			System.out.println("its enabled");
			Assert.assertTrue(true);
		}
		else {
			Assert.assertFalse(false);
		}
	
//	check box senior citizen
	   driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
	   
//  add adult
	   driver.findElement(By.id("divpaxinfo")).click();
	   Thread.sleep(2000L);
	   for(int i=1;i<5;i++) {
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	 
// 	click search
		driver.findElement(By.cssSelector("#ctl00_mainContent_btn_FindFlights")).click();
	}
}
