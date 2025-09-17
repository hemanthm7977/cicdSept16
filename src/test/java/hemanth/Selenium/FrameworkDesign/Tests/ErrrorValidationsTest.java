package hemanth.Selenium.FrameworkDesign.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import hemanth.Selenium.FrameworkDesign.TestComponents.BaseTest;
import hemanth.Selenium.PageObjects.CartPage;
import hemanth.Selenium.PageObjects.CheckOutPage;
import hemanth.Selenium.PageObjects.ConfirmationPage;
import hemanth.Selenium.PageObjects.ProductCatalogue;

public class ErrrorValidationsTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(groups = { "errorHandling" }, retryAnalyzer = hemanth.Selenium.FrameworkDesign.TestComponents.Retry.class)
	public void ErrorLoginValidation() throws IOException {
		// TODO Auto-generated method stub

		ProductCatalogue productCatalogue = landingPage.loginApplication("hemanthrahul@gmail.com", "Hemanth12");
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrec email or password.");
		System.out.println(landingPage.getErrorMessage());
		System.out.println("ErrorLoginValidation");

	}

	@Test
	public void ProductErrorValidation() throws IOException {
		// TODO Auto-generated method stub

		ProductCatalogue productCatalogue = landingPage.loginApplication("hemanthrahul@gmail.com", "Hemanth12*");

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);

		CartPage cartPage = productCatalogue.goToCartSection();

		Boolean resultMatch2 = cartPage.verifyProductDisplay("ZARA COAT 3");

		Assert.assertTrue(resultMatch2);
		System.out.println("ProductErrorValidation");

	}

}
