package ui_Automation;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import java.time.Duration;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;


import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_Swag_Labs {

	@Test
	public void testcase001() throws InterruptedException, IOException {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-save-password-bubble"); // disables password popup
		options.addArguments("--incognito"); // optional: run without stored data
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println( "the tag name is..." +driver.findElement(By.xpath("//div[text()='Swag Labs']")).getText());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.findElement(By.xpath("//button[@type='button']")).click();
		driver.navigate().refresh();
		driver.findElement(By.xpath("//div[@class='inventory_item_name ']")).click();
		driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
		
		Actions actions = new Actions(driver);
		actions.sendKeys(Keys.PAGE_DOWN).perform();
		actions.sendKeys(Keys.PAGE_UP).perform();
		
		Thread.sleep(1000);
		driver.findElement(By.id("back-to-products")).click();
		driver.findElement(By.className("shopping_cart_badge")).click();
		driver.findElement(By.name("checkout")).click();
		
		driver.findElement(By.name("firstName")).sendKeys("ashok");
		driver.findElement(By.name("lastName")).sendKeys("ashok");
		driver.findElement(By.name("postalCode")).sendKeys("524345");
		driver.findElement(By.name("continue")).click();
		driver.findElement(By.name("finish")).click();
		driver.findElement(By.name("back-to-products")).click();
		
		WebElement dropdown = driver.findElement(By.className("product_sort_container"));
		Select selects = new Select(dropdown);
		selects.selectByIndex(0);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@type='button']")).click();
		Thread.sleep(3000);
		
		File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File("c:\\Screenshorts\\swagLabs1.png"));
		
		System.out.println("Screenshort saved successfully");
		
		driver.findElement(By.id("logout_sidebar_link")).click();
		File screenshot1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot1, new File("c:\\Screenshorts\\swagLabs2.png"));
		
		System.out.println("Screenshort saved successfully");
		//driver.close();

}
	
}
