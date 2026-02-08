package multiplebrowsertesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

import liabrary.Reuseability;

public class crossbrowsertest {
	WebDriver driver;
	String BaseUrl = "https://www.login.hiox.com/login?referrer=easycalculation.com";
	
	@Parameters("browserName")
	@BeforeTest
	
	public void setup(String browserName) {
		System.out.println("browser name is : "+browserName);
		if (browserName.equalsIgnoreCase("Chrome") || browserName.equalsIgnoreCase("GC")
	               || browserName.equalsIgnoreCase("Google Chrome")) {
	           driver = new ChromeDriver();
	           driver.manage().window().maximize();
	       } else if (browserName.equalsIgnoreCase("FF") || browserName.equalsIgnoreCase("Firefox")
	               || browserName.equalsIgnoreCase("Mozilla")) {
	           driver = new FirefoxDriver();
	           driver.manage().window().maximize();
	       } else if (browserName.equalsIgnoreCase("Edge") || browserName.equalsIgnoreCase("EG")
	               || browserName.equalsIgnoreCase("Microsoft Edge")) {
	           driver = new EdgeDriver();
	           driver.manage().window().maximize();
	       } else {
	           System.out.println("Sorry this browser do not support");
	       }
		
	}
	@Test
	public void BrowserTest () {
		driver.get(BaseUrl);
		Reuseability.capturedScreenShot(driver, "1.LogIn to easy calculation application");
		
		driver.findElement(By.id("log_email")).sendKeys("99889898989");
		driver.findElement(By.id("log_password")).sendKeys("tanya@70111");
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		
		Reuseability.capturedScreenShot(driver, "2.LogOut to easy calculation application");
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

	
}
