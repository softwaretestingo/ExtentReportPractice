package com.softwaretestingo.browserlaunch;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.softwaretestingo.factory.DriverFactory;
import java.io.IOException;

@Listeners({})
public class ST03_LaunchEdgeBrowser {

    WebDriver driver;

    @Test
    public void launchEdgeBrowser() throws InterruptedException, IOException 
    {
        driver = ST03_LaunchEdgeBrowser.getBrowserDriver();
        driver.manage().window().maximize();
        driver.get("https://softwaretestingo.blogspot.com/");
        Thread.sleep(3000);
        driver.quit();
    }
    
	public static WebDriver getBrowserDriver()
	{
		WebDriver driver=new EdgeDriver();
		DriverFactory.tlDriver.set(driver);
		return driver;
	}


}
