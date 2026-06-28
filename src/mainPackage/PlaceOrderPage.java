package mainPackage;

import java.time.Duration;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import PageObjects.Assertions;
import support.constants;

public class PlaceOrderPage extends Assertions implements constants {

	@BeforeSuite
	public void Setup() {

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@Test(description = "Validate that the user can complete the order payment flow")
	public void PlaceOrderFunctionality() {

		loginToAccountPrecondition();

		visitHomePage();

		clickRandomProduct();

		updateQuantityToTwo();

		clickAddToCart();

		clickViewCartFromModal();

		clickProceedToCheckout();

		clickPlaceOrder();

		completePaymentFlow();

		assertOrderConfirmationMessage();
	}

	@AfterSuite
	public void AfterTest() {

//		driver.quit();
	}
}