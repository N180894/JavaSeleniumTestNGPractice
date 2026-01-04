package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import tesBase.BasePage;

public class test1 extends BasePage {

	public test1(WebDriver driver) {
		super(driver);

	}

	public void login() throws InterruptedException {
		driver.findElement(By.xpath("//input[@placeholder='Ex: johnwesley@abc.com']")).sendKeys("meghana.pemma@kodefast.net");
		driver.findElement(By.xpath("//input[@placeholder='Enter Password']")).sendKeys("Meghana@123");
		click(By.xpath("//span[normalize-space()=\"LogIn\"]"));
		Thread.sleep(10000);
	}
}
