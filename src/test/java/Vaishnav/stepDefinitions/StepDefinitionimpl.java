package Vaishnav.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Vaishnav.TestComponents.BaseTest;
import Vaishnav.pageObjects.CartPage;
import Vaishnav.pageObjects.CheckOutPage;
import Vaishnav.pageObjects.ConfirmationPage;
import Vaishnav.pageObjects.LandingPage;
import Vaishnav.pageObjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionimpl extends BaseTest {
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
		
	}
	
	@Given ("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		 productCatalogue = landingPage.loginApplication(username, password);
		
		
	}
	
	@When ("^I add product (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement>products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		
		
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) throws InterruptedException
	{
CartPage cartpage = productCatalogue.goToCartPage();
		
		
		Boolean match = cartpage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage  = cartpage.goToCheckOut();
		checkOutPage.selectCountry("India");
		confirmationPage = checkOutPage.submitOrder();
	}
	
	//"THANK YOU FOR THE ORDER." message is displayed on ConfirmationPage
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationpage(String string) throws InterruptedException
	{
		String message = confirmationPage.getconfirmationPage();
		Assert.assertTrue(message.equalsIgnoreCase(string));
		driver.close();
		
	}
	
	@Then("{string} message is displayed")
	public void something_message_is_displayed(String string)
	{
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
		driver.close();
		
			}
}
