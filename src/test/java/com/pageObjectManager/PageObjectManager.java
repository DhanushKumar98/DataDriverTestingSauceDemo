package com.pageObjectManager;

import com.pageObjectModules.LoginPageModule;
import com.utility.ExcelReader;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	
	private LoginPageModule loginPage;
	private FileReaderManager fileReaderManager;
	private ExcelReader excelReader;
	
	
	public LoginPageModule getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPageModule();
		}
		return loginPage;
	}
	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
			}
		return fileReaderManager;
	}
	
	
	public ExcelReader getExcelReader() {
		if(excelReader == null) {
			excelReader = new ExcelReader();
		}
		return excelReader;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
