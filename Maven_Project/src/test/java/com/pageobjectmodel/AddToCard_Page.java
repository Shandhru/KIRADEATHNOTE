package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class_Test;
import com.interfaceelement.AddToCard_Interface;

public class AddToCard_Page extends Base_Class_Test implements AddToCard_Interface{

	@FindBy (id = cart_id)
     private WebElement cart;
     
     @FindBy (xpath = placeorder_xpath)
     private WebElement placeorder;
    
     public AddToCard_Page() {
    	 PageFactory.initElements(driver, this);
     }
     public void validAddToCard(){
    	 	
    	 implicitWait(20);
    	 
    	 clickOnElement(cart);
    	 clickOnElement(placeorder);
     }
}
	
	
