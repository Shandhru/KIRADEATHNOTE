package com.base;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Base_Class_Test {
//Browser Launch 
	public static WebDriver driver;
//in here i removed void then added"WebDriver".  
		
	protected static WebDriver launchBrowser(String browserName) {
		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}else if(browserName.equalsIgnoreCase("edge") ) {
				driver = new EdgeDriver();
			}else if(browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}
	  } catch (Exception e) {
		  Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH");
	  }
		  driver.manage().window().maximize();
		  return driver;//if no 'void' then need to give 'return' keyword value(driver)
	}
//LAUNCH URL
	protected static void launchUrl(String url) {
		try {
	driver.get(url);
	  } catch (Exception e) {
		Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
	  }		
	}
//GET PAGE TITLE();
	protected static void pageTitle(String title) {
		try {
			title = driver.getTitle();
			System.out.println("Page Title: "+title);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING GETTING PAGE TITLE");
		}
	}
//GET CURRENT URL();
	protected static void currentUrl(String url) {
		try {
			url=driver.getCurrentUrl();
			System.out.println("Current URL: "+url);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING GETTING CURRENT URL");
		}
	}
//WINDOWS HANDLING
	protected static void windowsHandling(int num) {
		try {
			List<String> allWindow = new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(allWindow.get(num));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING WINDOW HANDLING");
		}
	}
//GET TEXT()
	protected static void showText(WebElement element, String text) {
		try {
			text= element.getText();
			System.out.println("Element Text: "+text);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING TEXT FETCH");
		}
	}
//GET ATTRIBUTE()
	protected static void showAttribute(WebElement element, String attributeName, String attributeValue) {
		try {
			attributeValue=element.getAttribute(attributeName);
			System.out.println("Attribute["+attributeName+"] Value: "+attributeValue);
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ATTRIBUTE FETCH");
		}
	}
//SEND KEYS(TYPE VALUE)
	protected static void passInput(WebElement element, String value) {
		try {
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE PASSING");
		}
	}
//CLICK BUTTON
	protected static void clickOnElement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");
		}
		
	}
//SELECT OPTION
	protected static void selectOption(WebElement element, String type, String value) {
		Select select = new Select(element);
		try {
			if(type.equalsIgnoreCase("Text")) {
				select.selectByVisibleText(value);
			}else if (type.equalsIgnoreCase("Index")) {
				select.selectByIndex(Integer.parseInt(value));//Convent Integer into String by using parseInt
			}else if(type.equalsIgnoreCase("Value")) {
				select.selectByValue(value);
			}
				
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE SELECTION");
		}
	}
//DESELECT OPTION
	protected static void deselectOption(WebElement element, String type, String value) {
		Select select = new Select(element);
		try {
			if(type.equalsIgnoreCase("Text")) {
				select.deselectByVisibleText(value);
			}else if (type.equalsIgnoreCase("Index")) {
				select.deselectByIndex(Integer.parseInt(value));//Convent Integer into String by using parseInt
			}else if(type.equalsIgnoreCase("Value")) {
				select.deselectByValue(value);
			}
				
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING VALUE DESELECTION");
		}
	}
//IsMULTIPLE()
	protected static void isMultiple(WebElement element) {
		try {
			Select select =new Select(element);
			boolean multiple = select.isMultiple();
			System.out.println("Is Multiple Option Selected(true/false) :"+ multiple);
		}catch (Exception e) {
			Assert.fail("ERROR : OCCURED DURING MULTIPLE CHECK");
		}
	}
//FIRST SELECTED OPTION 
	protected static void firstSelectedOption(WebElement element) {
		try {
			Select select=new Select(element);
			WebElement firstOption = select.getFirstSelectedOption();
			System.out.println("First selected option: "+firstOption.getText());
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING FIRST OPTION FETCH");
		}
	}
//ALL SELECTED OPTIONS METHOD
	protected static void allSelectedOptions(WebElement element) {
		try {
			
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ALL SELECTED OPTIONS FETCH ");
		}
	}
//IS ENABLED
	protected static void toCheckEnabled(WebElement element) {
		try {
			boolean status=element.isEnabled();
			System.out.println("Is Element Enabled: "+ status);
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ELEMENT ENABLE CHECK");
		}
	}
//IS DISPLAYED
	protected static void toCheckDisplayed(WebElement element) {
		try {
			boolean status= element.isDisplayed();
			System.out.println("Is Element Displayed"+status);
		}catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ELEMENT SELECTED CHECK");
		}
	}
//	Frames Handling
	protected static void switchToFrame(WebElement frameElement,String type, String value) {
		try {
			if (type.equalsIgnoreCase("index")) {
				driver.switchTo().frame(Integer.parseInt(value));
			}else if (type.equalsIgnoreCase("name")) {
				driver.switchTo().frame(value);
			}else if (type.equalsIgnoreCase("Id")) {
				driver.switchTo().frame(value);
			}else if (type.equalsIgnoreCase("element")) {
				frameElement= driver.findElement(By.xpath(value));
			}
			}catch (Exception e) {
				Assert.fail("ERROR: OCCURED DURING FRAME SWITCH");
			}
	}
//Switch to DEFAULT CONTENT();
	protected static void switchToDefaultContent() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING FRAME EXIT!!");
		}
	}
// ALERT HANDLING();
	protected static void handleAlert(String action, String gettext) {
		try {
			if (action.equalsIgnoreCase("accept")) {
				driver.switchTo().alert().accept();
			}else if(action.equalsIgnoreCase("Dismiss")) {
				driver.switchTo().alert().dismiss();
			}else if(action.equalsIgnoreCase("gettext")) {
				gettext=driver.switchTo().alert().getText();
			}else if(action.equalsIgnoreCase("sendkeys")) {
				driver.switchTo().alert().sendKeys(gettext);
			}
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING ALERT HANDLING");
		}
	}
//WAIT METHODS(EXPLICIT WAIT, IMPLICIT WAIT)
	protected static void explicitWait(WebElement element, int seconds) {
		try {
			WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(seconds));
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
		Assert.fail("ERROR: OCCURED DURING EXPLICT WAIT");
		}
	}
	protected static void implicitWait(int seconds) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		} catch (Exception e) {
			Assert.fail("ERROR: OCCURED DURING IMPLICT WAIT");
		}
	}
// QUIT BROWSER()	
	protected static void browserTermination() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATION");
		}
		
	}
	protected static void getText(WebElement element) {
		try {
			String text = element.getText();
			System.out.println(text);
		} catch (Exception e) {
			Assert.fail("TEXTERROR: OCCURED DURING GETTING TEXT");
		}

	}
}
