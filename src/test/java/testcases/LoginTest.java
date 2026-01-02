package testcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.BaseClass;
import utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass{
	
	 @Test(priority = 2)
	    public void verifyValidLogin() {
	        LoginPage login = new LoginPage(driver);
	        login.login(getUserName(), getPassword());
	        Assert.assertTrue(login.isLoginSuccessful(), "User successfully logged in!");
	    }
}
