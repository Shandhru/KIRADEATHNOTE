package com.cz;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

		public class IPT_Day4_Test {
			
		    public static WebDriver driver;
		    static int minimum;
		    static List<Integer> list = new ArrayList<>();

		    // Step 1: Launch Browser
		    public static void browserLaunch() {
		        driver = new ChromeDriver(); // Starts Chrome
		        driver.manage().window().maximize(); // Maximizes window
		        driver.get("https://www.myntra.com/men-sports-shoes"); // Opens Myntra page
		    }

		    // Step 2: Extract all prices
		    public static void getAllPrice() {
		        // Locate all elements with strike-through prices
		        List<WebElement> allPrice = driver.findElements(By.xpath("//span[@class='product-strike']"));

		        for (WebElement price : allPrice) {
		            String getPrice = price.getText(); // Example: "Rs. 2,999"
		            String replaceAll = getPrice.replaceAll("Rs. ", "").replaceAll(",", ""); // Remove Rs. and commas
		            int parseInt = Integer.parseInt(replaceAll); // Convert to integer
		            list.add(parseInt); // Add to list
		        }
		        System.out.println("All Prices: " + list);
		    }

		    // Step 3: Find minimum price
		    public static void getMinimum() {
		        minimum = Collections.min(list); // Finds smallest value
		        System.out.println("MINIMUM PRICE IS: Rs. " + minimum);
		    }

		    // Step 4: Close browser
		    public static void closeBrowser() {
		        driver.quit();
		    }

		    // Main method to run everything
		    public static void main(String[] args) {
		        browserLaunch();
		        getAllPrice();
		        getMinimum();
		        closeBrowser();
		    }
		
	}


		
