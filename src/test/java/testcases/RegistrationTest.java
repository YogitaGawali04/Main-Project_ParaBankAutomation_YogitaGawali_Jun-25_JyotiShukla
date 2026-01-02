package testcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.RegisterPage;
import utilities.BaseClass;
import utilities.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class RegistrationTest extends BaseClass{
	@Test(priority = 1)
	    public void verifyRegistration() {
	        RegisterPage reg = new RegisterPage(driver);
	        reg.openRegisterPage();
	       
	       // String username = readDataFromPropertiesFile("username");
	     //   String password = readDataFromPropertiesFile("password");

	        System.out.println("Data: "+getUserName()+" "+getPassword());
	        reg.register(getUserName(), getPassword());
	        
	       // reg.register("Yogita123", "pass123");

	        Assert.assertTrue(reg.isRegistrationSuccess(),
	                "Registration Success!");
	 }

}
