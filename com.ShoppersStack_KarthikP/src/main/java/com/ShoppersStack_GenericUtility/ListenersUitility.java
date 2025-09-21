package com.ShoppersStack_GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenersUitility implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
        TakesScreenshot ts = (TakesScreenshot) BaseTest.sDriver;
        File temp= ts.getScreenshotAs(OutputType.FILE);
        File dest= new File(FrameWorkConstants.ScreenshotPath);
      //  here because of override throws wont support , so using try catch block
        try {
			FileHandler.copy(temp, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
