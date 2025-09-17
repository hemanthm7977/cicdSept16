package hemanth.Selenium.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import hemanth.Selenium.AbstractComponents.AbstractComponent;

public class ConfirmationPage extends AbstractComponent {

	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;

	}

	@FindBy(css = ".hero-primary")
	WebElement confirmationMessage;

	public String verifyConfirmationMessage() {
		String confirmMessage = confirmationMessage.getText();
		return confirmMessage;
	}

}
