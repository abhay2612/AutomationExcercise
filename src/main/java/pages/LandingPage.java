package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponentsClass;

public class LandingPage extends AbstractComponentsClass {

	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;//initialization
		PageFactory.initElements(driver, this);	
	}
	
	public void goTo()
	{
		driver.get("https://www.automationexercise.com/");
		
	}
	
	public HomePage navigateToLogin() {
		driver.findElement(By.cssSelector("a[href='/login']")).click(); // clicking on login or SignUp option
		return new HomePage(driver);
	}
	
}
