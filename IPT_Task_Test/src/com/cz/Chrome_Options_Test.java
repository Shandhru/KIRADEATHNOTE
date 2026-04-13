package com.cz;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Chrome_Options_Test {

	public static void main(String[] args) {

// Create ChromeOptions Object
		ChromeOptions options =new ChromeOptions();
		
//ChromeOptions Arguments
		// Launch Maximized
		options.addArguments("--start-maximized");
		// Disable Pop-ups
		options.addArguments("--displayed-notifications");
		// open in incognito mode
		options.addArguments("-incognito");
		// Run without UI (Headless mode)
		options.addArguments("--headless");
		
// Launch Chrome with options
		WebDriver driver = new ChromeDriver();
		
// Navigate to a website
		driver.get("https://www.youtube.com/");
		System.out.println("Tittle: "+ driver.getTitle());
		
// Close browser
		driver.quit();
	}

}
