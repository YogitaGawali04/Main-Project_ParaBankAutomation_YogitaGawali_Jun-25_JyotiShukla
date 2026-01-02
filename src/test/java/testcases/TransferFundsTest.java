package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.TransferFundsPage;
import utilities.BaseClass;

public class TransferFundsTest extends BaseClass{
	
	@Test(priority = 3)
	    public void verifyFundTransfer() throws InterruptedException {
	        LoginPage login = new LoginPage(driver);
	        login.login(getUserName(), getPassword());

	        TransferFundsPage transfer = new TransferFundsPage(driver);
	        transfer.transferMoney("200");
	        
	        			
	        boolean isTransferSuccessful= transfer.isTransferSuccess();
	        Assert.assertTrue(isTransferSuccessful);
	    }
}
