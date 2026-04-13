package com.demo;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_Select_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://letcode.in/dropdowns");
		driver.manage().window().maximize();
		
		WebElement sD = driver.findElement(By.id("fruits"));
		sD.click();
		System.out.println("******Single DropDown*******");
		
		Select s = new Select(sD);
		
		List<WebElement> oP = s.getOptions();
		for(WebElement kd: oP) {
//			String text1 = kd.getText();
			System.out.println(kd.getText());
		}
		
		s.selectByValue("0");
		Thread.sleep(2000);
		s.selectByIndex(1);
		s.selectByVisibleText("Banana");
		Thread.sleep(2000);
		
		WebElement sp = driver.findElement(By.id("superheros"));
		
		Select s1=new Select(sp);
		boolean multiple = s1.isMultiple();
		
		System.out.println(multiple);
		
		s1.selectByIndex(4);
//		Thread.sleep(2000);
		s1.selectByIndex(5);
//		Thread.sleep(2000);
		s1.selectByIndex(8);
//		Thread.sleep(3000);
		s1.selectByIndex(1);
		s1.selectByValue("mm");
		s1.selectByValue("ts");
		
		System.out.println("*********multiple DropDown*********");
		List<WebElement> options = s1.getOptions();
		
		for(WebElement m : options)  {
//			String box = m.getText();
		    System.out.println(m.getText());
		}
		System.out.println("*******SELECTED OPTIONS******8");
	
		List<WebElement> allSelectedOptions = s1.getAllSelectedOptions();
		for (WebElement mp: allSelectedOptions) {
			String text2 = mp.getText();
			System.out.println(text2);
		}

		WebElement firstSelectedOption = s1.getFirstSelectedOption();
		
		System.out.println("firstSelectedOption: "+firstSelectedOption.getText());
//		
		s1.deselectByValue("ts");
		s1.deselectAll();
		
		driver.switchTo().defaultContent();

		driver.quit();
		
		
	}

}
