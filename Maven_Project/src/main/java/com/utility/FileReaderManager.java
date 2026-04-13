package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {

	private static FileInputStream fileInputStream;
	private static Properties property;
	
	public static void setupProperty() throws IOException {
		File file= new File("C:\\Users\\Shandhru\\eclipse-workspace\\Maven_Project\\src\\main\\resources\\TestData.properties");
		try {
			fileInputStream =new FileInputStream(file);
			property =new Properties();
			property.load(fileInputStream);
		}catch (FileNotFoundException e) {
			Assert.fail("ERROR: OCCURED DURING FILE LOADING");
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING FILE READING");
		}
	}
	public static String getDataPeoperty(String value) throws IOException{
		setupProperty();
		String date=property.getProperty(value);
		return date;
	}
	public static void main(String[] args) throws IOException{
		System.out.println(getDataPeoperty("browser"));
	}
}
