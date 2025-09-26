package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponentsClass;

public class OrderConfirmationPage extends AbstractComponentsClass {
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[contains(text(), 'Congratulations')]")
	WebElement confirmElement;
	
	
	
	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver =driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}
	
	public String orderConfirmation()
	{
		
		String Text = confirmElement.getText();
		System.out.println(Text);
		return Text;
	}
	

}
