package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.UpdateProfilePage;
import utilities.BaseClass;

public class ProfileUpdateTest extends BaseClass {

    @Test(priority = 5)
    public void verifyProfileUpdate() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
        login.login(getUserName(), getPassword());

        UpdateProfilePage profile = new UpdateProfilePage(driver);

        String newAddress = "Kharadi";
        String newPhone = "8888866666";

        profile.updateProfile(newAddress, newPhone);

        Assert.assertTrue(profile.isProfileUpdated(),
                "Profile updated!");

		/*
		 * // Logout driver.findElement(By.linkText("Log Out")).click();
		 */

        
    }
}
