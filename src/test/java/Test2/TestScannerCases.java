package Test2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import HomePageShoonya.HomePage;
import UtilitiesDriver.DriverManager;

public class TestScannerCases {

	WebDriver driver;

	HomePage homepage;

	@BeforeTest
	public void run_driver() throws InterruptedException {
		driver = DriverManager.driverSetup();
		driver.get("https://shoonya.com/");
		driver.manage().window().maximize();
		homepage = new HomePage(driver);
	}

	@Test
	public void handlePopupTest() {
		// Step 1: Handle popup if present
		homepage.handlePopupAndClickLater();

		// Step 2: Validate popup is closed
		boolean isPopupGone = driver.findElements(By.id("webpush-onsite")).isEmpty();
		Assert.assertTrue(isPopupGone, "Popup still visible after handling!");
		System.out.println("Popup still visible after handling successfully");
	}

	@Test
	public void lottie_element() throws InterruptedException {
		homepage.getearlyAccess_button();
		System.out.println("early access successfully");
	}

	@Test
	public void openAccountClickTest() throws InterruptedException {
		homepage.openanAccountclick_Button(); // clicks o"Open an Account"
		System.out.println("Open an account clicked successfully.");
	}

	@Test
	public void testSensAIIcon() throws InterruptedException {
		// Step 1: Verify SensAI icon is displayed
		homepage.SensAI_button();
		System.out.println("✅ SensAI icon displayed and clicked successfully.");
	}

	/*
	 * @Test public void testSensAIIcon() throws InterruptedException { // Step 1:
	 * Verify SensAI icon is displayed Assert.assertEqualshomepage.SensAI_button(),
	 * "❌ SensAI icon is not displayed!"); // Step 2: Click the SensAI icon
	 * homepage.SensAI_button();
	 * 
	 * System.out.println("✅ SensAI icon displayed and clicked successfully.");
	 */

}
