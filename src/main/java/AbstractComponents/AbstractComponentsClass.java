package AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponentsClass {
	WebDriver driver;
	
	public AbstractComponentsClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver= driver;
	}

	public void waitForElementToAppear() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aswift_1")));

	}

}
