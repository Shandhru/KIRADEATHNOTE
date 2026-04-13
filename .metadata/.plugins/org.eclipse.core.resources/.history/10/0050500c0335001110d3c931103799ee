package com.runner;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.base.Base_Class_Test;
import com.utility.ReadExcelData;

public class TestRunner2 {
	
		public static void main(String[] args) throws InterruptedException  {
			
			WebDriver driver =new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.youtube.com/");
			
			Thread.sleep(2000);
			String username = ReadExcelData.getParicularData(6,0);

			driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(username);
			
			driver.findElement(By.xpath("//button[@title='Search']")).click();
			
//			
//			String username = ReadExcelData.getParicularData(6, 0);
//			driver.findElement(By.name("email")).sendKeys("username");
			
			
//			String password =ReadExcelData.getParicularData(2, 1);
//			driver.findElement(By.name("pass")).sendKeys(password);
//			
			
		}
}
