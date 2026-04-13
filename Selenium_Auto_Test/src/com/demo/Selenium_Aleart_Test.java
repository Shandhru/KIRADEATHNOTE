package com.demo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Selenium_Aleart_Test {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://letcode.in/alert");
		driver.manage().window().maximize();
		
		//simple Alert
		WebElement sa = driver.findElement(By.id("accept"));
		sa.click();
		
		Thread.sleep(3000);
		Alert alt = driver.switchTo().alert();
		alt.accept();
		
		//Confirm Alert
		WebElement cAt = driver.findElement(By.id("confirm"));
		cAt.click();
		Thread.sleep(2000);
		Alert confirmAt = driver.switchTo().alert();
		confirmAt.dismiss(); //to cancel
		
		
		//Prompt Alert
		WebElement promptAlert = driver.findElement(By.xpath("//button[@id='prompt']"));
		promptAlert.click();
		
		Thread.sleep(2000);
		Alert pt = driver.switchTo().alert();
		pt.sendKeys("valaikai");
		String text = pt.getText();
		
		Thread.sleep(3000);
		pt.accept();
		
		System.out.println("Test Complete");
		
		TakesScreenshot st =(TakesScreenshot) driver;
		File source = st.getScreenshotAs(OutputType.FILE);
		//\\S1.png imagename.filetype
		File dest=new File("C:\\Users\\Shandhru\\eclipse-workspace\\Selenium_Auto_Test\\Selenium_TakesSreenshot\\S1.png");
		
		FileHandler.copy(source, dest);
			
		driver.quit();
		
		
		
	}

}
