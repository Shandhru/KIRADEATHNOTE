package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class_Test;
import com.interfaceelement.SearchPageInterface;

public class SearchPage extends Base_Class_Test implements SearchPageInterface{
	
	@FindBy (linkText = Categories_linkText)
	private WebElement laptops;
	
	@FindBy(xpath = LaptopModel_xpath)
	private WebElement laptopModel;
	
	@FindBy (xpath = AddtoCart_xpath)
	private WebElement addToCart;

	
	public SearchPage() {
		PageFactory.initElements(driver, this);
		}
		
	
	public void validSearchPage() throws InterruptedException {
		Thread.sleep(3000);
		clickOnElement(laptops);
		clickOnElement(laptopModel);
		Thread.sleep(2000);
		clickOnElement(addToCart);
	}
}
