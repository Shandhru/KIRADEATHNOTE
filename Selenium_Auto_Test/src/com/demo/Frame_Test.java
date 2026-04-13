package com.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		
		driver.get("https://www.letcode.in/frame");
		driver.manage().window().maximize();
		
		//switching to frame with the id or name
		driver.switchTo().frame("firstFr");
		
		WebElement firstName = driver.findElement(By.name("fname"));
		Thread.sleep(2000);
		firstName.sendKeys("valaka");
		
		//switch to alert box
//		driver.switchTo().alert().dismiss();
		
		
		WebElement innerframe = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		driver.switchTo().frame(innerframe);
		
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("sad@213");
		
		//switch to previous frame 
		driver.switchTo().parentFrame();
		
		WebElement lastName = driver.findElement(By.name("lname"));
		lastName.sendKeys("aererg");
		
		//switch to default frame
		driver.switchTo().defaultContent();
		
		driver.quit();	
		
	}

}
