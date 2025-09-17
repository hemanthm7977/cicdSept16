package hemanth.Selenium.FrameworkDesign.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import hemanth.Selenium.FrameworkDesign.TestComponents.BaseTest;
import hemanth.Selenium.PageObjects.CartPage;
import hemanth.Selenium.PageObjects.CheckOutPage;
import hemanth.Selenium.PageObjects.ConfirmationPage;
import hemanth.Selenium.PageObjects.OrderPage;
import hemanth.Selenium.PageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = "PurchaseOrder")
	public void submitOrder(HashMap<String, String> input) throws IOException {
		// TODO Auto-generated method stub

		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("emailID"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));

		CartPage cartPage = productCatalogue.goToCartSection();

		Boolean resultMatch = cartPage.verifyProductDisplay(input.get("productName"));

		Assert.assertTrue(resultMatch);

		CheckOutPage checkoutPage = cartPage.goToCheckOut();

		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();

		String confirmMessage = confirmationPage.verifyConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		System.out.println(confirmMessage);
		System.out.println("submitOrder");

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.loginApplication("hemanthrahul@gmail.com", "Hemanth12*");
		OrderPage orderPage = productCatalogue.goToOrderPage();
		Boolean resultMatch1 = orderPage.verifyOrderDisplay(productName);
		Assert.assertTrue(resultMatch1);

		System.out.println("OrderHistoryTest");
	}



	@DataProvider
	public Object[][] getData() throws IOException {

		/*
		 * HashMap<String, String> map = new HashMap<String, String>();
		 * map.put("emailID", "hemanthrahul@gmail.com"); map.put("password",
		 * "Hemanth12*"); map.put("productName", "ZARA COAT 3");
		 * 
		 * HashMap<String, String> map1 = new HashMap<String, String>();
		 * map1.put("emailID", "hemanthm797@gmail.com"); map1.put("password",
		 * "Hemanth12*"); map1.put("productName", "ZARA COAT 3");
		 * 
		 */

		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")
				+ "\\src\\test\\java\\hemanth\\Selenium\\FrameworkDesign\\data\\PurchaseOrder.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}
