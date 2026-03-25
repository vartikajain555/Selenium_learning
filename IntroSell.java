import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class IntroSell {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//for chrome
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\jeenu\\Downloads\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		//for firefox 
		//System.setProperty("webdriver.gecko.driver", "C:\\Users\\jeenu\\Downloads\\geckodriver.exe");
		//WebDriver driver = new FirefoxDriver(); 
		
		//Microsoftedge
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\jeenu\\Downloads\\msedgedriver.exe");
		//WebDriver driver = new EdgeDriver();
		
		
		driver.get("https://rahulshettyacademy.com/");// to open the url using selenium 
		//driver.get("https://www.google.com/");
		System.out.println(driver.getTitle());// to get the title of the url on the console
		System.out.println(driver.getCurrentUrl());// to get the url of current web page on the console
		driver.close();

	}

}
