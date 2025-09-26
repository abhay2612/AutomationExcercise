package tests;

import java.io.File;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.HomePage;
import pages.LandingPage;
import pages.PaymentDetails;
import pages.ProductCatalogue;
import utility.BaseTest;


public class ErrorValidation extends BaseTest{

	@Test
	public void placeOrder() throws InterruptedException {
		
		setupGlobalAdBlocking();
		// Navigating to --> LandingPage
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		
		// Move to --> HomePage
		HomePage homepage = landingPage.navigateToLogin();

		// Login → navigates to product catalog
		homepage.loginApplication("abcd04@gmail.com", "Abhay10234"); //Giving incorrect login details to get error message
		homepage.getErrorMessage();	
		Assert.assertEquals("Your email or password is incorrect!",homepage.getErrorMessage());
		//driver.close();

		
	}
}
