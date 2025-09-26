package pages;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponentsClass;

public class PaymentDetails extends AbstractComponentsClass{
	
	WebDriver driver;
	
	
	@FindBy(xpath="//input[@name='name_on_card']")
	WebElement nameonCard;
	
	@FindBy(xpath="//input[@name='card_number']")
	WebElement cardNumber;
	
	@FindBy(xpath="//input[@name='cvc']")
	WebElement cvv;
	
	@FindBy(xpath="//input[@name='expiry_month']")
	WebElement monthExp;
	
	@FindBy(xpath="//input[@name='expiry_year']")
	WebElement yearExp;
	
	@FindBy(xpath="//button[@id='submit']")
	WebElement confirmOrder;
	
	public PaymentDetails( WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
	public OrderConfirmationPage addCardDetails(String nameOnCardInput, String cardNumberInput, String cvvInput,
		String monthExpInput, String yearExpInput ) 
	{
		nameonCard.sendKeys(nameOnCardInput);
		cardNumber.sendKeys(cardNumberInput);
		cvv.sendKeys(cvvInput);
		monthExp.sendKeys(monthExpInput);
		yearExp.sendKeys(yearExpInput);
		
		//ad blocking before submit order
		try {
		    ((JavascriptExecutor) driver).executeScript(
		        "var ads = document.querySelectorAll('iframe[id*=\"aswift\"]');" +
		        "for(var i = 0; i < ads.length; i++) ads[i].style.display = 'none';"
		    );
		    Thread.sleep(1000);
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmOrder);
		} catch (Exception e) {
		    confirmOrder.click(); // Fallback to regular click
		}
		
		
		return new OrderConfirmationPage(driver);
		
		
		
	}

}
