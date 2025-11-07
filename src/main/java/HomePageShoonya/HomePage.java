package HomePageShoonya;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class HomePage {

	WebDriver driver;
	// Locators
	By openanAccount_button = By.xpath("//button[text()='Open an Account']");
	By iframe_popup = By.id("webpush-onsite"); // replace with actual iframe ID if different
	By IllDoThisLater_Button = By.cssSelector("button#deny.button.close");
	HomePage homepage;
	By lottie_element = By.xpath("//button//svg//path\r\n");

	By SensAI_button = By.xpath("//img[contains(@src, 'sensai-light.svg')]");

	public HomePage(WebDriver driver) {
		this.driver = driver;
	}

	public void handlePopupAndClickLater() {
		try {
			// Switch to popup iframe
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(iframe_popup));

			// Wait for the button inside iframe(using Explicit wait)
			WebElement laterButton = wait.until(ExpectedConditions.elementToBeClickable(IllDoThisLater_Button));
			laterButton.click();

			System.out.println("Popup handled and 'I'll do this later' clicked!");
			// stem.out.printlnI("press Allow button successfully");

			// Switch back to main content
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			System.out.println("Popup not present or already dismissed.");
		}

	}

	public void openanAccountclick_Button() throws InterruptedException {
		driver.findElement(openanAccount_button).click();
		System.out.println("openanAccount button clicked successfully.");
	}

	public void getearlyAccess_button() throws InterruptedException {
		driver.findElement(lottie_element).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(lottie_element));
		System.out.println("Click Early Access button successfully");
	}

	public void SensAI_button() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(SensAI_button));
		driver.findElement(SensAI_button).click();
//		Check SensAI Element Logo
		WebElement logo = driver.findElement(SensAI_button);
		Assert.assertTrue(logo.isDisplayed(), "❌ Logo is not displayed on the homepage!");
	}

	/*
	 * public void SensAI_button() throws InterruptedException { WebDriverWait wait
	 * = new WebDriverWait(driver, Duration.ofSeconds(20));
	 * wait.until(ExpectedConditions.elementToBeClickable(SensAI_button));
	 * driver.findElement(SensAI_button).click();
	 * System.out.println("SensAI button clicked successfully and the open is open"
	 * );
	 */

}
