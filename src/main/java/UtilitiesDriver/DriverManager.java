package UtilitiesDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverManager {
	static WebDriver driver;

	public static WebDriver driverSetup() {

		// Automatically driversetup
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		return driver;

	}

}
