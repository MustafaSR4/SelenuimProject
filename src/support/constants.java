package support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public interface constants {
	public static WebDriver driver =new ChromeDriver();
    public static String baseUrl = "https://automationexercise.com/";
    public static String loginEmail = "test1234567$1@gmail.com";
	public static String loginPassword = "tets123";

}
