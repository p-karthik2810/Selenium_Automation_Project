package com.ShoppersStack_GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	
	public void captureWebPageScreenshot(WebDriver driver)throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		//TakeScreenshot ts= (TakeScreenshot) driver;
		File temp= ts.getScreenshotAs(OutputType.FILE);
		File dest= new File(FrameWorkConstants.ScreenshotPath);
		FileHandler.copy(temp, dest);
		
	}

	public void captureWebElementScreenshot(WebElement element) throws IOException
	{
		File temp= element.getScreenshotAs(OutputType.FILE);
		File dest=new File(FrameWorkConstants.ScreenshotPath);
		FileHandler.copy(temp, dest);
	}
	
	
	public void selecyByValue (WebElement element,String value)
	{
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	
	//Here we are using javascript executer for click option, because sometimes normal clcik wont work throws 
	//elementnotfound exception
	
	public void clickByJavaScrpitExecuter (WebDriver driver, WebElement element)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()",element);
		
	}
	
	//webelements are in POM

	
}
