package com.ReusableFunctions;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.Baseclass.Library;

public class SeleniumReusable extends Library {
	
	public SeleniumReusable(WebDriver driver) {
		
		this.driver=driver;
		
		//Enter the Text of Element
	}
	public void EnterValue(WebElement element,String Text)
	{
		
		try
		{
			element.sendKeys(Text);
			
		}
		
		catch(Exception e)
		{
			System.out.println("No such element Exception");
			
		}
		
	}
	
	//Clicks the element
	public void click(WebElement element)
	{
		
		try {
			
			element.click();
			
		}
		
		catch(Exception e)
		
		{
			System.out.println("No Such element Exception");
			}
		}
		
		//Get the Title of the page
		public void gettitle() {
			
			try {
				System.out.println(driver.getTitle());
				
			}
			
			catch(Exception e)
			{
				
				System.out.println("Couldn't get the Title");
			}
		}
		
		//Takes the Screenshot of the test case
		public void screenshot(String path) {
			TakesScreenshot TS=(TakesScreenshot)driver;
			File Source=TS.getScreenshotAs(OutputType.FILE);
			
			try {
				
				FileUtils.copyFile(Source,new File(path));
			}
			catch(Exception e)
			{
				System.out.println("Screenshot not found");
			}
			
		
	}
	}

