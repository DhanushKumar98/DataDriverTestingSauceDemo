package com.interFaceElement;

public interface ProductsPageInterFaceElements {
	
	// WebElements for Actions
	String titleProducts_xpath = "//span[@class='title']";
	String sauceLabsBackPackProduct_id = "add-to-cart-sauce-labs-backpack";
	String sauceLabsBikeLightProduct_id = "add-to-cart-sauce-labs-bike-light";
	String sauceLabsBoltTshirt_id = "add-to-cart-sauce-labs-bolt-t-shirt";
	String sauceLabsFleeceJacket_id = "add-to-cart-sauce-labs-fleece-jacket";
	String sauceLabsOnesie_id = "add-to-cart-sauce-labs-onesie";
	String TestAlltheThingsTShirtRed_id = "add-to-cart-test.allthethings()-t-shirt-(red)";
	
	
	// For Assertion 
	String firstProduct_xpath = "//a[@id='item_4_title_link']/following::div[1]";
	String secondProduct_xpath = "//a[@id='item_0_title_link']/following::div[1]";
	String thirdProduct_xpath = "//a[@id='item_1_title_link']/following::div[1]";
	String fourthProduct_xpath = "//a[@id='item_5_title_link']/following::div[1]";
	String fivthProduct_xpath = "//a[@id='item_2_title_link']/following::div[1]";
	String sixthProduct_xpath = "//a[@id='item_3_title_link']/following::div[1]";
	String shoppingCard_xpath = "//div[@id='shopping_cart_container']/a";
	String categorieDropdown_xpath ="//select[@class='product_sort_container']/option";
	
	
	
	

}
