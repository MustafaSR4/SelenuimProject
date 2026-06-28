package PageObjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import support.constants;

public class Actions implements constants {

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	public void visitHomePage() {
		driver.get(baseUrl);
	}

	public void loginToAccountPrecondition() {

		driver.get(baseUrl + "login");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-qa='login-email']")))
				.sendKeys(loginEmail);

		driver.findElement(By.cssSelector("[data-qa='login-password']")).sendKeys(loginPassword);

		driver.findElement(By.cssSelector("[data-qa='login-button']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href='/logout']")));
	}

	public void clickRandomProduct() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items")));

		List<WebElement> allProducts = driver.findElements(By.cssSelector("a[href^='/product_details/']"));

		List<WebElement> visibleProducts = new ArrayList<WebElement>();

		for (WebElement product : allProducts) {
			if (product.isDisplayed()) {
				visibleProducts.add(product);
			}
		}

		Random random = new Random();
		int randomIndex = random.nextInt(visibleProducts.size());

		visibleProducts.get(randomIndex).click();
	}

	public void updateQuantityToTwo() {

		WebElement quantityInput = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("quantity"))
		);

		quantityInput.clear();
		quantityInput.sendKeys("2");
	}

	public void clickAddToCart() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.cart"))).click();
	}

	public void clickViewCartFromModal() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("p.text-center a[href='/view_cart']"))).click();
	}

	public void clickProceedToCheckout() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.check_out"))).click();
	}

	public void clickPlaceOrder() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/payment']"))).click();
	}

	public void completePaymentFlow() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-qa='name-on-card']")))
				.sendKeys("Mustafa Alayasa");

		driver.findElement(By.cssSelector("[data-qa='card-number']")).sendKeys("123456789");
		driver.findElement(By.cssSelector("[data-qa='cvc']")).sendKeys("100");
		driver.findElement(By.cssSelector("[data-qa='expiry-month']")).sendKeys("12");
		driver.findElement(By.cssSelector("[data-qa='expiry-year']")).sendKeys("2028");

		driver.findElement(By.cssSelector("[data-qa='pay-button']")).click();
	}

	public String getOrderConfirmationMessage() {

		WebElement message = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//*[contains(text(),'Congratulations! Your order has been confirmed!')]")
				)
		);

		return message.getText().trim();
	}
}