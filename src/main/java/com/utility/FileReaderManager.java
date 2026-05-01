package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class FileReaderManager {
	
	private static FileInputStream fis;
	private static Properties property;
	
	public static void setUpDataProperty() {
		try {
			File file = new File("src/main/resources/property/config.properties");
				
			fis = new FileInputStream(file);
			property = new Properties();
			property.load(fis);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static String getDataProperty(String keydata) {
		setUpDataProperty();
		String value = property.getProperty(keydata);
		return value;
	}
	
	public static void main(String[]args) {
		String data = getDataProperty("browser");
		System.out.println(data);
	}
	
	
	
	

}
