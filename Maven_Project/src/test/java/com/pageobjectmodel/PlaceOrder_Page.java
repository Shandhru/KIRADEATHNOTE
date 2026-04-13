package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class_Test;
import com.interfaceelement.PlaceOrder_Interface;
import com.pageobjectmanager.PageObjectManager;

public class PlaceOrder_Page extends Base_Class_Test implements PlaceOrder_Interface {
	@FindBy(id=name_id)
	private WebElement name;
	
	@FindBy(id=country_id)
	private WebElement country;
	
	@FindBy(id=city_id)
	private WebElement city;
	
	@FindBy(id=creditcard_id)
	private WebElement creditcard;
	
	@FindBy(id=month_id)
	private WebElement month;
	
	@FindBy(id=year_id)
	private WebElement year;
	
	@FindBy (xpath=purchase_xpath)
	private WebElement purchase;
	
	public PlaceOrder_Page() {
		PageFactory.initElements(driver, this);
	} 
	public void validPlaceOrder() throws IOException, InterruptedException{
		implicitWait(30);
		passInput(name, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("name"));
		
		passInput(country, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("country"));
		passInput(city, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("city"));
		passInput(creditcard, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("creditcard"));
		passInput(month, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("month"));
		passInput(year, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("year"));
		
		clickOnElement(purchase);
	}
}
	
	
	


