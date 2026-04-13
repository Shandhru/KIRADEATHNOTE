package com.pageobjectmanager;

import com.interfaceelement.LoginPage_Interface_Elements;
import com.interfaceelement.SearchPageInterface;
import com.pageobjectmodel.AddToCard_Page;
import com.pageobjectmodel.Login_Page;
import com.pageobjectmodel.PlaceOrder_Page;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private FileReaderManager fileReader;
	private static PageObjectManager pageobjectManager;
	private Login_Page loginPage;
	private SearchPage searchPage;
	private AddToCard_Page addToCardPage;
	private PlaceOrder_Page placeOrder;
	
	public FileReaderManager getFileReader() {
		if (fileReader == null) {
			fileReader =new FileReaderManager();
		}
		return fileReader;
	}
	
	public static PageObjectManager getPageObjectManager() {
		if(pageobjectManager == null) {
			pageobjectManager = new PageObjectManager();
		}
		return pageobjectManager;
	}
	
	public Login_Page getLoginPage() {
		if(loginPage==null) {
			loginPage=new Login_Page();
		}
		return loginPage;
	}
	
	public SearchPage getSearchPage() {
		if(searchPage==null) {
			searchPage=new SearchPage();		
		}
		return searchPage;
		}
	
	public AddToCard_Page getAddToCard_Page() {
		if(addToCardPage == null) {
			addToCardPage=new AddToCard_Page();
		}
		return addToCardPage;
	}
	
	public PlaceOrder_Page getPlaceOrder_Page() {
		if(placeOrder == null) {
			placeOrder =new PlaceOrder_Page();
		}
		return placeOrder;
	}
}
