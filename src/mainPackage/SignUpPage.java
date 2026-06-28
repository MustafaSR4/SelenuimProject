//package mainPackage;
//
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//import PageObjects.Actions;
//import support.constants;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.AfterSuite;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeSuite;
//
//
////how to run -> run as on Class name and choose TestNg Test
//public class SignUpPage extends Actions implements constants {
//	
//	
//	
//	//like before in cypress
//	@BeforeSuite
//	public void Setup() {
//		
//	}
//	//enabled =false to not run this test case i put it in the Test() method
//	@Test(description = "Validate that the user can sign up") 
//	public void SignUpFunctionality() {
//		//driver .get == visit in cypress
//		visitWebsite();
//		
//		
//		
//		//By.classname
//		//findElement one element
//		//findElemnts more than one element
//		//if i want 2 pr more elements i use cssSelector and use dot or # for ids
//		
//		//driver.findElement(By.id("search"));
//		//By.linkText for links like contains text in cypress
//		//By.xpath("") by copying the xpath from inspect element
//		//By.fulPath("") by copying the fullpath from inspect element
//		typeUserName("Mustafa");
//		
//		String email=generateRandomEmail();
//		typeEmail(email);
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-qa='signup-button']"))).click();
////		driver .findElement(By.id("id_gender1")).click();
//		driver.findElement(By.cssSelector("label[for='id_gender1']")).click();
//		driver .findElement(By.id("password")).sendKeys("123456");
//		driver .findElement(By.id("first_name")).sendKeys("mustafa");
//		driver .findElement(By.id("last_name")).sendKeys("alayasa");
//		driver .findElement(By.id("address1")).sendKeys("Palestine");
//		//to select from dropdown i use Select class
//		WebElement menu=driver.findElement(By.name("country"));
//		Select dropdown = new Select(menu);
//		dropdown.selectByVisibleText("United States");
//		driver .findElement(By.id("state")).sendKeys("Ramallah");
//		driver .findElement(By.id("city")).sendKeys("tireh");
//		driver .findElement(By.id("zipcode")).sendKeys("12345");
//		driver .findElement(By.id("mobile_number")).sendKeys("0599999999");
//		driver.findElement(By.cssSelector("[data-qa='create-account']")).click();
//		//assertEquals (expected, actual,Text if the test dailed) in selenium
//		//static wait 
//		//Thread.sleep(5000);
//		
//		//dynamic wait (implicit and explicit wait)
//		//explicit wait
//		//WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
//		//implicit wait
//		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		
//		WebElement accountCreatedMessage = wait.until(
//		    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-qa='account-created']"))
//		);
//
//		Assert.assertEquals(
//		    accountCreatedMessage.getText().trim(),
//		    "ACCOUNT CREATED!",
//		    "Account creation failed"
//		);//		Assert.assertTrue(driver.findElement(By.cssSelector("[data-qa='account-created']")).isDisplayed());
//
//	}
////	@Test()
////	public void SignUpFunctionality2() {
////		
////	}
////	@Test()
////	public void SignUpFunctionality3() {
////		
////	}
////	@Test()
////	public void SignUpFunctionality4() {
////		
////	}
//	
//	
//	//like after in cypress
//	@AfterSuite
//	public void AfterTest() {
////		driver.close();
//		
//	}
//
//}
