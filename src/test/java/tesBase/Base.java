package tesBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.test1;

public class Base {

	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless");
		options.addArguments("--disabel-gui");
		options.addArguments("--incognito");
		driver.get("https://dev.kodefast.com/signin");

	} 
	@AfterMethod
	public void teardown() {
		if(driver!=null) {
			driver.quit();
		}
	}

	
		
	
}
