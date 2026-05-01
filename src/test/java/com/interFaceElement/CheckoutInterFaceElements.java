package com.interFaceElement;

public interface CheckoutInterFaceElements {
	
	// Assertions 
	String firstProductPrice_xpath = "//a[@id='item_4_title_link']/following::div[3]";
	String secondProductPrice_xpath = "//a[@id='item_0_title_link']/following::div[3]";
	String thirdProductPrice_xpath = "//a[@id='item_1_title_link']/following::div[3]";
	String fourthProductPrice_xpath = "//a[@id='item_5_title_link']/following::div[3]";
	String fiveProductPrice_xpath = "//a[@id='item_2_title_link']/following::div[3]";
	String sixthProductPrice_xpath = "//a[@id='item_3_title_link']/following::div[3]";
	String titleForCheckout_xpath = "//span[text()='Your Cart']";
	
	
	
	
	// WebElement For action
	String checkoutBtn_css = "#checkout";
	String continueShoppingBtn_css = "#continue-shopping";
	
	String firstName_css = "#first-name";
	String lastName_css = "#last-name";
	String portalField_css = "#postal-code";
	
	String continueBtn_css = "#continue";
	
	 // Assertion 
	String overView_xpath = "//span[text()='Checkout: Overview']";
	String payment_Information_xpath = "//div[text()='Payment Information:']";
	String shippingInformation_xpath = "//div[text()='Shipping Information:']";
	String priceTotal_xpath = "//div[text()='Price Total']";
	String textOfTotalPrice_xpath = "//div[@class='summary_total_label']";
	
	String finishBtn_css = "#finish";
	
	String checkoutCompleted_xpath = "//span[text()='Checkout: Complete!']";
	String confirmationMessage_xpath = "//h2[text()='Thank you for your order!']/following::div[1]";
	
	String backHome_css = "#back-to-products";
	
	
	

}
