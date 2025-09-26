package utility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	@BeforeMethod
	public void setup(){
		
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		
		
		// Block ads and popups
				options.addArguments("--disable-extensions");
				options.addArguments("--disable-plugins");
				options.addArguments("--disable-images");
				//options.addArguments("--disable-javascript"); // Only if your app doesn't need JS
				options.addArguments("--block-new-web-contents");
				// Block ad domains
				options.addArguments("--host-rules=MAP *.googlesyndication.com 127.0.0.1");
				options.addArguments("--host-rules=MAP *.googleadservices.com 127.0.0.1");
				options.addArguments("--host-rules=MAP *.doubleclick.net 127.0.0.1");

		driver = new ChromeDriver(options);
		wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		driver.manage().window().maximize();
		 

	}
	
	
	public void setupGlobalAdBlocking() {
	    ((JavascriptExecutor) driver).executeScript(
	        "var style = document.createElement('style');" +
	        "style.innerHTML = 'iframe[id*=\"aswift\"] { display: none !important; }';" +
	        "document.head.appendChild(style);"
	    );
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
		driver.quit();
	}
	
	}

}

