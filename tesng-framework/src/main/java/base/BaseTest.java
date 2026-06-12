package base;

import org.apache.logging.log4j.core.tools.picocli.CommandLine.Parameters;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.*;


import factory.DriverFactory;

public class BaseTest {
	public WebDriver driver;
	
	@BeforeMethod
	public void setup( )
	{
		driver=DriverFactory.getDriver("chrome");
		
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	@AfterMethod 
	public void tearDown()
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}

}
