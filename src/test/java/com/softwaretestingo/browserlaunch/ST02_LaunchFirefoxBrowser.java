package com.softwaretestingo.browserlaunch;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.softwaretestingo.factory.DriverFactory;

public class ST02_LaunchFirefoxBrowser 
{
	static WebDriver driver;
	@Test
	public void launchFirefoxBrowser() throws InterruptedException
	{
		driver=ST02_LaunchFirefoxBrowser.getBrowserDriver();
		driver.manage().window().maximize();
		driver.get("https://softwaretestingo.blogspot.com/");
		Thread.sleep(3000);
		String title=driver.getTitle();
		SoftAssert softassert=new SoftAssert();
		softassert.assertEquals(title, "Manoj");
		softassert.assertAll();
	}
	

    @AfterMethod(alwaysRun = true)
    public void tearDown() 
    {
        if (driver != null) 
        {
            driver.quit(); // ALWAYS closes browser
        }
    }

	
	public static WebDriver getBrowserDriver()
	{
		WebDriver driver=new FirefoxDriver();
		DriverFactory.tlDriver.set(driver);
		return driver;
	}
}
