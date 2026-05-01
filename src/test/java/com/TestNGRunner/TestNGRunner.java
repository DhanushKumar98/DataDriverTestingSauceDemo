package com.TestNGRunner;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;
import com.utility.ExcelReader;

public class TestNGRunner extends BaseClass {

	PageObjectManager pageObjectManager = new PageObjectManager();

	@BeforeTest
	public void setUp() {
		launchBrowser(pageObjectManager.getFileReaderManager().getDataProperty("browser"));
	}

	@BeforeMethod
	public void openLoginPage() {
		launchUrl(pageObjectManager.getFileReaderManager().getDataProperty("url"));
	}

	@DataProvider(name = "loginData")
	public Object[][] getLoginData() throws IOException {
		return ExcelReader.getData("SauceDemo");
	}

	@Test(dataProvider = "loginData")
	public void loginPageTest(String testCaseID, String username, String password, String expected) {

		pageObjectManager.getLoginPage().enterUsername(username);
		pageObjectManager.getLoginPage().enterPassword(password);
		pageObjectManager.getLoginPage().clickOnLoginBtn();
	}

	@AfterTest
	public void tearDown() {
		quitBrowser();
	}

}
