package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import AbstractComponents.AbstractComponentsClass;

public class ProductCatalogue extends AbstractComponentsClass {
	
WebDriver driver;
WebDriverWait wait;

	
	
	
	private By productOneLink = By.cssSelector("a[href='/product_details/1']");
    private By productTwoLink = By.cssSelector("a[href='/product_details/29']");
    private By addToCartButton = By.cssSelector("button[class='btn btn-default cart']");
    private By modalContent = By.cssSelector(".modal-content");
    private By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private By viewCartLink = By.xpath("//u[normalize-space()='View Cart']");
    private By homeIcon = By.xpath("//i[@class='fa fa-home']");
    private By cart = By.xpath("//a[contains(., 'Cart')]");
    private By checkout = By.cssSelector(".btn.btn-default.check_out");
    private By comment = By.xpath("//textarea[@name='message']");
    private By placeOrder = By.xpath("//a[@href='/payment']");

    
    public ProductCatalogue(WebDriver driver) {
        super(driver);
        // initialization
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void addProductOneToCart() {
        try {
            // 1. Wait for ad iframe to be invisible
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aswift_1")));

            // 2. Wait for product link to be clickable
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(productOneLink));

            // 3. Click with fallback for intercepted clicks
            try {
                link.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
            }

            // 4. Add to cart
            driver.findElement(addToCartButton).click();

            // 5. Wait for modal to appear and continue shopping
            wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
            WebElement continueShopping = driver.findElement(continueShoppingButton);
            continueShopping.click();

        } catch (Exception e) {
            System.out.println("Error adding product one to cart: " + e.getMessage());
            throw e;
        }
    }

    public void addProductTwoToCart() {
        try {
            
     
            // Wait for product two link and click
            WebElement productTwo = wait.until(ExpectedConditions.elementToBeClickable(productTwoLink));
            productTwo.click();

            // Add to cart
            driver.findElement(addToCartButton).click();

            // Wait for modal and view cart
            wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
            driver.findElement(viewCartLink).click();

        } catch (Exception e) {
            System.out.println("Error adding product two to cart: " + e.getMessage());
            throw e;
        }
    }
    
    public void goToHome() {
        WebElement home = driver.findElement(homeIcon);
        home.click();
    }

    public void addMultipleProductsToCart() {
        // Add first product
        addProductOneToCart();
        goToHome();
        // Add second product
        addProductTwoToCart();
        
        System.out.println("Multiple products added to cart successfully");
    }
    
    public void addProductToCart(int productId) {
        try {
            String productLink = "a[href='/product_details/" + productId + "']";
            
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aswift_1")));
            
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(productLink)));
            
            try {
                link.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
            }
            
            driver.findElement(addToCartButton).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(modalContent));
            
            WebElement continueShopping = driver.findElement(continueShoppingButton);
            continueShopping.click();
            
        } catch (Exception e) {
            System.out.println("Error adding product " + productId + " to cart: " + e.getMessage());
            throw e;
        }
    }
    
    
	
	
	
	
	//WebElement comment = driver.findElement(By.xpath("//textarea[@name='message']"));
	//comment.sendKeys("Deliver the product between 9 AM to 6 PM");
	
	

	public void proceedToCheckout(String message) {
		// TODO Auto-generated method stub
		driver.findElement(cart).click();
    	driver.findElement(checkout).click();
    	driver.findElement(comment).sendKeys(message);
    	driver.findElement(placeOrder).click();
	}

}
