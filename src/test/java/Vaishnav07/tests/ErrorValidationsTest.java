package Vaishnav07.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Vaishnav.TestComponents.BaseTest;
import Vaishnav.TestComponents.Retry;
import Vaishnav.pageObjects.CartPage;
import Vaishnav.pageObjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class )
public void loginErrorValidation() throws InterruptedException, IOException {
		String productName = "ZARA COAT 3";
		//LandingPage landingPage =  launchApplication();
	    
		landingPage.loginApplication("vaishnav21@gmail.com", "Vaishnav2");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		
		
	}

	@Test
	public void productErrorValidation() throws InterruptedException, IOException {
			String productName = "ZARA COAT 3";
			///LandingPage landingPage =  launchApplication();
		    
			ProductCatalogue productCatalogue = landingPage.loginApplication("vaishnav2@gmail.com", "Vaishnav2");
			List<WebElement>products = productCatalogue.getProductList();
			productCatalogue.addProductToCart(productName);
			CartPage cartpage = productCatalogue.goToCartPage();
			
			Boolean match = cartpage.VerifyProductDisplay("ZARA COAT 34");
			Assert.assertFalse(match);
			
		}
}
// 1.Two Error Validations are confirmed here updatesss