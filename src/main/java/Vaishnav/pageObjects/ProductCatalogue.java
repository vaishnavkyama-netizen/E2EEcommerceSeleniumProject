package Vaishnav.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Vaishnav.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = "ng-animating")
	WebElement spinner;

	@FindBy(css = "[routerlink*= 'cart']")
	WebElement cartPage;

	@FindBy(css = ".card-body button:last-of-type")
	WebElement prod;

	By productsBy = By.cssSelector(".mb-3");
	//By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector(".toast-container");

	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;

	}

	public WebElement getProductByName(String productName) {
		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("h5 b")).getText().equals(productName)).findFirst()
				.orElse(null);
		return prod;

	}

	public void addProductToCart(String productName) throws InterruptedException {
		Thread.sleep(3000);
		WebElement prod = getProductByName(productName);
		WebElement addToCartBtn = prod.findElement(By.cssSelector(".card-body button:last-of-type"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartBtn);
		//prod.click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
	}

	//public void addingToCart() {
		//WebElement addToCart = proddd;
		//((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCart);
		//cartPage.click();

	}

