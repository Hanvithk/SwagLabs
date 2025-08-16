package Uipackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

public class GetallProducts {
	public static void main(String[] args) {
		// System.setProperty("webdriver.chrome.driver",
		// "C:/BrowsersForSelenium/chromedriver.exe");

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-save-password-bubble"); // disables password popup
		options.addArguments("--incognito"); // optional: run without stored data

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/inventory.html");
		// ImplicitWait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();

		List<WebElement> addToCartButtons = driver.findElements(By.xpath("//button[text()='Add to cart']"));

		for (WebElement button : addToCartButtons) {
			button.click();
		}
		// System.out.println("All products added to cart!");
		driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
		driver.findElement(By.xpath("//button[@id ='checkout']")).click();
		driver.findElement(By.id("first-name")).sendKeys("Ashok");
		driver.findElement(By.id("last-name")).sendKeys("kareti");
		driver.findElement(By.id("postal-code")).sendKeys("524345");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.xpath("//button[@data-test=\"finish\"]")).click();
		Assert.assertEquals(driver.findElement(By.xpath("//h2[text() ='Thank you for your order!']")).getText(),
				"Thank you for your order!");
		driver.findElement(By.xpath("//div[@class='complete-text']")).getText();
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='complete-text']")).getText(),
				"Your order has been dispatched, and will arrive just as fast as the pony can get there!");
		driver.findElement(By.xpath("//button[@data-test='back-to-products']")).click();
		//driver.quit();
	}
}
