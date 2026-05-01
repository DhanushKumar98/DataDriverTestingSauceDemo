package com.interFaceElement;

public interface LoginPageInterFaceElements {
	
	String username_css = "#user-name";
	String password_css = "#password";
	String loginBtn_css = "#login-button";
	
	
	// Error Message
	String errorMessage_xpath = "(//h3[contains(text(),\"Epic sadface: You can only access '/inventory.html\")])[1]";
	String invalidErrorMessage_xpath = "//h3[contains(text(),'Epic sadface: Username and password do not match a')]";
}

