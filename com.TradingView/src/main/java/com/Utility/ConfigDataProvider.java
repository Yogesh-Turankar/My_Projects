package com.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;


public class ConfigDataProvider{
	
	public static Properties pro;
	
public ConfigDataProvider() throws Exception {
File src=new File("C:\\Users\\Yogesh\\eclipse-workspace\\com.TradingView\\Config\\Config.Properties");
FileInputStream file = new FileInputStream(src);
pro=new Properties();
pro.load(file);

	}

public String getbrowser() {
	return pro.getProperty("browser");
}

public String getURL() {
	return pro.getProperty("URL");
}

public String getusername() {
	return pro.getProperty("Username");
}

public String getpassword() {
	return pro.getProperty("Password");
}

public String getStockName() {
	return pro.getProperty("StockName");
}

}
