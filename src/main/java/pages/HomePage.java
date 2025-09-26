package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import AbstractComponents.AbstractComponentsClass;
public class HomePage extends AbstractComponentsClass {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		super(driver);
		//initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	//PageFactory Design Pattern used
	@FindBy(css="input[data-qa='login-email']")
	WebElement userEmail;
	
	@FindBy(css="input[data-qa='login-password']")
	WebElement passwordEle;
	
	@FindBy(css="button[data-qa='login-button']")
	WebElement login;
	
	//p[normalize-space()='Your email or password is incorrect!']
	@FindBy(xpath="//p[normalize-space()='Your email or password is incorrect!']")
	WebElement errorMessageElement;
	
	
	public ProductCatalogue loginApplication(String email, String password)
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		login.click();
		
		return new ProductCatalogue(driver);

	}
	
	public void goTo()
	{
		driver.get("https://www.automationexercise.com/");
		driver.findElement(By.cssSelector("a[href='/login']")).click(); // clicking on login or SignUp option
	}
	
	
	public String getErrorMessage() {
		 return errorMessageElement.getText();
	}
	
	
}
