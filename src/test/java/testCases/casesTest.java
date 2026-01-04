package testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.test1;
import tesBase.Base;

public class casesTest extends Base{
	test1 test;
	@BeforeMethod
	 public void initPage() {
        test = new test1(driver);   
    }
	@Test
	public void login() throws InterruptedException {
		test.login();
		
	}
	
	
	
	
	
	
	
	
	
	
}
