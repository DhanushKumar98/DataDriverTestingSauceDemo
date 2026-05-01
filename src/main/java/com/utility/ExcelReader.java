package com.utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ExcelReader {

	public static Object[][] getData(String sheetName) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(
				"./TestData/LoginTestCasesForAutomation For DataDrivenTesting Using Excel.xlsx");

		Workbook workbook = WorkbookFactory.create(fis);

		Sheet sheet = workbook.getSheet(sheetName);

		int row = sheet.getPhysicalNumberOfRows();

		int cols = sheet.getRow(0).getPhysicalNumberOfCells();

		Object[][] data = new Object[row - 1][cols];

		for (int i = 1; i < row; i++) {
			for (int j = 0; j < cols; j++) {
				data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
			}
		}
		workbook.close();
		return data;

//		@DataProvider(name = "loginData")
//		public Object[][] getLoginData() throws IOException {
//			return ExcelReader.getData("Sheet1");
//		}	
	}

}
