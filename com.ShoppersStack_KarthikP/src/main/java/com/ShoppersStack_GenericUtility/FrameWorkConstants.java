package com.ShoppersStack_GenericUtility;

public interface FrameWorkConstants {
	// calling javautility clss to get localDateTime method
	JavaUtility javautility = new JavaUtility();
	static final String excelPath = "./src/test/resources/testData/ShopperData_.xlsx";
	static final String propertyPath = "./src/test/resources/testData/ShoppersStackPropertyFile.properties";

	static final String ScreenshotPath = "./ScreenShot/" + javautility.localDateAndTime() + ".png";
	static final String RepotsPath = "./Reports/" + javautility.localDateAndTime() + ".html";

}
