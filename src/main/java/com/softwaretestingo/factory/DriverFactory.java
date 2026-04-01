package com.softwaretestingo.factory;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class DriverFactory {
	WebDriver driver;
	Properties prop;

	public static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	public static String highlight;
	
	
	/**
	 * Get the local thread copy of the driver
	 */
	public static WebDriver getDriver() 
	{
		
		return	tlDriver.get();
	}
	
	public static String getScreenshot()
	{
		File srcFile=((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.FILE); 
		String path = System.getProperty("user.dir") + "/screenshot/" + System.currentTimeMillis() + ".png";
		File destination = new File(path);
		try 
		{
			FileHandler.copy(srcFile, destination);

		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		return path;
	}
}