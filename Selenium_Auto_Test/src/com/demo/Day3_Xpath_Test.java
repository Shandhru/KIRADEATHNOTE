package com.demo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day3_Xpath_Test {
	
	public static WebDriver driver;
	static int minimum;
	static List<Integer> amamzonList = new ArrayList<>();
	
//step 1: Launch Browser
	  public static void broswerlaunch() {
		  driver =new ChromeDriver();//Starts Chrome
		  driver.manage().window().maximize();
		  driver.get("https://www.amazon.in/");// Opens Amazon Page

}
//step 2: Extract all prices
	  public static void getAllPrice() {
	//Locate all elements with strike-through prices
	
List<WebElement> priceDeals = driver.findElements(By.xpath("//span[@class=\"a-price-whole\"]"));
	
		  for (WebElement price : priceDeals) {
		String getPrice = price.getText();
		String replaceAll = getPrice.replaceAll(", ", "").trim(); //remove commas
		try{
			int parseInt = Integer.parseInt(replaceAll);//convert to integer
			amamzonList.add(parseInt);//Add to AmazonList
		} catch (NumberFormatException e) {
			// skip invalid values
		}
}
		System.out.println("All Price: "+amamzonList);
}
 //Step:3 Find minimum Price
	  public static void getMinimum() {
		  if(!amamzonList.isEmpty()) {
		minimum = Collections.min(amamzonList);// Finds Smallest Values
		System.out.println("Minimum Price is: Rs."+ minimum);
}else {
	System.out.println("no prices found. check Xpath.!");
      } 
}
 //Step:4 Close Browser
	  public static void closeBrowser() {
		  driver.quit();
	}
	  public static void main(String[] args) {
		broswerlaunch();
		getAllPrice();
		getMinimum();
		closeBrowser();
	}
}
	
    	 
		

	


