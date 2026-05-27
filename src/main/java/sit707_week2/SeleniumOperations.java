package sit707_week2;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;

/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * Details: https://www.selenium.dev/documentation/webdriver/elements/locators/
 * @author Ahsan Habib
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void officeworks_registration_page(String url) {
		System.setProperty("webdriver.chrome.driver", "C:/Users/Akshit Bhullar/Desktop/chromedriver-win64/chromedriver.exe");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		sleep(2);

		System.out.println("Loading Officeworks registration page: " + url);
		driver.get(url);
		sleep(3);

		// First name - located by id
		WebElement element = driver.findElement(By.id("firstname"));
		System.out.println("Found element: " + element);
		element.sendKeys("Akshit");

		// Last name - located by id
		WebElement lastname = driver.findElement(By.id("lastname"));
		System.out.println("Found lastname element: " + lastname);
		lastname.sendKeys("Bhullar");

		// Email - located by id
		WebElement email = driver.findElement(By.id("email"));
		System.out.println("Found email element: " + email);
		email.sendKeys("bhullarakshit@gmail.com");

		// Password - intentionally invalid to avoid real account creation
		WebElement password = driver.findElement(By.id("password"));
		System.out.println("Found password element: " + password);
		password.sendKeys("abc");

		sleep(2);

		// Click Create account button - located by xpath
		WebElement createAccountBtn = driver.findElement(By.xpath("//button[contains(text(),'Create account') or @type='submit']"));
		System.out.println("Found Create Account button: " + createAccountBtn);
		createAccountBtn.click();
		System.out.println("Clicked Create Account button.");
		sleep(3);

		// Take screenshot using Selenium API
		try {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String screenshotPath = "officeworks_screenshot_" + timestamp + ".png";
			FileUtils.copyFile(screenshot, new File(screenshotPath));
			System.out.println("Screenshot saved: " + screenshotPath);
		} catch (Exception e) {
			System.out.println("Screenshot failed: " + e.getMessage());
		}

		sleep(2);
		driver.close();
	}

	/**
	 * Alternative registration page - Bunnings
	 */
	public static void bunnings_registration_page(String url) {
		System.setProperty("webdriver.chrome.driver", "C:/Users/Akshit Bhullar/Desktop/chromedriver-win64/chromedriver.exe");

		System.out.println("Fire up chrome browser for Bunnings.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		sleep(2);

		System.out.println("Loading Bunnings registration page: " + url);
		driver.get(url);
		sleep(4);

		// First name - located by id
		WebElement firstname = driver.findElement(By.id("firstName"));
		System.out.println("Found firstname: " + firstname);
		firstname.sendKeys("Akshit");

		// Last name - located by id
		WebElement lastname = driver.findElement(By.id("lastName"));
		System.out.println("Found lastname: " + lastname);
		lastname.sendKeys("Bhullar");

		// Email - located by id (uid)
		WebElement email = driver.findElement(By.id("uid"));
		System.out.println("Found email: " + email);
		email.sendKeys("bhullarakshit@gmail.com");

		// Password - intentionally invalid
		WebElement password = driver.findElement(By.id("password"));
		System.out.println("Found password: " + password);
		password.sendKeys("abc");

		sleep(2);

		// Click Create Account button - located by xpath using span text
		WebElement createAccountBtn = driver.findElement(By.xpath("//button[.//span[contains(text(),'Create Account')]]"));
		System.out.println("Found Create Account button: " + createAccountBtn);
		createAccountBtn.click();
		System.out.println("Clicked Create Account button.");
		sleep(3);

		// Take screenshot
		try {
			File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String screenshotPath = "bunnings_screenshot_" + timestamp + ".png";
			FileUtils.copyFile(screenshot, new File(screenshotPath));
			System.out.println("Screenshot saved: " + screenshotPath);
		} catch (Exception e) {
			System.out.println("Screenshot failed: " + e.getMessage());
		}

		sleep(2);
		driver.close();
	}
}