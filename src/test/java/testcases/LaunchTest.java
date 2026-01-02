package testcases;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.BaseClass;
import utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class LaunchTest extends BaseClass {
	
	@BeforeTest
	public void setup() {
		launchBrowser();
	}
	
	@Test
	public void validateUrl() {
		System.out.println("Application Launched");
		System.out.println(getCurrentUrl());
		Assert.assertEquals(getPageTitle(), "ParaBank | Welcome | Online Banking");
		//Assert.assertEquals(getCurrentUrl(), "https://parabank.parasoft.com/");
	}
	
	@AfterTest
	 public void tearDown() {
        driver.quit();
    }

}
