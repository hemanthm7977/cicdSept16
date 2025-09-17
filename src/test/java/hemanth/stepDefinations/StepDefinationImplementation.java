package hemanth.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import hemanth.Selenium.FrameworkDesign.TestComponents.BaseTest;
import hemanth.Selenium.PageObjects.CartPage;
import hemanth.Selenium.PageObjects.CheckOutPage;
import hemanth.Selenium.PageObjects.ConfirmationPage;
import hemanth.Selenium.PageObjects.LandingPage;
import hemanth.Selenium.PageObjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationImplementation extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public CheckOutPage checkoutPage;
	public ConfirmationPage confirmationPage;

	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^Logged in with username (.+) and password (.+)$")
	public void Logged_in_with_username_and_password(String userName, String password) {
		productCatalogue = landingPage.loginApplication(userName, password);

	}

	@When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productName) throws InterruptedException {

		// productCatalogue = new ProductCatalogue(driver);

		List<WebElement> products = productCatalogue.getProductList();

		productCatalogue.addProductToCart(productName);

	}

	@And("^Checkout (.+) and submit the order$")
	public void And_Checkout_and_submit_the_order(String productName) {
		cartPage = productCatalogue.goToCartSection();

		Boolean resultMatch = cartPage.verifyProductDisplay(productName);

		Assert.assertTrue(resultMatch);

		checkoutPage = cartPage.goToCheckOut();

		checkoutPage.selectCountry("India");
		confirmationPage = checkoutPage.submitOrder();
	}

	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmationPage(String string) {

		String confirmMessage = confirmationPage.verifyConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		System.out.println(confirmMessage);
		System.out.println("submitOrder");

	}

}
