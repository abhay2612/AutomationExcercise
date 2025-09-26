package pages;


import java.time.Duration;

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


public class AutomationStandalone {

	@Test
	public void placeOrder() throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();

		/*ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-popup-blocking");
		opt.addArguments("--incognito");
		opt.addExtensions(new File("/Users/abhay/eclipse-workspace/Indigo-project/Extensions/AdBlock.crx"));
		*/
		
		ChromeOptions options = new ChromeOptions();
		// Block ads and popups
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-plugins");
		options.addArguments("--disable-images");
		options.addArguments("--disable-javascript"); // Only if your app doesn't need JS
		options.addArguments("--block-new-web-contents");
		// Block ad domains
		options.addArguments("--host-rules=MAP *.googlesyndication.com 127.0.0.1");
		options.addArguments("--host-rules=MAP *.googleadservices.com 127.0.0.1");
		options.addArguments("--host-rules=MAP *.doubleclick.net 127.0.0.1");

		WebDriver driver = new ChromeDriver(options);
		
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.navigate().to("https://www.automationexercise.com/");
		driver.manage().window().maximize();
		
		/*JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
		  "document.querySelectorAll('[id^=\"aswift_\"]').forEach(e => e.remove());" +
		  "return true;"
		);*/
		
		driver.findElement(By.cssSelector("a[href='/login']")).click(); // clicking on login or SignUp option
		
		driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys("abcd04@gmail.com");//enter an email address
		driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("Abhay1234"); //enter password
		driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();  // click on Login button to proceed
		//Thread.sleep(4000);

		// 1. hide ad iframe or wait invisibility
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aswift_1")));

		// 2. locate link
		WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/product_details/1']")));

		// 3. scroll into view
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);

		// 4. attempt click with fallback
		try {
		    link.click();
		} catch (ElementClickInterceptedException e) {
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
		}
		
		//driver.findElement(By.cssSelector("a[href='/product_details/1']")).click();
		
		driver.findElement(By.cssSelector("button[class='btn btn-default cart']")).click();

		//wait for modal to Appear or visible
		WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
		
		WebElement continueShopping = driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]"));
		continueShopping.click();
		
		
		//Going back to the Home Page
		WebElement home = driver.findElement(By.xpath("//i[@class='fa fa-home']"));
		home.click();
		
		// Adding one more product 
		WebElement producttwo = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/product_details/29']")));

		//WebElement product two = driver.findElement(By.cssSelector("a[href='/product_details/29']"));
		producttwo.click();
		driver.findElement(By.cssSelector("button[class='btn btn-default cart']")).click();
		
         
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
		driver.findElement(By.xpath("//u[normalize-space()='View Cart']")).click();
		WebElement homeagain = driver.findElement(By.xpath("//i[@class='fa fa-home']"));
		homeagain.click();
		
		WebElement cart = driver.findElement(By.xpath("//a[contains(., 'Cart')]"));
		cart.click();
		Thread.sleep(2000);
		
		WebElement checkout = driver.findElement(By.cssSelector(".btn.btn-default.check_out"));
		checkout.click();
		
		WebElement comment = driver.findElement(By.xpath("//textarea[@name='message']"));
		comment.sendKeys("Deliver the product between 9 AM to 6 PM");
		
		
		WebElement placeOrder = driver.findElement(By.xpath("//a[@href='/payment']"));
		placeOrder.click();
		
		//here we are adding the card details to make the payment and placed the order.
		WebElement nameonCard = driver.findElement(By.xpath("//input[@name='name_on_card']"));
		nameonCard.sendKeys("Abhay Parihar");
		WebElement cardNumber = driver.findElement(By.xpath("//input[@name='card_number']"));
		cardNumber.sendKeys("9977880022334455");
		//card number: 9977880022334455
		
		WebElement cvv=driver.findElement(By.xpath("//input[@name='cvc']"));
		cvv.sendKeys("356");
		
		WebElement monthExp = driver.findElement(By.xpath("//input[@name='expiry_month']"));
		monthExp.sendKeys("10");
		
		WebElement yearExp = driver.findElement(By.xpath("//input[@name='expiry_year']"));
		yearExp.sendKeys("2030");
		
		WebElement confirmOrder = driver.findElement(By.xpath("//button[@id='submit']"));
		confirmOrder.click();
		
		WebElement confirmElemet =driver.findElement(By.xpath("//*[contains(text(), 'Congratulations')]"));
		String text = confirmElemet.getText();
		System.out.println(text);
		
		System.out.println("Order has been placed successfully. Keep Shopping, Thank You");
		
		
		//driver.close();

		
	}
}
