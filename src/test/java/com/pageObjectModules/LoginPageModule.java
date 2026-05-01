package com.pageObjectModules;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;

import com.base.BaseClass;
import com.interFaceElement.LoginPageInterFaceElements;
import com.pageObjectManager.PageObjectManager;
import com.utility.ExcelReader;

public class LoginPageModule extends BaseClass implements LoginPageInterFaceElements {

	public LoginPageModule() {
		PageFactory.initElements(getDriver(), this);
	}

	@FindBy(css = username_css)
	private WebElement username;

	@FindBy(css = password_css)
	private WebElement password;

	@FindBy(css = loginBtn_css)
	private WebElement loginBtn;

	@FindBy(xpath = errorMessage_xpath)
	private WebElement errorMessage;

	@FindBy(xpath = invalidErrorMessage_xpath)
	private WebElement invalidErrorMessage;

	PageObjectManager pageObjectManager = new PageObjectManager();

	public void enterUsername(String user) {
		sendkeys(username, user);
	}

	public void enterPassword(String pass) {
		sendkeys(password, pass);
	}

	public void clickOnLoginBtn() {
		seleniumClick(loginBtn);
	}
	
	public String getErrorMessage() {
		return errorMessage.getText();
	}
			
}
