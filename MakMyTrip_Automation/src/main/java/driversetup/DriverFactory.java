package driversetup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import config.ConfigReader;
import config.EnvioronmentConfig;

public class DriverFactory {
	
	public static WebDriver driver;
	public static EnvioronmentConfig envConfig;
	
	public void setup() {
		envConfig = ConfigReader.getActiveEnironment();
		
		
		if(envConfig.getBrowserName().equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		if(envConfig.getBrowserName().equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		if(envConfig.getBrowserName().equals("edge"))
		{
			driver = new EdgeDriver();
		}
		
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(1000));
		
		
		
		System.out.println("Url");
		driver.get(envConfig.getBaseUrl());
	}
	
	public void tearDown() {
		if(driver !=null)
		{
			
			driver.quit();
		}
	}

}
