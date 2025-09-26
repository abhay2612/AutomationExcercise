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
import pages.OrderConfirmationPage;
import pages.PaymentDetails;
import pages.ProductCatalogue;
import utility.BaseTest;


public class MainClass extends BaseTest{

	@Test
	public void placeOrder() throws InterruptedException {
	
			
		setupGlobalAdBlocking();
		// Navigating to --> LandingPage
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		
		// Move to --> HomePage
		HomePage homepage = landingPage.navigateToLogin();

		// Login → navigates to product catalog
		ProductCatalogue productCatalogue  = homepage.loginApplication("abcd04@gmail.com", "Abhay1234");
        
		// Add products and proceed
		productCatalogue.addMultipleProductsToCart();
		productCatalogue.goToHome();
		productCatalogue.proceedToCheckout("Deliver the product between 9 AM to 6 PM");
				
		//Fill Payment Details
		PaymentDetails  paymentDetails = new PaymentDetails(driver);
		paymentDetails.addCardDetails("Abhay Parihar","9977880022334455","356","10","2030");
		
		OrderConfirmationPage ordeconfirmPage= new OrderConfirmationPage(driver);
		String Text= (String) ordeconfirmPage.orderConfirmation();
		Assert.assertTrue(Text.equalsIgnoreCase("Congratulations! Your order has been confirmed!"));
		System.out.println("Order has been placed successfully. Keep Shopping, Thank You");
		
		
		//driver.close();

		
	}
}
