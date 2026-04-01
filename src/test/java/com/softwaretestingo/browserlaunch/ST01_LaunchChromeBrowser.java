package com.softwaretestingo.browserlaunch;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.softwaretestingo.factory.DriverFactory;

public class ST01_LaunchChromeBrowser 
{
	@Test
	public void launchChromeBrowser() throws InterruptedException
	{
		WebDriver driver=ST01_LaunchChromeBrowser.getBrowserDriver();
		driver.manage().window().maximize();
		driver.get("https://softwaretestingo.blogspot.com/");
		Thread.sleep(3000);
		driver.quit();
	}
	
	public static WebDriver getBrowserDriver()
	{
		WebDriver driver=new ChromeDriver();
		DriverFactory.tlDriver.set(driver);
		return driver;
	}
}
