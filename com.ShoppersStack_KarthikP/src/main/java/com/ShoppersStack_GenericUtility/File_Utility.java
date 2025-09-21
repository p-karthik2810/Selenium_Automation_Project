package com.ShoppersStack_GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_Utility {

	
	//code to get data from property file
	public String readDataFromPropertyFile(String Key) throws IOException
	{
		//to give path
		FileInputStream fis = new FileInputStream(FrameWorkConstants.propertyPath);
		Properties pro = new Properties();
		pro.load(fis);
		String value= pro.getProperty(Key);
		return value;
				
		
	}
	
	public String readDataFromExcelFile(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException
	{
		//to give path
		FileInputStream fis = new FileInputStream(FrameWorkConstants.excelPath);
		//to create virtual Workbook(excel)
		Workbook wb = WorkbookFactory.create(fis);
		//to get value from cell (use getSTringcell value if it is string or else use .toString())
		String value= wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();
		return value;		
		
	}
	
	
	
}
