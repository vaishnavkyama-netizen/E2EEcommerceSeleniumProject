package Vaishnav07.tests;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Vaishnav.pageObjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String name = "ZARA COAT 3";
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("vaishnav2@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Vaishnav2");
		driver.findElement(By.id("login")).click();
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List <WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product-> product.findElement(By.cssSelector("b")).getText().equals(name)).findFirst().orElse(null);	
		WebElement addToCart = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCart);
		driver.findElement(By.cssSelector("[routerlink*= 'cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		
		
		driver.findElement(By.cssSelector("button[routerlink*= 'cart']")).click();
		List<WebElement> cartproduct = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean flag = cartproduct.stream().anyMatch(a-> a.getText().equalsIgnoreCase(name));
		Assert.assertTrue(flag);
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.cssSelector(".form-group")).click();
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector(".form-group")), "india").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[contains(@class, 'ta-item')][2]")).click();
		driver.findElement(By.cssSelector(".btnn")).click();
		
		
		String message = driver.findElement(By.cssSelector("h1")).getText();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		driver.close();

	}

}
