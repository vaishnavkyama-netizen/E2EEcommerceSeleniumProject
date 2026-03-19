package Vaishnav07.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Vaishnav.TestComponents.BaseTest;
import Vaishnav.pageObjects.CartPage;
import Vaishnav.pageObjects.CheckOutPage;
import Vaishnav.pageObjects.ConfirmationPage;
import Vaishnav.pageObjects.LandingPage;
import Vaishnav.pageObjects.OrderPage;
import Vaishnav.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
 String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups= {"Purchase"})
public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		
		//LandingPage landingPage =  launchApplication();
	    
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		List<WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartpage = productCatalogue.goToCartPage();
		
		
		Boolean match = cartpage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage  = cartpage.goToCheckOut();
		checkOutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		
		
		String message = confirmationPage.getconfirmationPage();
		Assert.assertTrue(message.equalsIgnoreCase("Thankyou for the order."));
		
	}
	
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryPage() throws InterruptedException
	{
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("vaishnav2@gmail.com", "Vaishnav2");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
		
		
	}

	
	@DataProvider
	public Object[][] getData() throws IOException
	
	
	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "vaishnav2@gmail.com");
//		map.put("password", "Vaishnav2");
//		map.put("productName", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "karthik85@gmail.com");
//		map1.put("password", "Karthik85");
//		map1.put("productName", "ADIDAS ORIGINAL");
		
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+ "//src//test//java//Vaishnav//Data//PurchaseOrder.json");
		return new Object[] [] {{data.get(0)},{data.get(1)}};
		
		//return new Object[] [] {{"vaishnav2@gmail.com", "Vaishnav2","ZARA COAT 3"},{"karthik85@gmail.com","Karthik85","ADIDAS ORIGINAL"}};
	}
}
