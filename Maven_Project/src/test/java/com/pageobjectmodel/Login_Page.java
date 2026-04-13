package com.pageobjectmodel;

import java.awt.SecondaryLoop;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.PageFactoryFinder;

import com.base.Base_Class_Test;
import com.interfaceelement.LoginPage_Interface_Elements;
import com.pageobjectmanager.PageObjectManager;

public class Login_Page extends Base_Class_Test implements LoginPage_Interface_Elements{

	@FindBy(xpath =login_xpath)
	private WebElement login;
	
	@FindBy (id = username_id)
	private WebElement username;
	
	@FindBy(css = password_css)
	private WebElement password;
	
	@FindBy(xpath= signin_xpath)
	private WebElement sigin;
	
	@FindBy(id = title_id)
	private WebElement title;
	
	public Login_Page() {
		PageFactory.initElements(driver, this);
	}
	
	public void validLoginPage() throws IOException, InterruptedException{
		implicitWait(30);
		clickOnElement(login);
		passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("username"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataPeoperty("password"));
		clickOnElement(sigin);
		getText(title);
	}
}

