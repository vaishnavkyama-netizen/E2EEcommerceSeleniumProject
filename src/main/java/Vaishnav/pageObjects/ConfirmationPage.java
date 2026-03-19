package Vaishnav.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Vaishnav.AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{

		WebDriver driver;
		public ConfirmationPage(WebDriver driver) {
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}

		By confirmationMessage = By.cssSelector("tbody tr td h1");
		//WebElement confirmationMessage;
		

		public String getconfirmationPage() throws InterruptedException {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage));
			return driver.findElement(confirmationMessage).getText();
		}
		
	}


