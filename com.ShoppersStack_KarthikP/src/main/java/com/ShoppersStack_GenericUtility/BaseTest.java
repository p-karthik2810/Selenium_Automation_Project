package com.ShoppersStack_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.ShoppersStack_POM.Home_Page;
import com.ShoppersStack_POM.Login_Page;
import com.ShoppersStack_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class BaseTest {

	// Making evertthing public, because we are accessing driver control from script
	// which is in src/test/java

	public WebDriver driver;
	public static WebDriver sDriver;
	public File_Utility fileutility = new File_Utility();
	public ExtentSparkReporter spark;
	public ExtentReports reports;
	public ExtentTest test;
	public Welcome_Page welcomepage;
	public Login_Page loginpage;
	public Home_Page homepage;
	public WebDriverWait wait;
	public WebDriverUtility webdriverutility = new WebDriverUtility();

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("-----BS-----------");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("------BT-------Extentreport started---");
		spark = new ExtentSparkReporter(FrameWorkConstants.RepotsPath);
		reports = new ExtentReports();
		reports.attachReporter(spark);
		test = reports.createTest("Demo");

	}

	@BeforeClass
	public void beforeClass() throws IOException {
		System.out.println("----BC-----Browser launched---");

		// below 2 lines is to get browsername and url from property file
		String browser = fileutility.readDataFromPropertyFile("browserName");
		String url = fileutility.readDataFromPropertyFile("url");

		// below 2 line is to get browsername and url from command line

	  //   String browser = System.getProperty("browserName");
	   //	 String url = System.getProperty("url");

		if (browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}

		sDriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get(url);

	}

	@BeforeMethod
	public void beforeMethod() throws InterruptedException, IOException {
		System.out.println("----------BM----Login--");
		welcomepage = new Welcome_Page(driver);
		wait = new WebDriverWait(driver, Duration.ofSeconds(25));
		wait.until(ExpectedConditions.elementToBeClickable(welcomepage.getLoginBtn()));
		Thread.sleep(3000);
		welcomepage.getLoginBtn().click();
		loginpage = new Login_Page(driver);
		loginpage.getEmailTextField().sendKeys(fileutility.readDataFromPropertyFile("username"));
		loginpage.getPasswordTextField().sendKeys(fileutility.readDataFromPropertyFile("password"));
		loginpage.getLoginBtn().click();
		homepage = new Home_Page(driver);

	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("-------AM---------Logout--");
		homepage.getAccountSettingBtn().click();
		homepage.getLogOutBtn().click();
	}

	@AfterClass
	public void afterClass() throws InterruptedException {
		System.out.println("-----AC-------- Browser closed--");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void afterTest() {
		System.out.println("-------AT----ExtentReport Ended-------");
		reports.flush();
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("-----------AS--------");
	}

}
